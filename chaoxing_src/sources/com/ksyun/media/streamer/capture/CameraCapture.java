package com.ksyun.media.streamer.capture;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.ksyun.media.streamer.capture.camera.C28335a;
import com.ksyun.media.streamer.capture.camera.C28336b;
import com.ksyun.media.streamer.capture.camera.C28337c;
import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.kit.OnPreviewFrameListener;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.C28425c;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.C37120q0;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CameraCapture implements SurfaceTexture.OnFrameAvailableListener {
    public static final int CAMERA_ERROR_EVICTED = -2007;
    public static final int CAMERA_ERROR_SERVER_DIED = -2006;
    public static final int CAMERA_ERROR_START_FAILED = -2002;
    public static final int CAMERA_ERROR_UNKNOWN = -2001;
    public static final int CAMERA_STATE_IDLE = 0;
    public static final int CAMERA_STATE_INITIALIZING = 1;
    public static final int CAMERA_STATE_PREVIEWING = 2;
    public static final int CAMERA_STATE_STOPPING = 3;
    public static final int DEFAULT_PREVIEW_FPS = 15;
    public static final int FACING_BACK = 0;
    public static final int FACING_FRONT = 1;

    /* renamed from: a */
    private static final String f106862a = "CameraCapture";

    /* renamed from: b */
    private static final boolean f106863b = true;

    /* renamed from: c */
    private static final boolean f106864c = false;

    /* renamed from: d */
    private static final int f106865d = 1;

    /* renamed from: e */
    private static final int f106866e = 2;

    /* renamed from: f */
    private static final int f106867f = 3;

    /* renamed from: g */
    private static final int f106868g = 4;

    /* renamed from: h */
    private static final int f106869h = 1;

    /* renamed from: i */
    private static final int f106870i = 2;

    /* renamed from: j */
    private static final int f106871j = 3;

    /* renamed from: k */
    private static final int f106872k = 4;

    /* renamed from: l */
    private static final int f106873l = 11;

    /* renamed from: A */
    private C28336b.b f106874A;

    /* renamed from: B */
    private Camera.Parameters f106875B;

    /* renamed from: D */
    private HandlerThread f106877D;

    /* renamed from: E */
    private Handler f106878E;

    /* renamed from: H */
    private ImgTexFormat f106881H;

    /* renamed from: I */
    private ImgBufFormat f106882I;

    /* renamed from: J */
    private byte[] f106883J;

    /* renamed from: K */
    private ByteBuffer f106884K;

    /* renamed from: L */
    private GLRender f106885L;

    /* renamed from: T */
    private float f106893T;

    /* renamed from: U */
    private long f106894U;

    /* renamed from: V */
    private long f106895V;

    /* renamed from: m */
    private Context f106902m;

    /* renamed from: n */
    private OnCameraCaptureListener f106903n;

    /* renamed from: o */
    private OnPreviewFrameListener f106904o;

    /* renamed from: q */
    private C28313b f106906q;

    /* renamed from: r */
    private float f106907r;

    /* renamed from: s */
    private C28313b f106908s;

    /* renamed from: t */
    private float f106909t;

    /* renamed from: u */
    private int f106910u;

    /* renamed from: v */
    private String f106911v;

    /* renamed from: y */
    private int f106914y;

    /* renamed from: z */
    private SurfaceTexture f106915z;

    /* renamed from: p */
    private int f106905p = 0;

    /* renamed from: x */
    private final Object f106913x = new Object();

    /* renamed from: F */
    private ConditionVariable f106879F = new ConditionVariable();

    /* renamed from: G */
    private volatile boolean f106880G = false;

    /* renamed from: M */
    private boolean f106886M = false;

    /* renamed from: N */
    private boolean f106887N = false;

    /* renamed from: O */
    private boolean f106888O = false;

    /* renamed from: P */
    private boolean f106889P = false;

    /* renamed from: Q */
    private boolean f106890Q = true;

    /* renamed from: R */
    private boolean f106891R = true;

    /* renamed from: W */
    private GLRender.OnReadyListener f106896W = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.capture.CameraCapture.3
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
        public void onReady() {
            Log.d(CameraCapture.f106862a, "onGLContext ready");
            CameraCapture.this.f106914y = GlUtil.createOESTextureObject();
            synchronized (CameraCapture.this.f106913x) {
                try {
                    if (CameraCapture.this.f106915z != null) {
                        CameraCapture.this.f106915z.release();
                    }
                    CameraCapture.this.f106915z = new SurfaceTexture(CameraCapture.this.f106914y);
                    CameraCapture.this.f106915z.setOnFrameAvailableListener(CameraCapture.this);
                    if (CameraCapture.this.f106874A != null) {
                        CameraCapture.this.f106874A.m113945b(CameraCapture.this.f106915z);
                        CameraCapture.this.f106874A.m113951e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            CameraCapture.this.f106886M = false;
            CameraCapture.this.f106888O = false;
        }
    };

    /* renamed from: X */
    private GLRender.OnSizeChangedListener f106897X = new GLRender.OnSizeChangedListener() { // from class: com.ksyun.media.streamer.capture.CameraCapture.4
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnSizeChangedListener
        public void onSizeChanged(int i11, int i12) {
            Log.d(CameraCapture.f106862a, "onSizeChanged " + i11 + "x" + i12);
        }
    };

    /* renamed from: Y */
    private GLRender.OnDrawFrameListener f106898Y = new GLRender.OnDrawFrameListener() { // from class: com.ksyun.media.streamer.capture.CameraCapture.5
        /* renamed from: a */
        private void m113844a() {
            int i11 = CameraCapture.this.f106910u;
            CameraCapture cameraCapture = CameraCapture.this;
            int iM113957a = C28337c.m113957a(i11, cameraCapture.m113799a(cameraCapture.f106905p));
            int i12 = CameraCapture.this.f106908s.f106925a;
            int i13 = CameraCapture.this.f106908s.f106926b;
            if (iM113957a % 180 != 0) {
                i12 = CameraCapture.this.f106908s.f106926b;
                i13 = CameraCapture.this.f106908s.f106925a;
            }
            CameraCapture.this.f106881H = new ImgTexFormat(3, i12, i13);
            CameraCapture cameraCapture2 = CameraCapture.this;
            cameraCapture2.mImgTexSrcPin.onFormatChanged(cameraCapture2.f106881H);
            CameraCapture.this.f106894U = System.currentTimeMillis();
            CameraCapture.this.f106895V = 0L;
            CameraCapture.this.f106893T = 0.0f;
        }

        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnDrawFrameListener
        public void onDrawFrame() {
            long jNanoTime = (System.nanoTime() / 1000) / 1000;
            try {
                CameraCapture.this.f106915z.updateTexImage();
                if (CameraCapture.this.f106912w.get() == 2 && CameraCapture.this.f106888O) {
                    if (!CameraCapture.this.f106886M) {
                        CameraCapture.this.f106886M = true;
                        CameraCapture.this.f106892S.m114524a(CameraCapture.this.f106907r, jNanoTime);
                        m113844a();
                    }
                    if (CameraCapture.this.f106892S.m114525a(jNanoTime) && CameraCapture.this.f106891R) {
                        return;
                    }
                    boolean unused = CameraCapture.this.f106891R;
                    float[] fArr = new float[16];
                    CameraCapture.this.f106915z.getTransformMatrix(fArr);
                    try {
                        CameraCapture.this.mImgTexSrcPin.onFrameAvailable(new ImgTexFrame(CameraCapture.this.f106881H, CameraCapture.this.f106914y, fArr, jNanoTime));
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        Log.e(CameraCapture.f106862a, "Draw frame failed, ignore");
                    }
                    CameraCapture.m113837t(CameraCapture.this);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j11 = jCurrentTimeMillis - CameraCapture.this.f106894U;
                    if (j11 >= 1000) {
                        CameraCapture.this.f106893T = (r4.f106895V * 1000.0f) / j11;
                        CameraCapture.this.f106895V = 0L;
                        CameraCapture.this.f106894U = jCurrentTimeMillis;
                    }
                }
            } catch (Exception unused2) {
                Log.e(CameraCapture.f106862a, "updateTexImage failed, ignore");
            }
        }
    };

    /* renamed from: Z */
    private GLRender.OnReleasedListener f106899Z = new GLRender.OnReleasedListener() { // from class: com.ksyun.media.streamer.capture.CameraCapture.6
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReleasedListener
        public void onReleased() {
            Log.d(CameraCapture.f106862a, "onGLContext released");
            CameraCapture.this.f106888O = false;
            synchronized (CameraCapture.this.f106913x) {
                try {
                    if (CameraCapture.this.f106874A != null) {
                        CameraCapture.this.f106874A.m113953g();
                    }
                    if (CameraCapture.this.f106915z != null) {
                        CameraCapture.this.f106915z.setOnFrameAvailableListener(null);
                        CameraCapture.this.f106915z.release();
                        CameraCapture.this.f106915z = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    };

    /* renamed from: aa */
    private Camera.ErrorCallback f106900aa = new Camera.ErrorCallback() { // from class: com.ksyun.media.streamer.capture.CameraCapture.7
        @Override // android.hardware.Camera.ErrorCallback
        public void onError(int i11, Camera camera) {
            Log.e(CameraCapture.f106862a, "onCameraError: " + i11);
            CameraCapture.this.f106876C.sendMessage(CameraCapture.this.f106876C.obtainMessage(11, i11 != 2 ? i11 != 100 ? -2001 : -2006 : -2007, 0));
        }
    };

    /* renamed from: ab */
    private Camera.PreviewCallback f106901ab = new Camera.PreviewCallback() { // from class: com.ksyun.media.streamer.capture.CameraCapture.8
        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            if (CameraCapture.this.mImgBufSrcPin.isConnected() && bArr != null) {
                long jNanoTime = (System.nanoTime() / 1000) / 1000;
                if (CameraCapture.this.f106904o != null) {
                    CameraCapture.this.f106904o.onPreviewFrame(bArr, CameraCapture.this.f106908s.f106925a, CameraCapture.this.f106908s.f106926b, CameraCapture.this.f106889P);
                }
                if (CameraCapture.this.f106884K == null) {
                    CameraCapture.this.f106884K = ByteBuffer.allocateDirect(bArr.length);
                }
                if (CameraCapture.this.f106884K.capacity() < bArr.length) {
                    CameraCapture.this.f106884K = null;
                    CameraCapture.this.f106884K = ByteBuffer.allocateDirect(bArr.length);
                }
                CameraCapture.this.f106884K.clear();
                CameraCapture.this.f106884K.put(bArr);
                try {
                    if (!CameraCapture.this.f106887N) {
                        int iM113957a = C28337c.m113957a(CameraCapture.this.f106910u, CameraCapture.this.f106905p);
                        if (CameraCapture.this.f106905p == 1) {
                            iM113957a = (360 - iM113957a) % 360;
                        }
                        CameraCapture cameraCapture = CameraCapture.this;
                        cameraCapture.f106882I = new ImgBufFormat(1, cameraCapture.f106908s.f106925a, CameraCapture.this.f106908s.f106926b, iM113957a);
                        CameraCapture.this.f106887N = true;
                        CameraCapture cameraCapture2 = CameraCapture.this;
                        cameraCapture2.mImgBufSrcPin.onFormatChanged(cameraCapture2.f106882I);
                    }
                    CameraCapture.this.mImgBufSrcPin.onFrameAvailable(new ImgBufFrame(CameraCapture.this.f106882I, CameraCapture.this.f106884K, jNanoTime));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (CameraCapture.this.f106874A != null) {
                CameraCapture.this.f106874A.m113943a(bArr);
            }
        }
    };
    public final SrcPin<ImgTexFrame> mImgTexSrcPin = new SrcPin<>();
    public final SrcPin<ImgBufFrame> mImgBufSrcPin = new SrcPin<>();

    /* renamed from: w */
    private AtomicInteger f106912w = new AtomicInteger(0);

    /* renamed from: C */
    private final Handler f106876C = new HandlerC28312a(this, Looper.getMainLooper());

    /* renamed from: S */
    private C28425c f106892S = new C28425c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnCameraCaptureListener {
        void onError(int i11);

        void onFacingChanged(int i11);

        void onStarted();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.streamer.capture.CameraCapture$a */
    public static class HandlerC28312a extends Handler {

        /* renamed from: a */
        private final WeakReference<CameraCapture> f106924a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC28312a(CameraCapture cameraCapture, Looper looper) {
            super(looper);
            this.f106924a = new WeakReference<>(cameraCapture);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            CameraCapture cameraCapture = this.f106924a.get();
            if (cameraCapture == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 == 11) {
                            cameraCapture.stop();
                            cameraCapture.f106912w.set(0);
                            StatsLogReport.getInstance().reportError(message.arg1, 2);
                            if (cameraCapture.f106903n != null) {
                                cameraCapture.f106903n.onError(message.arg1);
                            }
                        }
                    } else if (cameraCapture.f106903n != null) {
                        cameraCapture.f106903n.onFacingChanged(cameraCapture.f106905p);
                    }
                } else {
                    Log.d(CameraCapture.f106862a, "Camera closed");
                }
            } else {
                Log.d(CameraCapture.f106862a, "Camera preview started");
                if (cameraCapture.f106903n != null) {
                    cameraCapture.f106903n.onStarted();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.capture.CameraCapture$b */
    public static class C28313b {

        /* renamed from: a */
        public final int f106925a;

        /* renamed from: b */
        public final int f106926b;

        public String toString() {
            return "Size{height=" + this.f106926b + ", width=" + this.f106925a + C37850f.f139769d;
        }

        public C28313b(int i11, int i12) {
            this.f106925a = i11;
            this.f106926b = i12;
        }
    }

    public synchronized void autoFocus(Camera.AutoFocusCallback autoFocusCallback) {
        C28336b.b bVar;
        if (this.f106912w.get() == 2 && (bVar = this.f106874A) != null) {
            bVar.m113936a(autoFocusCallback);
            return;
        }
        Log.e(f106862a, "Call autoFocus on invalid state!");
    }

    public synchronized void cancelAutoFocus() {
        C28336b.b bVar;
        if (this.f106912w.get() == 2 && (bVar = this.f106874A) != null) {
            bVar.m113954h();
            return;
        }
        Log.e(f106862a, "Call cancelAutoFocus on invalid state!");
    }

    public synchronized Camera.Parameters getCameraParameters() {
        C28336b.b bVar;
        if (this.f106912w.get() == 2 && (bVar = this.f106874A) != null) {
            return bVar.m113955i();
        }
        return null;
    }

    public synchronized boolean isTorchSupported() {
        Camera.Parameters parameters;
        if (this.f106912w.get() == 2 && (parameters = this.f106875B) != null) {
            List<String> supportedFlashModes = parameters.getSupportedFlashModes();
            if (supportedFlashModes != null && supportedFlashModes.size() != 0) {
                return supportedFlashModes.contains("torch");
            }
            return false;
        }
        return false;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f106888O = true;
        this.f106885L.requestRender();
    }

    public synchronized void release() {
        stop();
        this.f106883J = null;
        this.mImgTexSrcPin.disconnect(true);
        this.mImgBufSrcPin.disconnect(true);
        this.f106885L.removeListener(this.f106896W);
        this.f106885L.removeListener(this.f106897X);
        this.f106885L.removeListener(this.f106898Y);
        this.f106885L.removeListener(this.f106899Z);
        synchronized (this.f106913x) {
            try {
                SurfaceTexture surfaceTexture = this.f106915z;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    this.f106915z = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f106877D != null) {
            this.f106878E.sendEmptyMessage(4);
            try {
                try {
                    this.f106877D.join();
                } catch (InterruptedException unused) {
                    Log.d(f106862a, "CameraSetUpThread Interrupted!");
                }
            } finally {
                this.f106877D = null;
            }
        }
        Handler handler = this.f106876C;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public synchronized boolean setCameraParameters(Camera.Parameters parameters) {
        if (this.f106912w.get() != 2) {
            return false;
        }
        boolean zM113947b = this.f106874A.m113947b(parameters);
        this.f106875B = this.f106874A.m113955i();
        return zM113947b;
    }

    public synchronized void setCameraParametersAsync(Camera.Parameters parameters) {
        if (this.f106912w.get() != 2) {
            return;
        }
        this.f106874A.m113949c(parameters);
    }

    public synchronized void start(int i11) {
        Log.d(f106862a, "start");
        this.f106905p = i11;
        this.f106878E.removeCallbacksAndMessages(null);
        this.f106878E.sendEmptyMessage(1);
    }

    public void startRecord() {
        this.f106889P = true;
    }

    public synchronized void stop() {
        Log.d(f106862a, "stop");
        this.f106879F.close();
        this.f106880G = true;
        this.f106878E.removeCallbacksAndMessages(null);
        this.f106878E.sendEmptyMessage(2);
        this.f106879F.block();
        this.f106880G = false;
        Log.d(f106862a, "stopped");
    }

    public void stopRecord() {
        this.f106889P = false;
    }

    public synchronized boolean switchCamera() {
        if (this.f106912w.get() != 2) {
            Log.e(f106862a, "Call start on invalid state");
            return false;
        }
        if (this.f106905p == 0 && m113799a(1) < 0) {
            return false;
        }
        this.f106878E.removeMessages(3);
        this.f106878E.sendEmptyMessage(3);
        return true;
    }

    public synchronized boolean toggleTorch(boolean z11) {
        Camera.Parameters parameters;
        try {
            if (this.f106912w.get() == 2 && (parameters = this.f106875B) != null) {
                List<String> supportedFlashModes = parameters.getSupportedFlashModes();
                if (supportedFlashModes != null && supportedFlashModes.size() != 0) {
                    if (z11 && supportedFlashModes.contains("torch")) {
                        this.f106875B.setFlashMode("torch");
                    } else {
                        if (z11 || !supportedFlashModes.contains(C37120q0.f137322e)) {
                            return false;
                        }
                        this.f106875B.setFlashMode(C37120q0.f137322e);
                    }
                    if (this.f106874A.m113947b(this.f106875B)) {
                        return true;
                    }
                    Log.e(f106862a, "Toggle flash failed!");
                    this.f106875B = this.f106874A.m113955i();
                    return false;
                }
                return false;
            }
            return false;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m113818d() {
        Camera.Parameters parameters = this.f106875B;
        if (parameters == null) {
            return;
        }
        this.f106908s = C28337c.m113958a(parameters, this.f106906q);
        if (!this.f106874A.m113947b(this.f106875B)) {
            Log.e(f106862a, "setPreviewSize failed");
            this.f106875B = this.f106874A.m113955i();
        }
        if (this.f106890Q && this.f106905p == 1) {
            float f11 = this.f106907r;
            if (f11 >= 20.0f) {
                this.f106909t = C28337c.m113956a(this.f106875B, f11, false);
                this.f106874A.m113947b(this.f106875B);
            }
        } else {
            this.f106909t = C28337c.m113956a(this.f106875B, this.f106907r, true);
            if (!this.f106874A.m113947b(this.f106875B)) {
                Log.e(f106862a, "setPreviewFps with fixed value failed, retry");
                this.f106909t = C28337c.m113956a(this.f106875B, this.f106907r, false);
                this.f106874A.m113947b(this.f106875B);
            }
        }
        Log.d(f106862a, "try to preview with: " + this.f106908s.f106925a + "x" + this.f106908s.f106926b + " " + this.f106909t + "fps");
        try {
            this.f106911v = C28337c.m113960a(this.f106875B);
            if (!this.f106874A.m113947b(this.f106875B)) {
                Log.e(f106862a, "setFocuseMode failed");
                this.f106875B = this.f106874A.m113955i();
            }
        } catch (Exception unused) {
            Log.e(f106862a, "setFocuseMode failed");
        }
        try {
            C28337c.m113964c(this.f106875B);
            if (!this.f106874A.m113947b(this.f106875B)) {
                Log.e(f106862a, "setVideoStabilization failed");
                this.f106875B = this.f106874A.m113955i();
            }
        } catch (Exception unused2) {
            Log.e(f106862a, "setVideoStabilization failed");
        }
        try {
            C28337c.m113965d(this.f106875B);
            if (!this.f106874A.m113947b(this.f106875B)) {
                Log.e(f106862a, "setAntibanding failed");
                Camera.Parameters parametersM113955i = this.f106874A.m113955i();
                this.f106875B = parametersM113955i;
                this.f106874A.m113947b(parametersM113955i);
            }
        } catch (Exception unused3) {
            Log.e(f106862a, "setAntibanding failed");
        }
        this.f106875B.getPreviewFpsRange(new int[2]);
        Log.d(f106862a, "Preview with: \n" + this.f106875B.getPreviewSize().width + "x" + this.f106875B.getPreviewSize().height + " " + (r0[0] / 1000.0f) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + (r0[1] / 1000.0f) + "fps\nFocusMode: " + this.f106875B.getFocusMode() + "\nVideoStabilization: " + this.f106875B.getVideoStabilization() + "\nAntibanding: " + this.f106875B.getAntibanding());
    }

    /* renamed from: e */
    private void m113820e() {
        m113823f();
        this.f106874A.m113940a(this.f106901ab);
        C28313b c28313b = this.f106908s;
        int i11 = ((c28313b.f106925a * c28313b.f106926b) * 3) / 2;
        byte[] bArr = this.f106883J;
        if (bArr == null || bArr.length != i11) {
            this.f106883J = new byte[i11];
        }
        this.f106874A.m113943a(this.f106883J);
        SurfaceTexture surfaceTexture = this.f106915z;
        if (surfaceTexture != null) {
            this.f106874A.m113945b(surfaceTexture);
            this.f106874A.m113952f();
        }
        if (TextUtils.isEmpty(this.f106911v) || !this.f106911v.equals("auto")) {
            return;
        }
        this.f106874A.m113936a(new Camera.AutoFocusCallback() { // from class: com.ksyun.media.streamer.capture.CameraCapture.2
            @Override // android.hardware.Camera.AutoFocusCallback
            public void onAutoFocus(boolean z11, Camera camera) {
                CameraCapture.this.f106874A.m113954h();
            }
        });
    }

    /* renamed from: f */
    private void m113823f() {
        this.f106874A.m113934a(C28337c.m113957a(this.f106910u, m113799a(this.f106905p)));
    }

    /* renamed from: t */
    public static /* synthetic */ long m113837t(CameraCapture cameraCapture) {
        long j11 = cameraCapture.f106895V;
        cameraCapture.f106895V = 1 + j11;
        return j11;
    }

    public int getCameraDisplayOrientation() {
        return C28337c.m113957a(this.f106910u, m113799a(this.f106905p));
    }

    public int getCameraFacing() {
        return this.f106905p;
    }

    public float getCurrentPreviewFps() {
        return this.f106893T;
    }

    public int getState() {
        return this.f106912w.get();
    }

    public float getTargetPreviewFps() {
        return this.f106909t;
    }

    public C28313b getTargetPreviewSize() {
        return this.f106908s;
    }

    public boolean isRecording() {
        return this.f106889P;
    }

    public void setEnableExposureWorkaround(boolean z11) {
        this.f106890Q = z11;
    }

    public void setEnableFrameDrop(boolean z11) {
        this.f106891R = z11;
    }

    public void setOnCameraCaptureListener(OnCameraCaptureListener onCameraCaptureListener) {
        this.f106903n = onCameraCaptureListener;
    }

    @Deprecated
    public void setOnPreviewFrameListener(OnPreviewFrameListener onPreviewFrameListener) {
        this.f106904o = onPreviewFrameListener;
    }

    public void setPreviewFps(float f11) {
        this.f106907r = f11;
    }

    public void setPreviewSize(int i11, int i12) {
        if (i11 > i12) {
            this.f106906q = new C28313b(i11, i12);
        } else {
            this.f106906q = new C28313b(i12, i11);
        }
    }

    public CameraCapture(Context context, GLRender gLRender) {
        this.f106902m = context;
        m113807a();
        this.f106906q = new C28313b(1280, 720);
        this.f106907r = 15.0f;
        this.f106885L = gLRender;
        gLRender.addListener(this.f106896W);
        this.f106885L.addListener(this.f106897X);
        this.f106885L.addListener(this.f106898Y);
        this.f106885L.addListener(this.f106899Z);
    }

    public void setOrientation(int i11) {
        boolean z11;
        StatsLogReport statsLogReport = StatsLogReport.getInstance();
        if (i11 % 180 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        statsLogReport.setIsLandscape(z11);
        if (this.f106910u != i11) {
            this.f106910u = i11;
            if (this.f106912w.get() == 2) {
                m113823f();
                this.f106886M = false;
                this.f106887N = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m113816c() {
        if (!TextUtils.isEmpty(this.f106911v) && this.f106911v.equals("auto")) {
            this.f106874A.m113954h();
        }
        synchronized (this.f106913x) {
            this.f106874A.m113953g();
            this.f106874A.m113940a((Camera.PreviewCallback) null);
            this.f106874A.m113937a((Camera.ErrorCallback) null);
            C28335a.m113914a().m113916b();
            this.f106874A = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m113809b() {
        int i11 = this.f106905p;
        if (i11 == 1 && m113799a(i11) < 0) {
            this.f106905p = 0;
        }
        int iM113799a = m113799a(this.f106905p);
        try {
            synchronized (this.f106913x) {
                C28336b.b bVarM113959a = C28337c.m113959a(this.f106902m, iM113799a);
                this.f106874A = bVarM113959a;
                bVarM113959a.m113937a(this.f106900aa);
                this.f106875B = this.f106874A.m113955i();
                m113818d();
                this.f106876C.sendEmptyMessage(1);
                m113820e();
            }
            this.f106886M = false;
            this.f106887N = false;
            return 0;
        } catch (Exception unused) {
            Log.e(f106862a, "[setupCamera]-------setup failed");
            return -2002;
        }
    }

    /* renamed from: a */
    private void m113807a() {
        HandlerThread handlerThread = new HandlerThread("camera_setup_thread", 5);
        this.f106877D = handlerThread;
        handlerThread.start();
        this.f106878E = new Handler(this.f106877D.getLooper()) { // from class: com.ksyun.media.streamer.capture.CameraCapture.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = message.what;
                int i12 = 1;
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                CameraCapture.this.f106877D.quit();
                            }
                        } else if (CameraCapture.this.f106912w.get() == 2) {
                            CameraCapture.this.f106912w.set(1);
                            CameraCapture.this.m113816c();
                            if (CameraCapture.this.f106880G) {
                                CameraCapture.this.f106912w.set(0);
                                CameraCapture.this.f106876C.sendEmptyMessage(3);
                            } else {
                                CameraCapture cameraCapture = CameraCapture.this;
                                if (cameraCapture.f106905p != 0) {
                                    i12 = 0;
                                }
                                cameraCapture.f106905p = i12;
                                int iM113809b = CameraCapture.this.m113809b();
                                if (iM113809b == 0) {
                                    CameraCapture.this.f106912w.set(2);
                                    CameraCapture.this.f106876C.sendEmptyMessage(4);
                                } else {
                                    CameraCapture.this.f106912w.set(0);
                                    CameraCapture.this.f106876C.sendMessage(CameraCapture.this.f106876C.obtainMessage(11, iM113809b, 0));
                                }
                            }
                        }
                    } else {
                        if (CameraCapture.this.f106912w.get() == 2) {
                            CameraCapture.this.f106912w.set(3);
                            CameraCapture.this.m113816c();
                            CameraCapture.this.f106912w.set(0);
                            CameraCapture.this.f106876C.sendEmptyMessage(3);
                        }
                        CameraCapture.this.f106879F.open();
                    }
                } else if (CameraCapture.this.f106912w.get() == 0) {
                    CameraCapture.this.f106912w.set(1);
                    int iM113809b2 = CameraCapture.this.m113809b();
                    if (iM113809b2 == 0) {
                        CameraCapture.this.f106912w.set(2);
                        CameraCapture.this.f106876C.sendEmptyMessage(2);
                        CameraCapture.this.f106876C.sendEmptyMessage(4);
                    } else {
                        CameraCapture.this.f106912w.set(0);
                        CameraCapture.this.f106876C.sendMessage(CameraCapture.this.f106876C.obtainMessage(11, iM113809b2, 0));
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m113799a(int i11) {
        if (i11 == 0) {
            return C28335a.m113914a().m113917c();
        }
        return C28335a.m113914a().m113918d();
    }
}
