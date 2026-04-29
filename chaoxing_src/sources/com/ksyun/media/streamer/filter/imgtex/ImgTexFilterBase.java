package com.ksyun.media.streamer.filter.imgtex;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.ksyun.media.streamer.filter.imgtex.ImgFilterBase;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.gles.GLProgramLoadException;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class ImgTexFilterBase extends ImgFilterBase {
    public static final int ERROR_LOAD_PROGRAM_FAILED = -1;
    public static final int ERROR_UNKNOWN = -2;

    /* renamed from: a */
    private static final String f107759a = "ImgTexFilterBase";

    /* renamed from: c */
    private SrcPin<ImgTexFrame> f107761c;

    /* renamed from: d */
    private ImgTexFrame[] f107762d;

    /* renamed from: e */
    private boolean[] f107763e;

    /* renamed from: g */
    private ImgTexFormat f107765g;

    /* renamed from: h */
    private boolean f107766h;

    /* renamed from: i */
    private float f107767i;

    /* renamed from: j */
    private GLRender.ScreenShotListener f107768j;
    protected GLRender mGLRender;
    protected boolean mInited;
    protected Handler mMainHandler;

    /* renamed from: f */
    private int[] f107764f = new int[4];
    protected boolean mReuseFbo = true;
    protected int mOutTexture = -1;

    /* renamed from: k */
    private Thread f107769k = null;

    /* renamed from: l */
    private GLRender.OnReadyListener f107770l = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase.3
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
        public void onReady() {
            ImgTexFilterBase imgTexFilterBase = ImgTexFilterBase.this;
            imgTexFilterBase.mInited = false;
            imgTexFilterBase.mOutTexture = -1;
            for (int i11 = 0; i11 < ImgTexFilterBase.this.f107762d.length; i11++) {
                ImgTexFilterBase.this.f107762d[i11] = null;
            }
            ImgTexFilterBase.this.onGLContextReady();
        }
    };

    /* renamed from: b */
    private List<SinkPin<ImgTexFrame>> f107760b = new LinkedList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase$a */
    public class C28384a extends SinkPin<ImgTexFrame> {

        /* renamed from: b */
        private int f107781b;

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public synchronized void onConnected(SrcPin<ImgTexFrame> srcPin) {
            super.onConnected(srcPin);
            ImgTexFilterBase.this.f107763e[this.f107781b] = srcPin instanceof C28385b;
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public synchronized void onDisconnect(boolean z11) {
            try {
                int i11 = this.f107781b;
                ImgTexFilterBase imgTexFilterBase = ImgTexFilterBase.this;
                if (i11 != imgTexFilterBase.mMainSinkPinIndex) {
                    imgTexFilterBase.mGLRender.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase.a.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (ImgTexFilterBase.this.f107762d[C28384a.this.f107781b] != null && ImgTexFilterBase.this.f107762d[C28384a.this.f107781b].isRefCounted()) {
                                ImgTexFilterBase.this.f107762d[C28384a.this.f107781b].unref();
                            }
                            ImgTexFilterBase.this.f107762d[C28384a.this.f107781b] = null;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                } else if (z11) {
                    imgTexFilterBase.release();
                } else {
                    imgTexFilterBase.onDisconnect(z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public C28384a(int i11) {
            this.f107781b = i11;
        }

        /* renamed from: b */
        private void m114303b(ImgTexFrame imgTexFrame) {
            ImgTexFormat srcPinFormat;
            if (ImgTexFilterBase.this.f107761c.isConnected() && (srcPinFormat = ImgTexFilterBase.this.getSrcPinFormat()) != null) {
                if (ImgTexFilterBase.this.f107765g != null && (ImgTexFilterBase.this.f107765g.width != srcPinFormat.width || ImgTexFilterBase.this.f107765g.height != srcPinFormat.height)) {
                    int i11 = this.f107781b;
                    ImgTexFilterBase imgTexFilterBase = ImgTexFilterBase.this;
                    if (i11 == imgTexFilterBase.mMainSinkPinIndex) {
                        imgTexFilterBase.f107761c.onFormatChanged(srcPinFormat);
                    }
                }
                ImgTexFilterBase.this.f107765g = srcPinFormat;
                ImgTexFilterBase imgTexFilterBase2 = ImgTexFilterBase.this;
                if (imgTexFilterBase2.mOutTexture == -1) {
                    imgTexFilterBase2.mOutTexture = imgTexFilterBase2.mGLRender.getFboManager().getTextureAndLock(srcPinFormat.width, srcPinFormat.height);
                }
                int framebuffer = ImgTexFilterBase.this.mGLRender.getFboManager().getFramebuffer(ImgTexFilterBase.this.mOutTexture);
                GLES20.glGetIntegerv(2978, ImgTexFilterBase.this.f107764f, 0);
                GLES20.glViewport(0, 0, srcPinFormat.width, srcPinFormat.height);
                GLES20.glBindFramebuffer(36160, framebuffer);
                try {
                    try {
                        GLES20.glClear(16384);
                        ImgTexFilterBase imgTexFilterBase3 = ImgTexFilterBase.this;
                        imgTexFilterBase3.onDraw(imgTexFilterBase3.f107762d);
                        if (ImgTexFilterBase.this.f107766h) {
                            ImgTexFilterBase.this.m114291a(srcPinFormat.width, srcPinFormat.height);
                            ImgTexFilterBase.this.f107766h = false;
                        }
                        if (ImgTexFilterBase.this.f107763e[this.f107781b]) {
                            imgTexFrame.unref();
                        }
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(ImgTexFilterBase.this.f107764f[0], ImgTexFilterBase.this.f107764f[1], ImgTexFilterBase.this.f107764f[2], ImgTexFilterBase.this.f107764f[3]);
                        ImgTexFrame imgTexFrame2 = new ImgTexFrame(srcPinFormat, ImgTexFilterBase.this.isReuseFbo() ? ImgTexFilterBase.this.mGLRender.getFboManager() : null, ImgTexFilterBase.this.mOutTexture, null, imgTexFrame.pts);
                        imgTexFrame2.flags = imgTexFrame.flags;
                        ImgTexFilterBase.this.f107761c.onFrameAvailable(imgTexFrame2);
                        if (ImgTexFilterBase.this.isReuseFbo()) {
                            ImgTexFilterBase.this.mOutTexture = -1;
                        }
                    } catch (Exception e11) {
                        if (ImgTexFilterBase.this.isReuseFbo()) {
                            ImgTexFilterBase.this.mGLRender.getFboManager().unlock(ImgTexFilterBase.this.mOutTexture);
                            ImgTexFilterBase.this.mOutTexture = -1;
                        }
                        if (e11 instanceof GLProgramLoadException) {
                            ImgTexFilterBase.this.sendError(-1);
                        } else {
                            ImgTexFilterBase.this.sendError(-2);
                        }
                        Log.e(ImgTexFilterBase.f107759a, "Draw frame error!");
                        e11.printStackTrace();
                        if (ImgTexFilterBase.this.f107763e[this.f107781b]) {
                            imgTexFrame.unref();
                        }
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(ImgTexFilterBase.this.f107764f[0], ImgTexFilterBase.this.f107764f[1], ImgTexFilterBase.this.f107764f[2], ImgTexFilterBase.this.f107764f[3]);
                    }
                } catch (Throwable th2) {
                    if (ImgTexFilterBase.this.f107763e[this.f107781b]) {
                        imgTexFrame.unref();
                    }
                    GLES20.glBindFramebuffer(36160, 0);
                    GLES20.glViewport(ImgTexFilterBase.this.f107764f[0], ImgTexFilterBase.this.f107764f[1], ImgTexFilterBase.this.f107764f[2], ImgTexFilterBase.this.f107764f[3]);
                    throw th2;
                }
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(ImgTexFrame imgTexFrame) {
            int i11 = this.f107781b;
            ImgTexFilterBase imgTexFilterBase = ImgTexFilterBase.this;
            if (i11 == imgTexFilterBase.mMainSinkPinIndex) {
                imgTexFilterBase.f107762d[this.f107781b] = imgTexFrame;
                m114303b(imgTexFrame);
                ImgTexFilterBase.this.f107762d[this.f107781b] = null;
                return;
            }
            if (imgTexFilterBase.f107762d[this.f107781b] != null && ImgTexFilterBase.this.f107762d[this.f107781b].isRefCounted()) {
                ImgTexFilterBase.this.f107762d[this.f107781b].unref();
            }
            if (!ImgTexFilterBase.this.f107763e[this.f107781b] && imgTexFrame.isRefCounted()) {
                imgTexFrame.ref();
            }
            ImgTexFilterBase.this.f107762d[this.f107781b] = imgTexFrame;
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            ImgTexFilterBase.this.onFormatChanged(this.f107781b, (ImgTexFormat) obj);
            int i11 = this.f107781b;
            ImgTexFilterBase imgTexFilterBase = ImgTexFilterBase.this;
            if (i11 == imgTexFilterBase.mMainSinkPinIndex) {
                ImgTexFormat srcPinFormat = imgTexFilterBase.getSrcPinFormat();
                ImgTexFilterBase.this.f107761c.onFormatChanged(srcPinFormat);
                ImgTexFilterBase.this.f107765g = srcPinFormat;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase$b */
    public class C28385b extends SrcPin<ImgTexFrame> {
        private C28385b() {
        }

        /* JADX WARN: Finally extract failed */
        @Override // com.ksyun.media.streamer.framework.SrcPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized void onFrameAvailable(ImgTexFrame imgTexFrame) {
            if (imgTexFrame == null) {
                return;
            }
            try {
                if (ImgTexFilterBase.this.isReuseFbo()) {
                    for (int i11 = 0; i11 < this.f107839b.size(); i11++) {
                        imgTexFrame.ref();
                    }
                    imgTexFrame.unref();
                }
                Iterator it = this.f107839b.iterator();
                while (it.hasNext()) {
                    SinkPin sinkPin = (SinkPin) it.next();
                    try {
                        try {
                            if (!this.f107840c.get(sinkPin).booleanValue()) {
                                sinkPin.onFormatChanged(this.f107841d);
                                this.f107840c.put(sinkPin, Boolean.TRUE);
                            }
                            sinkPin.onFrameAvailable(imgTexFrame);
                        } catch (Exception e11) {
                            Log.e(ImgTexFilterBase.f107759a, ImgTexFilterBase.this.getClass().getSimpleName());
                            e11.printStackTrace();
                            if (!ImgTexFilterBase.this.isReuseFbo() || (sinkPin instanceof C28384a)) {
                            }
                        }
                        if (ImgTexFilterBase.this.isReuseFbo() && !(sinkPin instanceof C28384a)) {
                            imgTexFrame.unref();
                        }
                    } catch (Throwable th2) {
                        if (ImgTexFilterBase.this.isReuseFbo() && !(sinkPin instanceof C28384a)) {
                            imgTexFrame.unref();
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public abstract ImgTexFormat getSrcPinFormat();

    public abstract void onDraw(ImgTexFrame[] imgTexFrameArr);

    public abstract void onFormatChanged(int i11, ImgTexFormat imgTexFormat);

    public void requestScreenShot(GLRender.ScreenShotListener screenShotListener) {
        requestScreenShot(1.0f, screenShotListener);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SinkPin<ImgTexFrame> getSinkPin(int i11) {
        return this.f107760b.get(i11);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SrcPin<ImgTexFrame> getSrcPin() {
        return this.f107761c;
    }

    public boolean isReuseFbo() {
        return this.mReuseFbo;
    }

    public void onRelease() {
        for (ImgTexFrame imgTexFrame : this.f107762d) {
            if (imgTexFrame != null && imgTexFrame.isRefCounted()) {
                imgTexFrame.unref();
            }
        }
        if (isReuseFbo()) {
            return;
        }
        this.mGLRender.getFboManager().unlock(this.mOutTexture);
        this.mOutTexture = -1;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void release() {
        this.f107761c.disconnect(true);
        this.mGLRender.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ImgTexFilterBase.this.onRelease();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        this.mGLRender.removeListener(this.f107770l);
        Thread thread = this.f107769k;
        if (thread == null || !thread.isAlive()) {
            return;
        }
        this.f107769k.interrupt();
        this.f107769k = null;
    }

    public void requestScreenShot(float f11, GLRender.ScreenShotListener screenShotListener) {
        m114290a(f11);
        this.f107766h = true;
        this.f107768j = screenShotListener;
        StatsLogReport.getInstance().updateFunctionPoint(StatsConstant.FUNCTION_SCREENSHOT);
    }

    public void sendError(final int i11) {
        this.mMainHandler.post(new Runnable() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ImgTexFilterBase imgTexFilterBase = ImgTexFilterBase.this;
                ImgFilterBase.OnErrorListener onErrorListener = imgTexFilterBase.mErrorListener;
                if (onErrorListener != null) {
                    onErrorListener.onError(imgTexFilterBase, i11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setGLRender(GLRender gLRender) {
        GLRender gLRender2 = this.mGLRender;
        if (gLRender2 != null) {
            gLRender2.removeListener(this.f107770l);
        }
        this.mGLRender = gLRender;
        gLRender.addListener(this.f107770l);
    }

    public void setReuseFbo(boolean z11) {
        this.mReuseFbo = z11;
    }

    public ImgTexFilterBase(GLRender gLRender) {
        for (int i11 = 0; i11 < getSinkPinNum(); i11++) {
            this.f107760b.add(new C28384a(i11));
        }
        this.f107761c = new C28385b();
        this.f107762d = new ImgTexFrame[getSinkPinNum()];
        this.f107763e = new boolean[getSinkPinNum()];
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mGLRender = gLRender;
        gLRender.addListener(this.f107770l);
    }

    /* renamed from: a */
    private void m114290a(float f11) {
        this.f107767i = Math.min(Math.max(0.0f, f11), 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114291a(final int i11, final int i12) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i11 * i12 * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, i11, i12, 6408, 5121, byteBufferAllocateDirect);
        byteBufferAllocateDirect.rewind();
        Thread thread = new Thread(new Runnable() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                Matrix matrix = new Matrix();
                matrix.preScale(1.0f, -1.0f);
                if (ImgTexFilterBase.this.f107767i != 1.0d) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) (i11 * ImgTexFilterBase.this.f107767i), (int) (i12 * ImgTexFilterBase.this.f107767i), true);
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateScaledBitmap, 0, 0, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), matrix, true);
                    if (ImgTexFilterBase.this.f107768j != null) {
                        ImgTexFilterBase.this.f107768j.onBitmapAvailable(bitmapCreateBitmap2);
                    }
                    bitmapCreateScaledBitmap.recycle();
                    bitmapCreateBitmap2.recycle();
                } else {
                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i11, i12, matrix, true);
                    if (ImgTexFilterBase.this.f107768j != null) {
                        ImgTexFilterBase.this.f107768j.onBitmapAvailable(bitmapCreateBitmap3);
                    }
                    bitmapCreateBitmap3.recycle();
                }
                bitmapCreateBitmap.recycle();
                Log.d(ImgTexFilterBase.f107759a, "Saved " + i11 + "x" + i12 + " frame in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        this.f107769k = thread;
        thread.start();
    }

    public void onGLContextReady() {
    }

    public void onDisconnect(boolean z11) {
    }
}
