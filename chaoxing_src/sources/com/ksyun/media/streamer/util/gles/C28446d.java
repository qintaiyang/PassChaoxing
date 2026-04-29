package com.ksyun.media.streamer.util.gles;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.util.Log;
import android.view.Surface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(18)
/* renamed from: com.ksyun.media.streamer.util.gles.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28446d {

    /* renamed from: a */
    public static final int f108208a = 1;

    /* renamed from: b */
    public static final int f108209b = 2;

    /* renamed from: c */
    private static final String f108210c = "EglCore";

    /* renamed from: d */
    private static final int f108211d = 12610;

    /* renamed from: e */
    private EGLDisplay f108212e;

    /* renamed from: f */
    private EGLContext f108213f;

    /* renamed from: g */
    private EGLConfig f108214g;

    /* renamed from: h */
    private int f108215h;

    public C28446d() {
        this(null, 0);
    }

    /* renamed from: b */
    private EGLConfig m114624b(int i11, int i12) {
        int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, i12 >= 3 ? 68 : 4, 12344, 0, 12344};
        if ((i11 & 1) != 0) {
            iArr[10] = 12610;
            iArr[11] = 1;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(this.f108212e, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        Log.w(f108210c, "unable to find RGB8888 / " + i12 + " EGLConfig");
        return null;
    }

    /* renamed from: a */
    public void m114629a() {
        EGLDisplay eGLDisplay = this.f108212e;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.f108212e, this.f108213f);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f108212e);
        }
        this.f108212e = EGL14.EGL_NO_DISPLAY;
        this.f108213f = EGL14.EGL_NO_CONTEXT;
        this.f108214g = null;
    }

    /* renamed from: c */
    public boolean m114636c(EGLSurface eGLSurface) {
        return EGL14.eglSwapBuffers(this.f108212e, eGLSurface);
    }

    public C28446d(EGLContext eGLContext, int i11) {
        EGLConfig eGLConfigM114624b;
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        this.f108212e = eGLDisplay;
        this.f108213f = EGL14.EGL_NO_CONTEXT;
        this.f108214g = null;
        this.f108215h = -1;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("EGL already set up");
        }
        eGLContext = eGLContext == null ? EGL14.EGL_NO_CONTEXT : eGLContext;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f108212e = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            this.f108212e = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        if ((i11 & 2) != 0 && (eGLConfigM114624b = m114624b(i11, 3)) != null) {
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f108212e, eGLConfigM114624b, eGLContext, new int[]{12440, 3, 12344}, 0);
            if (EGL14.eglGetError() == 12288) {
                this.f108214g = eGLConfigM114624b;
                this.f108213f = eGLContextEglCreateContext;
                this.f108215h = 3;
            }
        }
        if (this.f108213f == EGL14.EGL_NO_CONTEXT) {
            EGLConfig eGLConfigM114624b2 = m114624b(i11, 2);
            if (eGLConfigM114624b2 == null) {
                throw new RuntimeException("Unable to find a suitable EGLConfig");
            }
            EGLContext eGLContextEglCreateContext2 = EGL14.eglCreateContext(this.f108212e, eGLConfigM114624b2, eGLContext, new int[]{12440, 2, 12344}, 0);
            m114625b("eglCreateContext");
            this.f108214g = eGLConfigM114624b2;
            this.f108213f = eGLContextEglCreateContext2;
            this.f108215h = 2;
        }
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f108212e, this.f108213f, 12440, iArr2, 0);
        Log.d(f108210c, "EGLContext created, client version " + iArr2[0]);
    }

    /* renamed from: c */
    public int m114635c() {
        return this.f108215h;
    }

    /* renamed from: d */
    public boolean m114637d(EGLSurface eGLSurface) {
        return this.f108213f.equals(EGL14.eglGetCurrentContext()) && eGLSurface.equals(EGL14.eglGetCurrentSurface(12377));
    }

    public void finalize() throws Throwable {
        try {
            if (this.f108212e != EGL14.EGL_NO_DISPLAY) {
                Log.w(f108210c, "WARNING: EglCore was not explicitly released -- state may be leaked");
                m114629a();
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: a */
    public void m114630a(EGLSurface eGLSurface) {
        EGL14.eglDestroySurface(this.f108212e, eGLSurface);
    }

    /* renamed from: b */
    public void m114634b(EGLSurface eGLSurface) {
        if (this.f108212e == EGL14.EGL_NO_DISPLAY) {
            Log.d(f108210c, "NOTE: makeCurrent w/o display");
        }
        if (!EGL14.eglMakeCurrent(this.f108212e, eGLSurface, eGLSurface, this.f108213f)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: a */
    public EGLSurface m114628a(Object obj) {
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            throw new RuntimeException("invalid surface: " + obj);
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.f108212e, this.f108214g, obj, new int[]{12344}, 0);
        m114625b("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new RuntimeException("surface was null");
    }

    /* renamed from: b */
    public void m114633b() {
        EGLDisplay eGLDisplay = this.f108212e;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: b */
    private void m114625b(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }

    /* renamed from: a */
    public EGLSurface m114627a(int i11, int i12) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f108212e, this.f108214g, new int[]{12375, i11, 12374, i12, 12344}, 0);
        m114625b("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new RuntimeException("surface was null");
    }

    /* renamed from: a */
    public void m114632a(EGLSurface eGLSurface, EGLSurface eGLSurface2) {
        if (this.f108212e == EGL14.EGL_NO_DISPLAY) {
            Log.d(f108210c, "NOTE: makeCurrent w/o display");
        }
        if (!EGL14.eglMakeCurrent(this.f108212e, eGLSurface, eGLSurface2, this.f108213f)) {
            throw new RuntimeException("eglMakeCurrent(draw,read) failed");
        }
    }

    /* renamed from: a */
    public void m114631a(EGLSurface eGLSurface, long j11) {
        EGLExt.eglPresentationTimeANDROID(this.f108212e, eGLSurface, j11);
    }

    /* renamed from: a */
    public int m114626a(EGLSurface eGLSurface, int i11) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.f108212e, eGLSurface, i11, iArr, 0);
        return iArr[0];
    }

    /* renamed from: a */
    public static void m114623a(String str) {
        Log.i(f108210c, "Current EGL (" + str + "): display=" + EGL14.eglGetCurrentDisplay() + ", context=" + EGL14.eglGetCurrentContext() + ", surface=" + EGL14.eglGetCurrentSurface(12377));
    }
}
