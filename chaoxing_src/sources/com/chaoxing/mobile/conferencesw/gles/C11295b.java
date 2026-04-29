package com.chaoxing.mobile.conferencesw.gles;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(18)
/* renamed from: com.chaoxing.mobile.conferencesw.gles.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C11295b {

    /* renamed from: e */
    public static final String f38207e = "b";

    /* renamed from: f */
    public static final int f38208f = 1;

    /* renamed from: g */
    public static final int f38209g = 2;

    /* renamed from: h */
    public static final int f38210h = 12610;

    /* renamed from: a */
    public EGLDisplay f38211a;

    /* renamed from: b */
    public EGLContext f38212b;

    /* renamed from: c */
    public EGLConfig f38213c;

    /* renamed from: d */
    public int f38214d;

    public C11295b() {
        this(null, 0);
    }

    /* renamed from: d */
    public final EGLConfig m43223d(int flags, int version) {
        int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, version >= 3 ? 68 : 4, 12344, 0, 12344};
        if ((flags & 1) != 0) {
            iArr[10] = 12610;
            iArr[11] = 1;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(this.f38211a, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        C6335d.m22919d().mo22911w(f38207e, "unable to find RGB8888 / " + version + " EGLConfig");
        return null;
    }

    /* renamed from: k */
    public int m43229k(EGLSurface eglSurface, int what) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.f38211a, eglSurface, what, iArr, 0);
        return iArr[0];
    }

    public C11295b(EGLContext sharedContext, int flags) {
        EGLConfig eGLConfigM43223d;
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        this.f38211a = eGLDisplay;
        this.f38212b = EGL14.EGL_NO_CONTEXT;
        this.f38213c = null;
        this.f38214d = -1;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("EGL already set up");
        }
        sharedContext = sharedContext == null ? EGL14.EGL_NO_CONTEXT : sharedContext;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f38211a = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            this.f38211a = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        if ((flags & 2) != 0 && (eGLConfigM43223d = m43223d(flags, 3)) != null) {
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f38211a, eGLConfigM43223d, sharedContext, new int[]{12440, 3, 12344}, 0);
            if (EGL14.eglGetError() == 12288) {
                this.f38213c = eGLConfigM43223d;
                this.f38212b = eGLContextEglCreateContext;
                this.f38214d = 3;
            }
        }
        if (this.f38212b == EGL14.EGL_NO_CONTEXT) {
            EGLConfig eGLConfigM43223d2 = m43223d(flags, 2);
            if (eGLConfigM43223d2 == null) {
                throw new RuntimeException("Unable to find a suitable EGLConfig");
            }
            EGLContext eGLContextEglCreateContext2 = EGL14.eglCreateContext(this.f38211a, eGLConfigM43223d2, sharedContext, new int[]{12440, 2, 12344}, 0);
            m43220a("eglCreateContext");
            this.f38213c = eGLConfigM43223d2;
            this.f38212b = eGLContextEglCreateContext2;
            this.f38214d = 2;
        }
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f38211a, this.f38212b, 12440, iArr2, 0);
        C6335d.m22919d().mo22905d(f38207e, "EGLContext created, client version " + iArr2[0]);
    }

    /* renamed from: b */
    public EGLSurface m43221b(int width, int height) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f38211a, this.f38213c, new int[]{12375, width, 12374, height, 12344}, 0);
        m43220a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new RuntimeException("surface was null");
    }

    /* renamed from: c */
    public EGLSurface m43222c(Object surface) {
        if (!(surface instanceof Surface) && !(surface instanceof SurfaceTexture)) {
            throw new RuntimeException("invalid surface: " + surface);
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.f38211a, this.f38213c, surface, new int[]{12344}, 0);
        m43220a("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new RuntimeException("surface was null");
    }

    /* renamed from: e */
    public int m43224e() {
        return this.f38214d;
    }

    /* renamed from: f */
    public boolean m43225f(EGLSurface eglSurface) {
        return this.f38212b.equals(EGL14.eglGetCurrentContext()) && eglSurface.equals(EGL14.eglGetCurrentSurface(12377));
    }

    public void finalize() throws Throwable {
        try {
            if (this.f38211a != EGL14.EGL_NO_DISPLAY) {
                C6335d.m22919d().mo22911w(f38207e, "WARNING: EglCore was not explicitly released -- state may be leaked");
                m43230l();
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: h */
    public void m43226h(EGLSurface eglSurface) {
        if (this.f38211a == EGL14.EGL_NO_DISPLAY) {
            C6335d.m22919d().mo22905d(f38207e, "NOTE: makeCurrent w/o display");
        }
        if (!EGL14.eglMakeCurrent(this.f38211a, eglSurface, eglSurface, this.f38212b)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: i */
    public void m43227i(EGLSurface drawSurface, EGLSurface readSurface) {
        if (this.f38211a == EGL14.EGL_NO_DISPLAY) {
            C6335d.m22919d().mo22905d(f38207e, "NOTE: makeCurrent w/o display");
        }
        if (!EGL14.eglMakeCurrent(this.f38211a, drawSurface, readSurface, this.f38212b)) {
            throw new RuntimeException("eglMakeCurrent(draw,read) failed");
        }
    }

    /* renamed from: j */
    public void m43228j() {
        EGLDisplay eGLDisplay = this.f38211a;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: l */
    public void m43230l() {
        EGLDisplay eGLDisplay = this.f38211a;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.f38211a, this.f38212b);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f38211a);
        }
        this.f38211a = EGL14.EGL_NO_DISPLAY;
        this.f38212b = EGL14.EGL_NO_CONTEXT;
        this.f38213c = null;
    }

    /* renamed from: m */
    public void m43231m(EGLSurface eglSurface) {
        EGL14.eglDestroySurface(this.f38211a, eglSurface);
    }

    /* renamed from: n */
    public void m43232n(EGLSurface eglSurface, long nsecs) {
        EGLExt.eglPresentationTimeANDROID(this.f38211a, eglSurface, nsecs);
    }

    /* renamed from: o */
    public boolean m43233o(EGLSurface eglSurface) {
        return EGL14.eglSwapBuffers(this.f38211a, eglSurface);
    }

    /* renamed from: g */
    public static void m43219g(String msg) {
        EGLDisplay eGLDisplayEglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        EGLSurface eGLSurfaceEglGetCurrentSurface = EGL14.eglGetCurrentSurface(12377);
        C6335d.m22919d().mo22909i("EglCore", "Current EGL (" + msg + "): display=" + eGLDisplayEglGetCurrentDisplay + ", context=" + eGLContextEglGetCurrentContext + ", surface=" + eGLSurfaceEglGetCurrentSurface);
    }

    /* renamed from: a */
    public final void m43220a(String msg) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new RuntimeException(msg + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }
}
