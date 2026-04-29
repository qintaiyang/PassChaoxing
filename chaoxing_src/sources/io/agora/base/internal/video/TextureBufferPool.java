package io.agora.base.internal.video;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.huawei.hms.framework.common.ExceptionCode;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.TextureBuffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.ATrace;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.socket.engineio.client.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TextureBufferPool {
    private static final boolean SHRINK_POOL = true;
    private static final String TAG = "TextureBufferPool";
    private static final boolean VERBOSE = false;
    private final GlRectDrawer drawer;
    private final EglBase eglBase;
    private final EglBase.Context eglContext;
    private final int glPixelFormat;
    private final Handler handler;
    private final int keepBufferCnt;
    private final int maxBufferCnt;
    private final String name;
    private final boolean ownGlThread;
    private final YuvConverter yuvConverter;
    private static final AtomicInteger nextSeq = new AtomicInteger(0);
    private static int MAX_SYNC_OUT_TIME = ExceptionCode.CRASH_EXCEPTION;
    private static List<String> glFlushBuggyDevices = Arrays.asList("Pixel 7", "Redmi 4A", "Redmi 5A", "V2231A");
    private static boolean forceGlFinish = false;
    private static boolean useGlFence = false;
    public static AtomicInteger fenceCount = new AtomicInteger(0);
    private final ArrayList<TextureInfo> textureInfoList = new ArrayList<>();
    private boolean isQuitting = false;
    private int dropCount = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TextureInfo {
        int frameBufferId;
        int textureId;
        boolean inUse = false;
        boolean specified = false;
        int width = 0;
        int height = 0;
        long fenceObject = 0;

        public String toString() {
            return "TextureInfo{textureId=" + this.textureId + ", frameBufferId=" + this.frameBufferId + ", inUse=" + this.inUse + ", specified=" + this.specified + ", width=" + this.width + ", height=" + this.height + ", fenceObject=" + this.fenceObject + '}';
        }

        public TextureInfo(int i11, int i12) {
            this.textureId = i11;
            this.frameBufferId = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseTextureFramebuffer(TextureInfo textureInfo) {
        textureInfo.inUse = false;
        int iIndexOf = this.textureInfoList.indexOf(textureInfo);
        if (iIndexOf < 0) {
            Logging.m137317e(TAG, "texture info not found!");
        } else if (iIndexOf >= this.keepBufferCnt) {
            GLES20.glDeleteTextures(1, new int[]{textureInfo.textureId}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{textureInfo.frameBufferId}, 0);
            this.textureInfoList.remove(iIndexOf);
        }
        deleteFenceObject(textureInfo.fenceObject, this.name);
    }

    private boolean setupTextureFrameBuffer(TextureInfo textureInfo, int i11, int i12) {
        if (i11 <= 0 || i12 <= 0) {
            Logging.m137320w(TAG, "Invalid size: " + i11 + "x" + i12);
            return false;
        }
        if (textureInfo.specified && textureInfo.width == i11 && textureInfo.height == i12) {
            return true;
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, textureInfo.textureId);
        ATrace.beginSection("glTexImage2D");
        int i13 = this.glPixelFormat;
        GLES20.glTexImage2D(3553, 0, i13, i11, i12, 0, i13, 5121, null);
        ATrace.endSection();
        GlUtil.checkNoGLES2Error("TextureBufferPool.glTexImage2D");
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, textureInfo.frameBufferId);
        ATrace.beginSection("glFramebufferTexture2D");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureInfo.textureId, 0);
        ATrace.endSection();
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        GLES20.glBindFramebuffer(36160, 0);
        if (iGlCheckFramebufferStatus == 36053) {
            textureInfo.specified = true;
            textureInfo.width = i11;
            textureInfo.height = i12;
            return true;
        }
        Logging.m137320w(TAG, "Framebuffer not complete, status: " + iGlCheckFramebufferStatus);
        return false;
    }

    @CalledByNative
    public VideoFrame.TextureBuffer textureCopy(VideoFrame.TextureBuffer textureBuffer, Runnable runnable) {
        if (textureBuffer != null) {
            return textureCopy(textureBuffer.getTextureId(), textureBuffer.getType(), textureBuffer.getWidth(), textureBuffer.getHeight(), textureBuffer.getTransformMatrix(), textureBuffer.getFenceObject(), runnable);
        }
        Logging.m137320w(TAG, "textureCopy: " + this.name + " textureBuffer null");
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.agora.base.internal.video.TextureBufferPool$6 */
    public static /* synthetic */ class C340636 {
        static final /* synthetic */ int[] $SwitchMap$io$agora$base$VideoFrame$TextureBuffer$Type;

        static {
            int[] iArr = new int[VideoFrame.TextureBuffer.Type.values().length];
            $SwitchMap$io$agora$base$VideoFrame$TextureBuffer$Type = iArr;
            try {
                iArr[VideoFrame.TextureBuffer.Type.OES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$agora$base$VideoFrame$TextureBuffer$Type[VideoFrame.TextureBuffer.Type.RGB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private TextureInfo acquireTextureFramebuffer() {
        TextureInfo next;
        Iterator<TextureInfo> it = this.textureInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!next.inUse) {
                break;
            }
        }
        if (next == null) {
            if (this.textureInfoList.size() >= this.maxBufferCnt) {
                int i11 = this.dropCount + 1;
                this.dropCount = i11;
                ATrace.traceCounter("Drop@TexPool", i11);
                return null;
            }
            int iGenerateTexture = GlUtil.generateTexture(3553);
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            TextureInfo textureInfo = new TextureInfo(iGenerateTexture, iArr[0]);
            this.textureInfoList.add(textureInfo);
            next = textureInfo;
        }
        next.inUse = true;
        return next;
    }

    @CalledByNative
    public static TextureBufferPool create(String str, EglBase.Context context, int i11) {
        return new TextureBufferPool(str, i11, 6408, null, true, context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static EglBase createEglAndMakeCurrent(EglBase.Context context) {
        EglBase eglBaseCreate = EglBaseFactory.create(context, EglBase.CONFIG_PIXEL_BUFFER);
        try {
            eglBaseCreate.createDummyPbufferSurface();
            eglBaseCreate.makeCurrent();
            return eglBaseCreate;
        } catch (RuntimeException e11) {
            eglBaseCreate.release();
            throw e11;
        }
    }

    public static TextureBufferPool createWithinGlThread(String str, int i11, int i12, Handler handler, EglBase.Context context, YuvConverter yuvConverter) {
        return new TextureBufferPool(str, i11, i12, handler, false, context, yuvConverter);
    }

    public static void deleteFenceObject(long j11, String str) {
        if (j11 != 0 && GLES30.glIsSync(j11) && GLES30.glIsSync(j11)) {
            fenceCount.decrementAndGet();
            GLES30.glDeleteSync(j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VideoFrame.TextureBuffer doTextureCopy(int i11, VideoFrame.TextureBuffer.Type type, int i12, int i13, Matrix matrix, long j11, final Runnable runnable) {
        if (j11 != 0) {
            waitFenceSignal2(j11, this.name);
            deleteFenceObject(j11, this.name);
        }
        final TextureInfo textureInfoAcquireTextureFramebuffer = acquireTextureFramebuffer();
        if (textureInfoAcquireTextureFramebuffer == null) {
            Logging.m137320w(TAG, "acquireTextureFramebuffer: " + this.name + " dispose()");
            return null;
        }
        ATrace.beginSection("setupTextureFrameBuffer");
        boolean z11 = setupTextureFrameBuffer(textureInfoAcquireTextureFramebuffer, i12, i13);
        ATrace.endSection();
        if (!z11) {
            Logging.m137320w(TAG, "setupTextureFrameBuffer: " + this.name + " !success");
            releaseTextureFramebuffer(textureInfoAcquireTextureFramebuffer);
            return null;
        }
        GLES20.glBindFramebuffer(36160, textureInfoAcquireTextureFramebuffer.frameBufferId);
        ATrace.beginSection("drawTexture");
        drawTexture(i11, type, i12, i13);
        ATrace.endSection();
        ATrace.beginSection(Socket.EVENT_FLUSH);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glUseProgram(0);
        long gLFenceObject = useGlFence ? getGLFenceObject() : 0L;
        if (gLFenceObject == 0) {
            GLES20.glFlush();
        }
        textureInfoAcquireTextureFramebuffer.fenceObject = gLFenceObject;
        if (isGlFlushBuggyDevice()) {
            GLES20.glFinish();
        }
        ATrace.endSection();
        final TextureBuffer[] textureBufferArr = {textureBuffer};
        TextureBuffer textureBuffer = new TextureBuffer(this.eglContext, i12, i13, VideoFrame.TextureBuffer.Type.RGB, textureInfoAcquireTextureFramebuffer.textureId, matrix, this.handler, this.yuvConverter, new Runnable() { // from class: io.agora.base.internal.video.TextureBufferPool.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBufferPool.this.handler.post(new Runnable() { // from class: io.agora.base.internal.video.TextureBufferPool.5.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        RunnableC340625 runnableC340625 = RunnableC340625.this;
                        TextureBufferPool.this.releaseTextureFramebuffer(textureInfoAcquireTextureFramebuffer);
                        if (TextureBufferPool.this.isQuitting && !TextureBufferPool.this.anyTextureInUse()) {
                            Logging.m137316d(TextureBufferPool.TAG, TextureBufferPool.this.name + " ready to release since no buffer in flight");
                            TextureBufferPool.this.release();
                        }
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, gLFenceObject, nextSeq.getAndIncrement());
        return textureBuffer;
    }

    private void drawTexture(int i11, VideoFrame.TextureBuffer.Type type, int i12, int i13) {
        GLES20.glClear(16384);
        int i14 = C340636.$SwitchMap$io$agora$base$VideoFrame$TextureBuffer$Type[type.ordinal()];
        if (i14 == 1) {
            this.drawer.drawOes(i11, 0, GlUtil.IDENTITY_MATRIX, i12, i13, 0, 0, i12, i13);
        } else {
            if (i14 != 2) {
                throw new IllegalArgumentException("Unknown texture type.");
            }
            this.drawer.drawRgb(i11, 0, GlUtil.IDENTITY_MATRIX, i12, i13, 0, 0, i12, i13);
        }
        GlUtil.checkNoGLES2Error("TextureBufferPool.drawFrameBuffer");
    }

    public static long getGLFenceObject() {
        fenceCount.incrementAndGet();
        long jGlFenceSync = GLES30.glFenceSync(37143, 0);
        if (jGlFenceSync != 0) {
            GLES20.glFlush();
        }
        return jGlFenceSync;
    }

    @CalledByNative
    public static boolean isGlFlushBuggyDevice() {
        Iterator<String> it = glFlushBuggyDevices.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(Build.MODEL)) {
                return true;
            }
        }
        return forceGlFinish;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        Logging.m137316d(TAG, this.name + " release()");
        if (!this.textureInfoList.isEmpty()) {
            int size = this.textureInfoList.size();
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            for (int i11 = 0; i11 < size; i11++) {
                TextureInfo textureInfo = this.textureInfoList.get(i11);
                iArr[i11] = textureInfo.textureId;
                iArr2[i11] = textureInfo.frameBufferId;
                deleteFenceObject(textureInfo.fenceObject, this.name);
            }
            Logging.m137316d(TAG, this.name + ": delete textures " + Arrays.toString(iArr));
            GLES20.glDeleteTextures(size, iArr, 0);
            GLES20.glDeleteFramebuffers(1, iArr2, 0);
            this.textureInfoList.clear();
        }
        this.drawer.release();
        if (this.ownGlThread) {
            EglBase eglBase = this.eglBase;
            if (eglBase != null) {
                eglBase.release();
            }
            this.handler.getLooper().quit();
        }
    }

    @CalledByNative
    public static void setForceGlFinish(boolean z11) {
        Logging.m137316d(TAG, "setForceGlFinish " + z11);
        forceGlFinish = z11;
    }

    @CalledByNative
    public static void setUseGlFence(boolean z11) {
        Logging.m137316d(TAG, "setUseGlFence " + z11);
        useGlFence = z11;
    }

    public boolean anyTextureInUse() {
        Iterator<TextureInfo> it = this.textureInfoList.iterator();
        while (it.hasNext()) {
            if (it.next().inUse) {
                return true;
            }
        }
        return false;
    }

    @CalledByNative
    public void dispose() {
        Logging.m137316d(TAG, this.name + " dispose()");
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: io.agora.base.internal.video.TextureBufferPool.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBufferPool.this.isQuitting = true;
                if (!TextureBufferPool.this.anyTextureInUse()) {
                    Logging.m137316d(TextureBufferPool.TAG, TextureBufferPool.this.name + " ready to release since no more buffer in flight");
                    TextureBufferPool.this.release();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @CalledByNative
    public void waitGlFenceIfNeeded(final long j11) {
        try {
            ThreadUtils.invokeAtFrontUninterruptibly(this.handler, 1000L, new Callable<Void>() { // from class: io.agora.base.internal.video.TextureBufferPool.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Void call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    Void voidCall2 = call2();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return voidCall2;
                }

                @Override // java.util.concurrent.Callable
                /* renamed from: call, reason: avoid collision after fix types in other method */
                public Void call2() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    TextureBufferPool.waitFenceSignal2(j11, TextureBufferPool.this.name);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            });
        } catch (Exception e11) {
            Logging.m137320w(TAG, "WaitAndDeleteGlFenceIfNeeded failed: " + e11.getMessage());
        }
    }

    private TextureBufferPool(String str, int i11, int i12, Handler handler, boolean z11, final EglBase.Context context, YuvConverter yuvConverter) {
        String str2 = TAG;
        Logging.m137316d(str2, str + " init buffer pool, ownGlThread: " + z11 + " cnt: " + i11);
        this.name = str;
        int iMax = Math.max(i11, 1);
        this.maxBufferCnt = iMax;
        this.keepBufferCnt = Math.min(iMax, 3);
        this.glPixelFormat = i12;
        this.ownGlThread = z11;
        this.yuvConverter = yuvConverter == null ? new YuvConverter() : yuvConverter;
        this.eglContext = context;
        this.drawer = new GlRectDrawer();
        if (!z11 && handler != null) {
            this.handler = handler;
            this.eglBase = null;
        } else {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            final Handler handler2 = new Handler(handlerThread.getLooper());
            final EglBase[] eglBaseArr = new EglBase[1];
            ThreadUtils.invokeAtFrontUninterruptibly(handler2, new Runnable() { // from class: io.agora.base.internal.video.TextureBufferPool.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        eglBaseArr[0] = TextureBufferPool.createEglAndMakeCurrent(context);
                    } catch (RuntimeException e11) {
                        Logging.m137318e(TextureBufferPool.TAG, TextureBufferPool.this.name + " failed to initialize egl", e11);
                        handler2.getLooper().quit();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            this.handler = handler2;
            this.eglBase = eglBaseArr[0];
        }
        Logging.m137316d(str2, str + " init buffer pool, ownGlThread: " + z11 + " cnt: " + i11 + " sharedContext: " + context + " " + this);
    }

    public static boolean waitFenceSignal(long j11, String str) {
        System.currentTimeMillis();
        if (j11 != 0 && GLES30.glIsSync(j11) && useGlFence) {
            switch (GLES30.glClientWaitSync(j11, 1, MAX_SYNC_OUT_TIME)) {
                case 37146:
                case 37148:
                    return true;
                case 37147:
                default:
                    return false;
                case 37149:
                    int iEglGetError = EGL14.eglGetError();
                    Logging.m137317e(TAG, "waitFenceSignal error:" + iEglGetError);
                    break;
            }
        }
        return false;
    }

    public static boolean waitFenceSignal2(long j11, String str) {
        System.currentTimeMillis();
        if (j11 != 0 && GLES30.glIsSync(j11) && useGlFence) {
            GLES30.glWaitSync(j11, 0, -1L);
        }
        return false;
    }

    public VideoFrame.TextureBuffer textureCopy(final int i11, final VideoFrame.TextureBuffer.Type type, final int i12, final int i13, final Matrix matrix, final long j11, final Runnable runnable) {
        return (VideoFrame.TextureBuffer) ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Callable<VideoFrame.TextureBuffer>() { // from class: io.agora.base.internal.video.TextureBufferPool.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ VideoFrame.TextureBuffer call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoFrame.TextureBuffer textureBufferCall = call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return textureBufferCall;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public VideoFrame.TextureBuffer call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoFrame.TextureBuffer textureBufferDoTextureCopy = TextureBufferPool.this.doTextureCopy(i11, type, i12, i13, matrix, j11, runnable);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return textureBufferDoTextureCopy;
            }
        });
    }
}
