package com.huawei.hms.scankit.p319p;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import android.view.TextureView;
import com.huawei.hms.scankit.p319p.C27674k0;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27664j0 {

    /* renamed from: a */
    private C27614e0 f104311a;

    /* renamed from: b */
    private d f104312b;

    /* renamed from: c */
    private b f104313c;

    /* renamed from: d */
    private Camera.PreviewCallback f104314d;

    /* renamed from: e */
    private WeakReference<Context> f104315e;

    /* renamed from: f */
    private C27654i0 f104316f;

    /* renamed from: g */
    private C27644h0 f104317g;

    /* renamed from: h */
    private C27704n0 f104318h;

    /* renamed from: i */
    private C27684l0 f104319i;

    /* renamed from: j */
    private Camera f104320j;

    /* renamed from: k */
    private C27624f0 f104321k;

    /* renamed from: l */
    private String f104322l;

    /* renamed from: m */
    private c f104323m = c.CAMERA_CLOSED;

    /* renamed from: n */
    private int f104324n = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.j0$b */
    public interface b {
        /* renamed from: a */
        void m111535a(Point point);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.j0$c */
    public enum c {
        CAMERA_CLOSED(1),
        CAMERA_OPENED(2),
        CAMERA_INITIALED(3),
        PREVIEW_STARTED(4),
        PREVIEW_STOPPED(5);


        /* renamed from: a */
        private final int f104331a;

        /* renamed from: a */
        public int m111536a() {
            return this.f104331a;
        }

        c(int i11) {
            this.f104331a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.j0$d */
    public interface d {
        /* renamed from: a */
        void mo110898a();

        /* renamed from: b */
        void mo110899b();

        /* renamed from: c */
        void mo110900c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.j0$e */
    public interface e {
        /* renamed from: a */
        void mo110992a(byte[] bArr);
    }

    /* renamed from: a */
    public synchronized void m111513a(e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("CameraManager::setFrameCallback param invalid");
        }
        this.f104314d = new C27630f6(eVar);
    }

    /* renamed from: b */
    public synchronized C27634g0 m111516b() {
        if (this.f104320j == null || this.f104323m.m111536a() == c.CAMERA_CLOSED.m111536a()) {
            return null;
        }
        try {
            return this.f104317g.m111378a();
        } catch (Exception unused) {
            Log.e("CameraManager", "CameraManager::getCameraExposureData failed");
            return null;
        }
    }

    /* renamed from: c */
    public synchronized void m111519c(int i11) {
        if (this.f104320j != null && this.f104323m.m111536a() != c.CAMERA_CLOSED.m111536a()) {
            this.f104317g.m111379a(i11);
        }
    }

    /* renamed from: d */
    public synchronized void m111521d(int i11) {
        if (this.f104320j != null && this.f104323m.m111536a() != c.CAMERA_CLOSED.m111536a()) {
            this.f104318h.m111706a(i11);
        }
    }

    /* renamed from: e */
    public synchronized Point m111522e() {
        return this.f104321k.m111321a();
    }

    /* renamed from: f */
    public synchronized c m111523f() {
        return this.f104323m;
    }

    /* renamed from: g */
    public synchronized C27694m0 m111524g() {
        if (this.f104320j != null && this.f104323m.m111536a() != c.CAMERA_CLOSED.m111536a()) {
            return this.f104318h.m111705a();
        }
        return null;
    }

    /* renamed from: h */
    public synchronized String m111525h() {
        return this.f104322l;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m111526i() {
        boolean z11;
        if (this.f104320j != null) {
            z11 = this.f104323m.m111536a() >= c.CAMERA_OPENED.m111536a();
        }
        return z11;
    }

    /* renamed from: j */
    public synchronized boolean m111527j() {
        return this.f104318h.m111708b();
    }

    /* renamed from: k */
    public synchronized void m111528k() {
        this.f104313c = null;
    }

    /* renamed from: l */
    public synchronized void m111529l() {
        try {
            try {
                if (this.f104323m.m111536a() == c.PREVIEW_STARTED.m111536a()) {
                    m111509a();
                    m111534q();
                    this.f104323m = c.PREVIEW_STOPPED;
                }
                if (m111525h().equals("torch")) {
                    m111514a(C37120q0.f137322e);
                }
                if (this.f104323m.m111536a() >= c.CAMERA_OPENED.m111536a()) {
                    this.f104323m = c.CAMERA_CLOSED;
                    Camera camera = this.f104320j;
                    if (camera != null) {
                        camera.setPreviewCallback(null);
                        this.f104320j.stopPreview();
                        this.f104320j.release();
                        this.f104320j = null;
                    }
                    d dVar = this.f104312b;
                    if (dVar != null) {
                        dVar.mo110900c();
                    }
                }
            } catch (RuntimeException unused) {
                Log.e("CameraManager", "CameraManager::onPause failed");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: m */
    public synchronized void m111530m() {
        c cVar = this.f104323m;
        if (cVar == c.CAMERA_CLOSED || cVar == c.PREVIEW_STOPPED) {
            int iM111508a = m111508a(this.f104311a.m111267b());
            Log.i("CameraManager", "onResume: " + iM111508a);
            try {
                this.f104320j = Camera.open(iM111508a);
            } catch (RuntimeException e11) {
                Log.e("CameraManager", "CameraManager::Camera open failed, " + e11.getMessage());
            }
            if (this.f104320j == null) {
                Log.e("CameraManager", "CameraManager::initCamera failed");
                d dVar = this.f104312b;
                if (dVar != null) {
                    dVar.mo110899b();
                }
            } else {
                d dVar2 = this.f104312b;
                if (dVar2 != null) {
                    dVar2.mo110898a();
                }
                this.f104323m = c.CAMERA_OPENED;
            }
        }
    }

    /* renamed from: n */
    public synchronized void m111531n() {
        Camera camera;
        if (this.f104323m.m111536a() < c.CAMERA_OPENED.m111536a()) {
            return;
        }
        if (this.f104311a.m111268c() != 0 && (camera = this.f104320j) != null) {
            camera.setPreviewCallback(new f());
        }
    }

    /* renamed from: o */
    public synchronized void m111532o() {
        try {
            if (this.f104311a.m111268c() == 1) {
                Log.d("CameraManager", "CameraManager::requestPreviewFrame PREVIEW_ONE_SHOT");
                if (this.f104323m == c.PREVIEW_STOPPED) {
                    return;
                }
                Camera camera = this.f104320j;
                if (camera != null) {
                    camera.setOneShotPreviewCallback(this.f104314d);
                }
            } else if (this.f104311a.m111268c() == 0) {
                Log.d("CameraManager", "CameraManager::requestPreviewFrame PICTURE_MODE");
                if (this.f104323m == c.PREVIEW_STOPPED) {
                    m111533p();
                }
            } else if (this.f104311a.m111268c() == 2) {
                Log.d("CameraManager", "CameraManager::requestPreviewFrame PREVIEW_MULTI_SHOT");
                if (this.f104323m == c.PREVIEW_STOPPED) {
                    return;
                }
                Camera camera2 = this.f104320j;
                if (camera2 != null) {
                    camera2.setPreviewCallback(this.f104314d);
                }
            } else {
                Log.w("CameraManager", "CameraManager::requestPreviewFrame unknown mode");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: p */
    public synchronized void m111533p() {
        try {
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "stopPreview error");
        }
        if (this.f104323m.m111536a() < c.CAMERA_INITIALED.m111536a()) {
            Log.w("CameraManager", "CameraManager::startPreview camera is not initialed yet");
            return;
        }
        Camera camera = this.f104320j;
        if (camera != null) {
            camera.startPreview();
            this.f104323m = c.PREVIEW_STARTED;
        }
    }

    /* renamed from: q */
    public synchronized void m111534q() {
        try {
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "stopPreview error");
        }
        if (this.f104323m.m111536a() < c.PREVIEW_STARTED.m111536a()) {
            Log.w("CameraManager", "CameraManager::startPreview camera is not startPreview yet");
            return;
        }
        Camera camera = this.f104320j;
        if (camera != null) {
            camera.setPreviewCallback(null);
            this.f104320j.stopPreview();
            this.f104323m = c.PREVIEW_STOPPED;
        }
    }

    public C27664j0(Context context, C27614e0 c27614e0) {
        if (context != null && c27614e0 != null) {
            this.f104315e = new WeakReference<>(context);
            this.f104311a = c27614e0;
            this.f104322l = c27614e0.m111271f();
            this.f104321k = new C27624f0();
            this.f104317g = new C27644h0();
            this.f104318h = new C27704n0();
            this.f104319i = new C27684l0();
            return;
        }
        throw new IllegalArgumentException("CameraManager constructor param invalid");
    }

    /* renamed from: a */
    public synchronized void m111512a(d dVar) {
        if (dVar != null) {
            this.f104312b = dVar;
        } else {
            throw new IllegalArgumentException("CameraManager::setCameraStatusListener param invalid");
        }
    }

    /* renamed from: c */
    public synchronized C27674k0 m111518c() {
        if (this.f104320j != null && this.f104323m.m111536a() != c.CAMERA_CLOSED.m111536a()) {
            return this.f104319i.m111615a();
        }
        return null;
    }

    /* renamed from: d */
    public synchronized int m111520d() {
        return this.f104311a.m111269d();
    }

    /* renamed from: b */
    public synchronized void m111517b(int i11) {
        if (this.f104311a != null && this.f104320j != null && this.f104323m.m111536a() >= c.CAMERA_OPENED.m111536a()) {
            this.f104311a.m111265a(i11);
            try {
                try {
                    this.f104320j.setDisplayOrientation(i11);
                } catch (RuntimeException unused) {
                    Log.e("CameraManager", "setDisplayOrientation RuntimeException");
                }
            } catch (Exception unused2) {
                Log.e("CameraManager", "setDisplayOrientation Exception");
            }
        }
    }

    /* renamed from: a */
    public synchronized void m111511a(TextureView textureView) throws IOException {
        try {
            if (textureView != null) {
                if (this.f104323m.m111536a() != c.CAMERA_OPENED.m111536a()) {
                    Log.w("CameraManager", "CameraManager::initCamera camera is not opened yet");
                    m111530m();
                }
                this.f104317g.m111380a(this.f104320j);
                this.f104318h.m111707a(this.f104320j);
                this.f104319i.m111616a(this.f104320j);
                Camera camera = this.f104320j;
                if (camera != null) {
                    camera.setPreviewTexture(textureView.getSurfaceTexture());
                }
                this.f104321k.m111322a(this.f104320j, this.f104311a);
                Camera camera2 = this.f104320j;
                if (camera2 != null) {
                    camera2.setDisplayOrientation(this.f104311a.m111269d());
                }
                b bVar = this.f104313c;
                if (bVar != null) {
                    bVar.m111535a(this.f104321k.m111321a());
                }
                this.f104323m = c.CAMERA_INITIALED;
            } else {
                throw new IllegalArgumentException("CameraManager::initCamera SurfaceHolder is null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized void m111514a(String str) {
        try {
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "CameraManager::setTorchStatus error");
        }
        if (this.f104320j != null && this.f104323m.m111536a() != c.CAMERA_CLOSED.m111536a()) {
            if (C37120q0.f137322e.equals(str) || "torch".equals(str)) {
                Camera.Parameters parameters = this.f104320j.getParameters();
                parameters.setFlashMode(str);
                this.f104320j.setParameters(parameters);
                this.f104322l = str;
            }
        }
    }

    /* renamed from: a */
    public synchronized void m111510a(Rect rect, boolean z11) {
        try {
            if (this.f104320j == null) {
                return;
            }
            if (this.f104316f == null) {
                this.f104316f = new C27654i0(this.f104320j);
            }
            this.f104316f.m111430a(rect, this.f104321k.m111321a().x, this.f104321k.m111321a().y, z11, this.f104311a.m111267b() == 1);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized void m111509a() {
        C27654i0 c27654i0 = this.f104316f;
        if (c27654i0 != null) {
            c27654i0.m111432e();
            this.f104316f = null;
        }
    }

    /* renamed from: a */
    public synchronized void m111515a(List<C27674k0.a> list) {
        if (this.f104320j != null && this.f104323m.m111536a() != c.CAMERA_CLOSED.m111536a()) {
            this.f104319i.m111617a(list);
        }
    }

    /* renamed from: a */
    private int m111508a(int i11) {
        if (i11 != 0 && i11 != 1) {
            return 0;
        }
        try {
            int numberOfCameras = Camera.getNumberOfCameras();
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            for (int i12 = 0; i12 < numberOfCameras; i12++) {
                Camera.getCameraInfo(i12, cameraInfo);
                if (cameraInfo.facing == i11) {
                    Log.i("CameraManager", "findCameraId: " + i12);
                    return i12;
                }
            }
        } catch (RuntimeException unused) {
            Log.e("CameraManager", "getCameraInfo RuntimeException");
        } catch (Exception unused2) {
            Log.e("CameraManager", "getCameraInfo Exception");
        }
        return 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.j0$f */
    public static class f implements Camera.PreviewCallback {
        private f() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }
    }
}
