package com.ksyun.media.streamer.util.gles;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.gles.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28443a {

    /* renamed from: a */
    public static final int f108191a = 1;

    /* renamed from: b */
    public static final int f108192b = 2;

    /* renamed from: c */
    private static final String f108193c = "Egl10Core";

    /* renamed from: d */
    private static final int f108194d = 12440;

    /* renamed from: e */
    private static final int f108195e = 4;

    /* renamed from: f */
    private static final int f108196f = 64;

    /* renamed from: g */
    private static final int f108197g = 12610;

    /* renamed from: h */
    private EGLDisplay f108198h;

    /* renamed from: i */
    private EGLContext f108199i;

    /* renamed from: j */
    private EGLConfig f108200j;

    /* renamed from: k */
    private int f108201k;

    public C28443a() {
        this(null, 0);
    }

    /* renamed from: b */
    private EGLConfig m114599b(int i11, int i12) {
        int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, i12 >= 3 ? 68 : 4, 12344, 0, 12344};
        if ((i11 & 1) != 0) {
            iArr[10] = 12610;
            iArr[11] = 1;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (m114601d().eglChooseConfig(this.f108198h, iArr, eGLConfigArr, 1, new int[1])) {
            return eGLConfigArr[0];
        }
        Log.w(f108193c, "unable to find RGB8888 / " + i12 + " EGLConfig");
        return null;
    }

    /* renamed from: a */
    public void m114605a() {
        EGLDisplay eGLDisplay = this.f108198h;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLDisplay eGLDisplay2 = EGL10.EGL_NO_DISPLAY;
        if (eGLDisplay != eGLDisplay2) {
            EGL10 egl10M114601d = m114601d();
            EGLDisplay eGLDisplay3 = this.f108198h;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10M114601d.eglMakeCurrent(eGLDisplay3, eGLSurface, eGLSurface, eGLContext);
            m114601d().eglDestroyContext(this.f108198h, this.f108199i);
            m114601d().eglTerminate(this.f108198h);
        }
        this.f108198h = eGLDisplay2;
        this.f108199i = eGLContext;
        this.f108200j = null;
    }

    /* renamed from: c */
    public boolean m114611c(EGLSurface eGLSurface) {
        return m114601d().eglSwapBuffers(this.f108198h, eGLSurface);
    }

    /* renamed from: d */
    public boolean m114612d(EGLSurface eGLSurface) {
        return this.f108199i.equals(m114601d().eglGetCurrentContext()) && eGLSurface.equals(m114601d().eglGetCurrentSurface(12377));
    }

    public C28443a(EGLContext eGLContext, int i11) {
        EGLConfig eGLConfigM114599b;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        this.f108198h = eGLDisplay;
        EGLContext eGLContext2 = EGL10.EGL_NO_CONTEXT;
        this.f108199i = eGLContext2;
        this.f108200j = null;
        this.f108201k = -1;
        eGLContext = eGLContext == null ? eGLContext2 : eGLContext;
        EGLDisplay eGLDisplayEglGetDisplay = m114601d().eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f108198h = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == eGLDisplay) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        if (!m114601d().eglInitialize(this.f108198h, new int[2])) {
            this.f108198h = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        if ((i11 & 2) != 0 && (eGLConfigM114599b = m114599b(i11, 3)) != null) {
            EGLContext eGLContextEglCreateContext = m114601d().eglCreateContext(this.f108198h, eGLConfigM114599b, eGLContext, new int[]{f108194d, 3, 12344});
            if (m114601d().eglGetError() == 12288) {
                this.f108200j = eGLConfigM114599b;
                this.f108199i = eGLContextEglCreateContext;
                this.f108201k = 3;
            }
        }
        if (this.f108199i == eGLContext2) {
            EGLConfig eGLConfigM114599b2 = m114599b(i11, 2);
            if (eGLConfigM114599b2 == null) {
                throw new RuntimeException("Unable to find a suitable EGLConfig");
            }
            EGLContext eGLContextEglCreateContext2 = m114601d().eglCreateContext(this.f108198h, eGLConfigM114599b2, eGLContext, new int[]{f108194d, 2, 12344});
            m114600b("eglCreateContext");
            this.f108200j = eGLConfigM114599b2;
            this.f108199i = eGLContextEglCreateContext2;
            this.f108201k = 2;
        }
        int[] iArr = new int[1];
        m114601d().eglQueryContext(this.f108198h, this.f108199i, f108194d, iArr);
        Log.d(f108193c, "EGLContext created, client version " + iArr[0]);
    }

    /* renamed from: c */
    public int m114610c() {
        return this.f108201k;
    }

    public void finalize() throws Throwable {
        try {
            if (this.f108198h != EGL10.EGL_NO_DISPLAY) {
                Log.w(f108193c, "WARNING: EglCore was not explicitly released -- state may be leaked");
                m114605a();
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: d */
    private static EGL10 m114601d() {
        return (EGL10) EGLContext.getEGL();
    }

    /* renamed from: a */
    public void m114606a(EGLSurface eGLSurface) {
        m114601d().eglDestroySurface(this.f108198h, eGLSurface);
    }

    /* renamed from: a */
    public EGLSurface m114604a(Object obj) {
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            throw new RuntimeException("invalid surface: " + obj);
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = m114601d().eglCreateWindowSurface(this.f108198h, this.f108200j, obj, new int[]{12344});
        m114600b("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new RuntimeException("surface was null");
    }

    /* renamed from: b */
    public void m114609b(EGLSurface eGLSurface) {
        if (this.f108198h == EGL10.EGL_NO_DISPLAY) {
            Log.d(f108193c, "NOTE: makeCurrent w/o display");
        }
        if (!m114601d().eglMakeCurrent(this.f108198h, eGLSurface, eGLSurface, this.f108199i)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: b */
    public void m114608b() {
        EGL10 egl10M114601d = m114601d();
        EGLDisplay eGLDisplay = this.f108198h;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        if (!egl10M114601d.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: b */
    private void m114600b(String str) {
        int iEglGetError = m114601d().eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }

    /* renamed from: a */
    public EGLSurface m114603a(int i11, int i12) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = m114601d().eglCreatePbufferSurface(this.f108198h, this.f108200j, new int[]{12375, i11, 12374, i12, 12344});
        m114600b("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new RuntimeException("surface was null");
    }

    /* renamed from: a */
    public void m114607a(EGLSurface eGLSurface, EGLSurface eGLSurface2) {
        if (this.f108198h == EGL10.EGL_NO_DISPLAY) {
            Log.d(f108193c, "NOTE: makeCurrent w/o display");
        }
        if (!m114601d().eglMakeCurrent(this.f108198h, eGLSurface, eGLSurface2, this.f108199i)) {
            throw new RuntimeException("eglMakeCurrent(draw,read) failed");
        }
    }

    /* renamed from: a */
    public int m114602a(EGLSurface eGLSurface, int i11) {
        int[] iArr = new int[1];
        m114601d().eglQuerySurface(this.f108198h, eGLSurface, i11, iArr);
        return iArr[0];
    }

    /* renamed from: a */
    public static void m114598a(String str) {
        Log.i(f108193c, "Current EGL (" + str + "): display=" + m114601d().eglGetCurrentDisplay() + ", context=" + m114601d().eglGetCurrentContext() + ", surface=" + m114601d().eglGetCurrentSurface(12377));
    }
}
