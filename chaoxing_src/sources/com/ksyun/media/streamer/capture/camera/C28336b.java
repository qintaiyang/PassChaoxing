package com.ksyun.media.streamer.capture.camera;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.SurfaceHolder;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.capture.camera.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28336b {

    /* renamed from: A */
    private static final int f107063A = 21;

    /* renamed from: B */
    private static final int f107064B = 22;

    /* renamed from: C */
    private static final int f107065C = 23;

    /* renamed from: a */
    private static final String f107066a = "CameraManager";

    /* renamed from: b */
    private static C28336b f107067b = new C28336b();

    /* renamed from: g */
    private static final int f107068g = 1;

    /* renamed from: h */
    private static final int f107069h = 2;

    /* renamed from: i */
    private static final int f107070i = 3;

    /* renamed from: j */
    private static final int f107071j = 4;

    /* renamed from: k */
    private static final int f107072k = 5;

    /* renamed from: l */
    private static final int f107073l = 6;

    /* renamed from: m */
    private static final int f107074m = 7;

    /* renamed from: n */
    private static final int f107075n = 8;

    /* renamed from: o */
    private static final int f107076o = 9;

    /* renamed from: p */
    private static final int f107077p = 10;

    /* renamed from: q */
    private static final int f107078q = 11;

    /* renamed from: r */
    private static final int f107079r = 12;

    /* renamed from: s */
    private static final int f107080s = 13;

    /* renamed from: t */
    private static final int f107081t = 14;

    /* renamed from: u */
    private static final int f107082u = 15;

    /* renamed from: v */
    private static final int f107083v = 16;

    /* renamed from: w */
    private static final int f107084w = 17;

    /* renamed from: x */
    private static final int f107085x = 18;

    /* renamed from: y */
    private static final int f107086y = 19;

    /* renamed from: z */
    private static final int f107087z = 20;

    /* renamed from: D */
    private Handler f107088D;

    /* renamed from: E */
    private b f107089E;

    /* renamed from: F */
    private Camera f107090F;

    /* renamed from: c */
    private ConditionVariable f107091c = new ConditionVariable();

    /* renamed from: d */
    private Camera.Parameters f107092d;

    /* renamed from: e */
    private RuntimeException f107093e;

    /* renamed from: f */
    private IOException f107094f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.streamer.capture.camera.b$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        private void m113932a(Object obj) throws IOException {
            try {
                C28336b.this.f107090F.setPreviewTexture((SurfaceTexture) obj);
            } catch (IOException e11) {
                throw new RuntimeException(e11);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler
        public void handleMessage(Message message) throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message == null || C28336b.this.f107090F == null) {
                C28336b.this.f107091c.open();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            try {
            } catch (RuntimeException unused) {
                if (message.what != 1 && C28336b.this.f107090F != null) {
                    try {
                        C28336b.this.f107090F.release();
                    } catch (Exception unused2) {
                        Log.e(C28336b.f107066a, "Fail to release the camera.");
                    }
                    C28336b.this.f107090F = null;
                    C28336b.this.f107089E = null;
                }
            }
            switch (message.what) {
                case 1:
                    C28336b.this.f107090F.release();
                    C28336b.this.f107090F = null;
                    C28336b.this.f107089E = null;
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 2:
                    C28336b.this.f107094f = null;
                    try {
                        C28336b.this.f107090F.reconnect();
                    } catch (IOException e11) {
                        C28336b.this.f107094f = e11;
                    }
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 3:
                    C28336b.this.f107090F.unlock();
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 4:
                    C28336b.this.f107090F.lock();
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 5:
                    m113932a(message.obj);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 6:
                    C28336b.this.f107090F.startPreview();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 7:
                    C28336b.this.f107090F.stopPreview();
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 8:
                    C28336b.this.f107090F.setPreviewCallbackWithBuffer((Camera.PreviewCallback) message.obj);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 9:
                    C28336b.this.f107090F.addCallbackBuffer((byte[]) message.obj);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 10:
                    C28336b.this.f107090F.autoFocus((Camera.AutoFocusCallback) message.obj);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 11:
                    C28336b.this.f107090F.cancelAutoFocus();
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 12:
                    C28336b.this.f107090F.setDisplayOrientation(message.arg1);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 13:
                    C28336b.this.f107090F.setZoomChangeListener((Camera.OnZoomChangeListener) message.obj);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 14:
                    C28336b.this.f107090F.setErrorCallback((Camera.ErrorCallback) message.obj);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 15:
                    C28336b.this.f107093e = null;
                    try {
                        C28336b.this.f107090F.setParameters((Camera.Parameters) message.obj);
                    } catch (RuntimeException e12) {
                        C28336b.this.f107093e = e12;
                    }
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 16:
                    C28336b c28336b = C28336b.this;
                    c28336b.f107092d = c28336b.f107090F.getParameters();
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 17:
                    try {
                        C28336b.this.f107090F.setParameters((Camera.Parameters) message.obj);
                    } catch (RuntimeException unused3) {
                        Log.e(C28336b.f107066a, "Camera set parameters failed");
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 18:
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 19:
                    try {
                        C28336b.this.f107090F.setPreviewDisplay((SurfaceHolder) message.obj);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    } catch (IOException e13) {
                        RuntimeException runtimeException = new RuntimeException(e13);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw runtimeException;
                    }
                case 20:
                    C28336b.this.f107090F.setPreviewCallback((Camera.PreviewCallback) message.obj);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 21:
                    try {
                        C28336b.this.f107090F.setPreviewDisplay((SurfaceHolder) message.obj);
                        C28336b.this.f107091c.open();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    } catch (IOException e14) {
                        RuntimeException runtimeException2 = new RuntimeException(e14);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw runtimeException2;
                    }
                case 22:
                    C28336b.this.f107090F.startPreview();
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                case 23:
                    m113932a(message.obj);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                default:
                    RuntimeException runtimeException3 = new RuntimeException("Invalid CameraProxy message=" + message.what);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw runtimeException3;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.capture.camera.b$b */
    public class b {
        /* renamed from: a */
        public void m113933a() {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.sendEmptyMessage(1);
            C28336b.this.f107091c.block();
        }

        /* renamed from: b */
        public void m113944b() throws IOException {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.sendEmptyMessage(2);
            C28336b.this.f107091c.block();
            if (C28336b.this.f107094f != null) {
                throw C28336b.this.f107094f;
            }
        }

        /* renamed from: c */
        public void m113948c() {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.sendEmptyMessage(3);
            C28336b.this.f107091c.block();
        }

        public b() {
        }

        /* renamed from: d */
        public void m113950d() {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.sendEmptyMessage(4);
            C28336b.this.f107091c.block();
        }

        /* renamed from: e */
        public void m113951e() {
            C28336b.this.f107088D.sendEmptyMessage(6);
        }

        /* renamed from: f */
        public void m113952f() {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.sendEmptyMessage(22);
            C28336b.this.f107091c.block();
        }

        /* renamed from: g */
        public void m113953g() {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.sendEmptyMessage(7);
            C28336b.this.f107091c.block();
        }

        /* renamed from: h */
        public void m113954h() {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.sendEmptyMessage(11);
            C28336b.this.f107091c.block();
        }

        /* renamed from: i */
        public Camera.Parameters m113955i() {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.sendEmptyMessage(16);
            C28336b.this.f107091c.block();
            Camera.Parameters parameters = C28336b.this.f107092d;
            C28336b.this.f107092d = null;
            return parameters;
        }

        /* renamed from: a */
        public void m113935a(SurfaceTexture surfaceTexture) {
            C28336b.this.f107088D.obtainMessage(5, surfaceTexture).sendToTarget();
        }

        /* renamed from: c */
        public void m113949c(Camera.Parameters parameters) {
            C28336b.this.f107088D.removeMessages(17);
            C28336b.this.f107088D.obtainMessage(17, parameters).sendToTarget();
        }

        /* renamed from: a */
        public void m113942a(SurfaceHolder surfaceHolder) {
            C28336b.this.f107088D.obtainMessage(19, surfaceHolder).sendToTarget();
        }

        /* renamed from: a */
        public void m113940a(Camera.PreviewCallback previewCallback) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(8, previewCallback).sendToTarget();
            C28336b.this.f107091c.block();
        }

        /* renamed from: b */
        public void m113945b(SurfaceTexture surfaceTexture) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(23, surfaceTexture).sendToTarget();
            C28336b.this.f107091c.block();
        }

        /* renamed from: b */
        public void m113946b(SurfaceHolder surfaceHolder) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(21, surfaceHolder).sendToTarget();
            C28336b.this.f107091c.block();
        }

        /* renamed from: a */
        public void m113943a(byte[] bArr) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(9, bArr).sendToTarget();
            C28336b.this.f107091c.block();
        }

        /* renamed from: b */
        public boolean m113947b(Camera.Parameters parameters) {
            try {
                m113939a(parameters);
                return true;
            } catch (RuntimeException unused) {
                Log.e(C28336b.f107066a, "Camera set parameters failed");
                return false;
            }
        }

        /* renamed from: a */
        public void m113936a(Camera.AutoFocusCallback autoFocusCallback) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(10, autoFocusCallback).sendToTarget();
            C28336b.this.f107091c.block();
        }

        /* renamed from: a */
        public void m113941a(final Camera.ShutterCallback shutterCallback, final Camera.PictureCallback pictureCallback, final Camera.PictureCallback pictureCallback2, final Camera.PictureCallback pictureCallback3) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.post(new Runnable() { // from class: com.ksyun.media.streamer.capture.camera.b.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C28336b.this.f107090F.takePicture(shutterCallback, pictureCallback, pictureCallback2, pictureCallback3);
                    C28336b.this.f107091c.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            C28336b.this.f107091c.block();
        }

        /* renamed from: a */
        public void m113934a(int i11) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(12, i11, 0).sendToTarget();
            C28336b.this.f107091c.block();
        }

        /* renamed from: a */
        public void m113938a(Camera.OnZoomChangeListener onZoomChangeListener) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(13, onZoomChangeListener).sendToTarget();
            C28336b.this.f107091c.block();
        }

        /* renamed from: a */
        public void m113937a(Camera.ErrorCallback errorCallback) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(14, errorCallback).sendToTarget();
            C28336b.this.f107091c.block();
        }

        /* renamed from: a */
        public void m113939a(Camera.Parameters parameters) {
            C28336b.this.f107091c.close();
            C28336b.this.f107088D.obtainMessage(15, parameters).sendToTarget();
            C28336b.this.f107091c.block();
            if (C28336b.this.f107093e != null) {
                throw C28336b.this.f107093e;
            }
        }
    }

    private C28336b() {
        HandlerThread handlerThread = new HandlerThread("Camera Handler Thread");
        handlerThread.start();
        this.f107088D = new a(handlerThread.getLooper());
    }

    /* renamed from: a */
    public static C28336b m113923a() {
        return f107067b;
    }

    /* renamed from: a */
    public b m113931a(int i11) {
        Camera cameraOpen = Camera.open(i11);
        this.f107090F = cameraOpen;
        if (cameraOpen == null) {
            return null;
        }
        b bVar = new b();
        this.f107089E = bVar;
        return bVar;
    }
}
