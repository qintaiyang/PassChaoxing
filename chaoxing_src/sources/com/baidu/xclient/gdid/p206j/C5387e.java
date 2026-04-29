package com.baidu.xclient.gdid.p206j;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.baidu.xclient.gdid.j.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5387e {

    /* renamed from: a */
    public EGL10 f15493a;

    /* renamed from: b */
    public EGLDisplay f15494b;

    /* renamed from: c */
    public EGLConfig f15495c;

    /* renamed from: d */
    public EGLSurface f15496d;

    /* renamed from: e */
    public EGLContext f15497e;

    /* renamed from: f */
    public GL10 f15498f;

    /* renamed from: h */
    public Object f15500h;

    /* renamed from: g */
    public int f15499g = 1;

    /* renamed from: i */
    public int f15501i = 8;

    /* renamed from: j */
    public int f15502j = 8;

    /* renamed from: k */
    public int f15503k = 8;

    /* renamed from: l */
    public int f15504l = 8;

    /* renamed from: m */
    public int f15505m = 16;

    /* renamed from: n */
    public int f15506n = 4;

    /* renamed from: o */
    public EGLContext f15507o = EGL10.EGL_NO_CONTEXT;

    /* renamed from: a */
    public final EGLSurface m17138a(int[] iArr) {
        int i11 = this.f15499g;
        return i11 != 2 ? i11 != 3 ? this.f15493a.eglCreatePbufferSurface(this.f15494b, this.f15495c, iArr) : this.f15493a.eglCreateWindowSurface(this.f15494b, this.f15495c, this.f15500h, iArr) : this.f15493a.eglCreatePixmapSurface(this.f15494b, this.f15495c, this.f15500h, iArr);
    }

    /* renamed from: a */
    public void m17139a() {
        EGL10 egl10 = this.f15493a;
        EGLDisplay eGLDisplay = this.f15494b;
        EGLSurface eGLSurface = this.f15496d;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f15497e);
        this.f15498f = (GL10) this.f15497e.getGL();
    }

    /* renamed from: b */
    public void m17141b() {
        EGL10 egl10 = this.f15493a;
        EGLDisplay eGLDisplay = this.f15494b;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        this.f15493a.eglDestroySurface(this.f15494b, this.f15496d);
        this.f15493a.eglDestroyContext(this.f15494b, this.f15497e);
        this.f15493a.eglTerminate(this.f15494b);
    }

    /* renamed from: a */
    public boolean m17140a(int i11, int i12) {
        int[] iArr = {12324, this.f15501i, 12323, this.f15502j, 12322, this.f15503k, 12321, this.f15504l, 12325, this.f15505m, 12352, this.f15506n, 12344};
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f15493a = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f15494b = eGLDisplayEglGetDisplay;
        this.f15493a.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr2 = new int[1];
        this.f15493a.eglChooseConfig(this.f15494b, iArr, null, 0, iArr2);
        int i13 = iArr2[0];
        if (i13 == 0) {
            return false;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i13];
        this.f15493a.eglChooseConfig(this.f15494b, iArr, eGLConfigArr, i13, iArr2);
        this.f15495c = eGLConfigArr[0];
        this.f15496d = m17138a(new int[]{12375, i11, 12374, i12, 12344});
        this.f15497e = this.f15493a.eglCreateContext(this.f15494b, this.f15495c, this.f15507o, new int[]{12440, 2, 12344});
        m17139a();
        return true;
    }
}
