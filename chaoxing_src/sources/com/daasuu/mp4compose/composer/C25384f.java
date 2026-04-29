package com.daasuu.mp4compose.composer;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25384f {

    /* renamed from: e */
    public static final int f96653e = 12610;

    /* renamed from: a */
    public EGLDisplay f96654a = EGL14.EGL_NO_DISPLAY;

    /* renamed from: b */
    public EGLContext f96655b = EGL14.EGL_NO_CONTEXT;

    /* renamed from: c */
    public EGLSurface f96656c = EGL14.EGL_NO_SURFACE;

    /* renamed from: d */
    public Surface f96657d;

    /* renamed from: b */
    public final void m103750b(EGLContext eGLContext) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f96654a = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            this.f96654a = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f96654a, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
        }
        int[] iArr2 = {12440, 2, 12344};
        EGLDisplay eGLDisplay = this.f96654a;
        EGLConfig eGLConfig = eGLConfigArr[0];
        if (eGLContext == null) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        this.f96655b = EGL14.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr2, 0);
        m103749a("eglCreateContext");
        if (this.f96655b == null) {
            throw new RuntimeException("null context");
        }
        this.f96656c = EGL14.eglCreateWindowSurface(this.f96654a, eGLConfigArr[0], this.f96657d, new int[]{12344}, 0);
        m103749a("eglCreateWindowSurface");
        if (this.f96656c == null) {
            throw new RuntimeException("surface was null");
        }
    }

    /* renamed from: c */
    public void m103751c() {
        EGLDisplay eGLDisplay = this.f96654a;
        EGLSurface eGLSurface = this.f96656c;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f96655b)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: d */
    public void m103752d() {
        EGLDisplay eGLDisplay = this.f96654a;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglDestroySurface(eGLDisplay, this.f96656c);
            EGL14.eglDestroyContext(this.f96654a, this.f96655b);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f96654a);
        }
        this.f96657d.release();
        this.f96654a = EGL14.EGL_NO_DISPLAY;
        this.f96655b = EGL14.EGL_NO_CONTEXT;
        this.f96656c = EGL14.EGL_NO_SURFACE;
        this.f96657d = null;
    }

    /* renamed from: e */
    public void m103753e(long j11) {
        EGLExt.eglPresentationTimeANDROID(this.f96654a, this.f96656c, j11);
    }

    /* renamed from: f */
    public void m103754f() {
        EGL14.eglSwapBuffers(this.f96654a, this.f96656c);
    }

    public C25384f(Surface surface, EGLContext eGLContext) {
        surface.getClass();
        this.f96657d = surface;
        m103750b(eGLContext);
    }

    /* renamed from: a */
    public static void m103749a(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }
}
