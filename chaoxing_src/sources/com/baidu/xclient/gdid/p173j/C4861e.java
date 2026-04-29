package com.baidu.xclient.gdid.p173j;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.baidu.xclient.gdid.j.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4861e {

    /* renamed from: a */
    public EGL10 f13766a;

    /* renamed from: b */
    public EGLDisplay f13767b;

    /* renamed from: c */
    public EGLConfig f13768c;

    /* renamed from: d */
    public EGLSurface f13769d;

    /* renamed from: e */
    public EGLContext f13770e;

    /* renamed from: f */
    public GL10 f13771f;

    /* renamed from: h */
    public Object f13773h;

    /* renamed from: g */
    public int f13772g = 1;

    /* renamed from: i */
    public int f13774i = 8;

    /* renamed from: j */
    public int f13775j = 8;

    /* renamed from: k */
    public int f13776k = 8;

    /* renamed from: l */
    public int f13777l = 8;

    /* renamed from: m */
    public int f13778m = 16;

    /* renamed from: n */
    public int f13779n = 4;

    /* renamed from: o */
    public EGLContext f13780o = EGL10.EGL_NO_CONTEXT;

    /* renamed from: a */
    public final EGLSurface m13857a(int[] iArr) {
        int i9 = this.f13772g;
        return i9 != 2 ? i9 != 3 ? this.f13766a.eglCreatePbufferSurface(this.f13767b, this.f13768c, iArr) : this.f13766a.eglCreateWindowSurface(this.f13767b, this.f13768c, this.f13773h, iArr) : this.f13766a.eglCreatePixmapSurface(this.f13767b, this.f13768c, this.f13773h, iArr);
    }

    /* renamed from: a */
    public void m13858a() {
        EGL10 egl10 = this.f13766a;
        EGLDisplay eGLDisplay = this.f13767b;
        EGLSurface eGLSurface = this.f13769d;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f13770e);
        this.f13771f = (GL10) this.f13770e.getGL();
    }

    /* renamed from: b */
    public void m13860b() {
        EGL10 egl10 = this.f13766a;
        EGLDisplay eGLDisplay = this.f13767b;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        this.f13766a.eglDestroySurface(this.f13767b, this.f13769d);
        this.f13766a.eglDestroyContext(this.f13767b, this.f13770e);
        this.f13766a.eglTerminate(this.f13767b);
    }

    /* renamed from: a */
    public boolean m13859a(int i9, int i10) {
        int[] iArr = {12324, this.f13774i, 12323, this.f13775j, 12322, this.f13776k, 12321, this.f13777l, 12325, this.f13778m, 12352, this.f13779n, 12344};
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f13766a = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f13767b = eGLDisplayEglGetDisplay;
        this.f13766a.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr2 = new int[1];
        this.f13766a.eglChooseConfig(this.f13767b, iArr, null, 0, iArr2);
        int i11 = iArr2[0];
        if (i11 == 0) {
            return false;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i11];
        this.f13766a.eglChooseConfig(this.f13767b, iArr, eGLConfigArr, i11, iArr2);
        this.f13768c = eGLConfigArr[0];
        this.f13769d = m13857a(new int[]{12375, i9, 12374, i10, 12344});
        this.f13770e = this.f13766a.eglCreateContext(this.f13767b, this.f13768c, this.f13780o, new int[]{12440, 2, 12344});
        m13858a();
        return true;
    }
}
