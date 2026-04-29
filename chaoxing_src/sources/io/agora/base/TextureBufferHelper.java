package io.agora.base;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.VideoFrame;
import io.agora.base.internal.JniCommon;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EglBase10;
import io.agora.base.internal.video.EglBase14;
import io.agora.base.internal.video.GPUPBOUtil;
import io.agora.base.internal.video.GlRectDrawer;
import io.agora.base.internal.video.GlTextureFrameBuffer;
import io.agora.base.internal.video.RendererCommon;
import io.agora.base.internal.video.YuvConverter;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TextureBufferHelper {
    private static final String TAG = "TextureBufferHelper";

    @Nullable
    private ByteBuffer alphaBuffer;
    private final EglBase eglBase;

    @Nullable
    private GPUPBOUtil gpupboUtil;
    private final Handler handler;
    private boolean isQuitting;
    private int numOfTextureInUse;
    private GlRectDrawer textureDrawer;
    private GlTextureFrameBuffer textureFrameBuffer;
    private final YuvConverter yuvConverter;

    private TextureBufferHelper(EglBase.Context sharedContext, Handler handler) {
        this.yuvConverter = new YuvConverter();
        this.numOfTextureInUse = 0;
        this.isQuitting = false;
        if (handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("TextureBufferHelper must be created on the handler thread");
        }
        this.handler = handler;
        EglBase eglBase14 = (EglBase14.isEGL14Supported() && (sharedContext == null || (sharedContext instanceof EglBase14.Context))) ? new EglBase14((EglBase14.Context) sharedContext, EglBase.CONFIG_PIXEL_BUFFER) : new EglBase10((EglBase10.Context) sharedContext, EglBase.CONFIG_PIXEL_BUFFER);
        this.eglBase = eglBase14;
        try {
            eglBase14.createDummyPbufferSurface();
            eglBase14.makeCurrent();
        } catch (RuntimeException e11) {
            this.eglBase.release();
            handler.getLooper().quit();
            throw e11;
        }
    }

    public int convertToRGBA(TextureBuffer buffer, int rotation) {
        if (buffer == null) {
            return 0;
        }
        if (this.textureDrawer == null) {
            this.textureDrawer = new GlRectDrawer();
        }
        if (this.textureFrameBuffer == null) {
            this.textureFrameBuffer = new GlTextureFrameBuffer(6408);
        }
        int i11 = rotation % 180;
        int width = i11 == 0 ? buffer.getWidth() : buffer.getHeight();
        int height = i11 == 0 ? buffer.getHeight() : buffer.getWidth();
        this.textureFrameBuffer.setSize(width, height);
        GLES20.glBindFramebuffer(36160, this.textureFrameBuffer.getFrameBufferId());
        GLES20.glClear(16384);
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preRotate(rotation);
        matrix.preTranslate(-0.5f, -0.5f);
        matrix.postConcat(buffer.getTransformMatrix());
        float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix);
        VideoFrame.TextureBuffer.Type type = buffer.getType();
        VideoFrame.TextureBuffer.Type type2 = VideoFrame.TextureBuffer.Type.RGB;
        GlRectDrawer glRectDrawer = this.textureDrawer;
        int textureId = buffer.getTextureId();
        if (type == type2) {
            glRectDrawer.drawRgb(textureId, 0, fArrConvertMatrixFromAndroidGraphicsMatrix, width, height, 0, 0, width, height);
        } else {
            glRectDrawer.drawOes(textureId, 0, fArrConvertMatrixFromAndroidGraphicsMatrix, width, height, 0, 0, width, height);
        }
        GLES20.glBindFramebuffer(36160, 0);
        return this.textureFrameBuffer.getTextureId();
    }

    public VideoFrame.TextureBuffer wrapTextureBuffer(int width, int height, VideoFrame.TextureBuffer.Type type, int id2, long fenceObject, Matrix transformMatrix) {
        this.numOfTextureInUse++;
        return new TextureBuffer(this.eglBase.getEglBaseContext(), width, height, type, id2, fenceObject, transformMatrix, this.handler, this.yuvConverter, new Runnable() { // from class: io.agora.base.TextureBufferHelper.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBufferHelper.this.returnTextureFrame();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static /* synthetic */ int access$210(TextureBufferHelper textureBufferHelper) {
        int i11 = textureBufferHelper.numOfTextureInUse;
        textureBufferHelper.numOfTextureInUse = i11 - 1;
        return i11;
    }

    public static TextureBufferHelper create(final String threadName, final EglBase.Context sharedContext) {
        HandlerThread handlerThread = new HandlerThread(threadName);
        handlerThread.start();
        final Handler handler = new Handler(handlerThread.getLooper());
        return (TextureBufferHelper) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<TextureBufferHelper>() { // from class: io.agora.base.TextureBufferHelper.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public TextureBufferHelper call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    TextureBufferHelper textureBufferHelper = new TextureBufferHelper(sharedContext, handler);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return textureBufferHelper;
                } catch (RuntimeException e11) {
                    Logging.m137318e(TextureBufferHelper.TAG, threadName + " create failure", e11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ TextureBufferHelper call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBufferHelper textureBufferHelperCall = call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return textureBufferHelperCall;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (isTextureInUse() || !this.isQuitting) {
            throw new IllegalStateException("Unexpected release.");
        }
        Logging.m137316d(TAG, "release()");
        GlRectDrawer glRectDrawer = this.textureDrawer;
        if (glRectDrawer != null) {
            glRectDrawer.release();
            this.textureDrawer = null;
        }
        GlTextureFrameBuffer glTextureFrameBuffer = this.textureFrameBuffer;
        if (glTextureFrameBuffer != null) {
            glTextureFrameBuffer.release();
            this.textureFrameBuffer = null;
        }
        GPUPBOUtil gPUPBOUtil = this.gpupboUtil;
        if (gPUPBOUtil != null) {
            gPUPBOUtil.release();
            this.gpupboUtil = null;
        }
        ByteBuffer byteBuffer = this.alphaBuffer;
        if (byteBuffer != null) {
            JniCommon.nativeFreeByteBuffer(byteBuffer);
            this.alphaBuffer = null;
        }
        this.yuvConverter.release();
        this.eglBase.release();
        this.handler.getLooper().quit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void returnTextureFrame() {
        this.handler.post(new Runnable() { // from class: io.agora.base.TextureBufferHelper.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBufferHelper.access$210(TextureBufferHelper.this);
                if (TextureBufferHelper.this.isQuitting && !TextureBufferHelper.this.isTextureInUse()) {
                    TextureBufferHelper.this.release();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void dispose() {
        Logging.m137316d(TAG, "dispose()");
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: io.agora.base.TextureBufferHelper.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBufferHelper.this.isQuitting = true;
                if (!TextureBufferHelper.this.isTextureInUse()) {
                    TextureBufferHelper.this.release();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public EglBase getEglBase() {
        return this.eglBase;
    }

    public Handler getHandler() {
        return this.handler;
    }

    public <V> V invoke(Callable<V> callable) {
        return (V) ThreadUtils.invokeAtFrontUninterruptibly(this.handler, callable);
    }

    public boolean isTextureInUse() {
        return this.numOfTextureInUse > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ByteBuffer parseAlphaData(TextureBuffer buffer, int rotation) {
        int i11;
        int i12;
        int i13;
        ByteBuffer byteBufferNativeAllocateByteBuffer;
        if (buffer.getType() != VideoFrame.TextureBuffer.Type.RGB) {
            return null;
        }
        int i14 = rotation % 180;
        int width = i14 == 0 ? buffer.getWidth() : buffer.getHeight();
        int height = i14 == 0 ? buffer.getHeight() : buffer.getWidth();
        int i15 = width % 4;
        if (i15 == 0) {
            i11 = width / 4;
            i12 = 6408;
        } else {
            i11 = width;
            i12 = 6406;
        }
        if (this.textureDrawer == null) {
            this.textureDrawer = new GlRectDrawer();
        }
        if (this.textureFrameBuffer == null) {
            this.textureFrameBuffer = new GlTextureFrameBuffer(6408);
        }
        this.textureFrameBuffer.setSize(i11, height);
        GLES20.glBindFramebuffer(36160, this.textureFrameBuffer.getFrameBufferId());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preRotate(rotation);
        matrix.preTranslate(-0.5f, -0.5f);
        matrix.postConcat(buffer.getTransformMatrix());
        float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix);
        if (i15 == 0) {
            this.textureDrawer.drawAlpha(buffer.getTextureId(), fArrConvertMatrixFromAndroidGraphicsMatrix, width, height, 0, 0, i11, height);
            i13 = i11;
        } else {
            i13 = i11;
            this.textureDrawer.drawRgb(buffer.getTextureId(), 0, fArrConvertMatrixFromAndroidGraphicsMatrix, width, height, 0, 0, width, height);
            width = width;
            height = height;
        }
        ByteBuffer byteBuffer = this.alphaBuffer;
        if (byteBuffer == null) {
            byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(width * height);
        } else {
            int i16 = width * height;
            if (byteBuffer.capacity() == i16) {
                this.alphaBuffer.clear();
                if (this.gpupboUtil == null) {
                    this.gpupboUtil = new GPUPBOUtil();
                }
                this.gpupboUtil.readFrame(0, 0, i13, height, i12, 5121, this.alphaBuffer);
                GLES20.glBindFramebuffer(36160, 0);
                return this.alphaBuffer;
            }
            Logging.m137320w(TAG, "fillAlphaData size is changed, alphaBuffer.capacity: " + this.alphaBuffer.capacity() + "  buffer.width: " + width + "  buffer.height: " + height);
            JniCommon.nativeFreeByteBuffer(this.alphaBuffer);
            byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i16);
        }
        this.alphaBuffer = byteBufferNativeAllocateByteBuffer;
        if (this.gpupboUtil == null) {
        }
        this.gpupboUtil.readFrame(0, 0, i13, height, i12, 5121, this.alphaBuffer);
        GLES20.glBindFramebuffer(36160, 0);
        return this.alphaBuffer;
    }

    public VideoFrame.TextureBuffer wrapTextureBuffer(int width, int height, VideoFrame.TextureBuffer.Type type, int id2, Matrix transformMatrix) {
        this.numOfTextureInUse++;
        return new TextureBuffer(this.eglBase.getEglBaseContext(), width, height, type, id2, transformMatrix, this.handler, this.yuvConverter, new Runnable() { // from class: io.agora.base.TextureBufferHelper.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBufferHelper.this.returnTextureFrame();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
