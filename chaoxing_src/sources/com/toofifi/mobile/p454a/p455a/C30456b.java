package com.toofifi.mobile.p454a.p455a;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30456b implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    public C30455a f116008a;

    /* renamed from: b */
    public SurfaceTexture f116009b;

    /* renamed from: c */
    public EGLDisplay f116010c = EGL14.EGL_NO_DISPLAY;

    /* renamed from: d */
    public EGLContext f116011d;

    /* renamed from: e */
    public EGLContext f116012e;

    /* renamed from: f */
    public EGLSurface f116013f;

    /* renamed from: g */
    public EGLSurface f116014g;

    /* renamed from: h */
    public Surface f116015h;

    /* renamed from: i */
    public int f116016i;

    /* renamed from: j */
    public int f116017j;

    /* renamed from: k */
    public int f116018k;

    /* renamed from: l */
    public boolean f116019l;

    /* renamed from: m */
    public boolean f116020m;

    /* renamed from: n */
    public long f116021n;

    /* renamed from: o */
    public long f116022o;

    /* renamed from: p */
    public a f116023p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.a.a.b$a */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            C30456b.this.m123563g();
        }
    }

    /* renamed from: f */
    public void m123562f() {
        this.f116020m = false;
        Log.e("tff_opengl", "stop capture,begin loop wait tag_opgl_v2_thread_run == 0,tag_opgl_v2_thread_run=" + C40428h.f147572S);
        int i11 = 100;
        while (i11 > 0) {
            i11--;
            if (C40428h.f147572S == 0) {
                break;
            } else {
                SystemClock.sleep(30L);
            }
        }
        Log.e("tff_opengl", "stop capture,end loop wait tag_opgl_v2_thread_run == 0,tag_opgl_v2_thread_run=" + C40428h.f147572S + ",count=" + i11);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f116019l = true;
    }

    /* renamed from: a */
    public Surface m123557a() {
        return this.f116015h;
    }

    /* renamed from: b */
    public void m123558b() {
        EGLDisplay eGLDisplay = this.f116010c;
        EGLSurface eGLSurface = this.f116013f;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f116011d)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: c */
    public void m123559c(int i11) {
        this.f116018k = 1000 / i11;
        Log.e("fri_changed", "mFrameRate=" + i11 + ",mFrameInterval=" + this.f116018k);
    }

    /* renamed from: d */
    public final void m123560d(Surface surface) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f116010c = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        boolean zEglInitialize = EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig eGLConfig = null;
        if (!zEglInitialize) {
            this.f116010c = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f116010c, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
        }
        EGLConfig[] eGLConfigArr2 = new EGLConfig[1];
        if (EGL14.eglChooseConfig(this.f116010c, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, 0, eGLConfigArr2, 0, 1, new int[1], 0)) {
            eGLConfig = eGLConfigArr2[0];
        } else {
            Log.w("EncodeDecodeSurface", "unable to find RGB8888 / 2 EGLConfig");
        }
        int[] iArr2 = {12440, 2, 12344};
        this.f116011d = EGL14.eglCreateContext(this.f116010c, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, iArr2, 0);
        m123561e("eglCreateContext");
        EGLContext eGLContext = this.f116011d;
        if (eGLContext == null) {
            throw new RuntimeException("null context");
        }
        this.f116012e = EGL14.eglCreateContext(this.f116010c, eGLConfig, eGLContext, iArr2, 0);
        m123561e("eglCreateContext");
        if (this.f116012e == null) {
            throw new RuntimeException("null context2");
        }
        this.f116013f = EGL14.eglCreatePbufferSurface(this.f116010c, eGLConfigArr[0], new int[]{12375, this.f116016i, 12374, this.f116017j, 12344}, 0);
        m123561e("eglCreatePbufferSurface");
        if (this.f116013f == null) {
            throw new RuntimeException("surface was null");
        }
        this.f116014g = EGL14.eglCreateWindowSurface(this.f116010c, eGLConfig, surface, new int[]{12344}, 0);
        m123561e("eglCreateWindowSurface");
        if (this.f116014g == null) {
            throw new RuntimeException("surface was null");
        }
    }

    /* renamed from: g */
    public void m123563g() throws InterruptedException {
        Log.e("tff_opengl", "OpenGlInfo() enter,tag_opgl_v2_thread_run=" + C40428h.f147572S);
        this.f116020m = true;
        C40428h.f147572S = 1;
        while (this.f116020m) {
            EGLDisplay eGLDisplay = this.f116010c;
            EGLSurface eGLSurface = this.f116014g;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f116012e)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
            if (this.f116019l) {
                this.f116019l = false;
                this.f116009b.updateTexImage();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f116022o = jCurrentTimeMillis;
            long j11 = jCurrentTimeMillis - this.f116021n;
            long j12 = this.f116018k;
            if (j11 >= j12) {
                this.f116008a.m123556c();
                if (this.f116020m) {
                    EGL14.eglSwapBuffers(this.f116010c, this.f116014g);
                    EGL14.eglGetError();
                }
                this.f116021n = this.f116022o;
            } else {
                long j13 = j12 - j11;
                if (j13 > 0 && j13 < j12 && this.f116020m) {
                    try {
                        Thread.sleep(j13);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        if (this.f116008a != null) {
            EGLDisplay eGLDisplay2 = this.f116010c;
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(this.f116010c, this.f116013f);
            EGL14.eglDestroyContext(this.f116010c, this.f116011d);
            EGL14.eglDestroySurface(this.f116010c, this.f116014g);
            EGL14.eglDestroyContext(this.f116010c, this.f116012e);
            EGL14.eglTerminate(this.f116010c);
            this.f116008a = null;
        }
        C40428h.f147572S = 0;
        Log.e("tff_opengl", "OpenGlInfo() exit,tag_opgl_v2_thread_run=" + C40428h.f147572S);
    }

    /* renamed from: h */
    public final void m123564h() {
        C30455a c30455a = new C30455a();
        this.f116008a = c30455a;
        c30455a.m123555b();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f116008a.m123554a());
        this.f116009b = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.f116016i, this.f116017j);
        this.f116009b.setOnFrameAvailableListener(this);
        this.f116015h = new Surface(this.f116009b);
    }

    public C30456b(Surface surface, int i11, int i12, int i13) {
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        this.f116011d = eGLContext;
        this.f116012e = eGLContext;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.f116013f = eGLSurface;
        this.f116014g = eGLSurface;
        this.f116019l = true;
        this.f116020m = false;
        this.f116021n = 0L;
        this.f116016i = i11;
        this.f116017j = i12;
        m123559c(i13);
        m123560d(surface);
        m123558b();
        m123564h();
        a aVar = new a();
        this.f116023p = aVar;
        aVar.start();
    }

    /* renamed from: e */
    public final void m123561e(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }
}
