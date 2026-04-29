package com.toofifi.mobile.component.play;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.play.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30576d implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    public C30574b f116625a;

    /* renamed from: b */
    public SurfaceTexture f116626b;

    /* renamed from: c */
    public Surface f116627c;

    /* renamed from: d */
    public EGLDisplay f116628d = EGL14.EGL_NO_DISPLAY;

    /* renamed from: e */
    public EGLContext f116629e;

    /* renamed from: f */
    public EGLContext f116630f;

    /* renamed from: g */
    public EGLSurface f116631g;

    /* renamed from: h */
    public EGLSurface f116632h;

    /* renamed from: i */
    public int f116633i;

    /* renamed from: j */
    public int f116634j;

    /* renamed from: k */
    public ByteBuffer f116635k;

    /* renamed from: l */
    public a f116636l;

    /* renamed from: m */
    public int f116637m;

    /* renamed from: n */
    public boolean f116638n;

    /* renamed from: o */
    public Lock f116639o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.d$a */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.e("tff_opengl", "RenderEncodeSurfaceThread() enter,tag_opgl_v1_thread_run=" + C40428h.f147571R);
            C40428h.f147571R = 1;
            long j11 = 0;
            boolean z11 = true;
            while (1 == C30576d.this.f116637m) {
                try {
                    boolean zM124081h = C30576d.this.m124081h();
                    if (zM124081h || true != z11) {
                        try {
                            C30576d.this.m124078e(1);
                            if (zM124081h && C30576d.this.f116626b != null) {
                                C30576d.this.f116626b.updateTexImage();
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() - j11;
                            if (50 > jCurrentTimeMillis) {
                                SystemClock.sleep(50 - jCurrentTimeMillis);
                            }
                            if (C30576d.this.m124081h() && C30576d.this.f116626b != null) {
                                C30576d.this.f116626b.updateTexImage();
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C30576d.this.m124077d();
                            C30576d.this.m124083j();
                            j11 = jCurrentTimeMillis2;
                            z11 = false;
                        } catch (Exception e11) {
                            e = e11;
                            z11 = false;
                            e.printStackTrace();
                        }
                    } else {
                        SystemClock.sleep(5L);
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            }
            C40428h.f147571R = 0;
            Log.e("tff_opengl", "RenderEncodeSurfaceThread() exit,tag_opgl_v1_thread_run=" + C40428h.f147571R);
        }
    }

    /* renamed from: k */
    public void m124084k() {
        this.f116637m = 0;
        Log.e("tff_opengl", "release() enter,begin loop wait tag_opgl_v1_thread_run == 0,tag_opgl_v1_thread_run=" + C40428h.f147571R);
        int i11 = 100;
        while (i11 > 0) {
            i11--;
            if (C40428h.f147571R == 0) {
                break;
            } else {
                SystemClock.sleep(30L);
            }
        }
        Log.e("tff_opengl", "release() ,end loop wait tag_opgl_v2_thread_run == 0,tag_opgl_v1_thread_run=" + C40428h.f147571R + ",count=" + i11);
        EGLDisplay eGLDisplay = this.f116628d;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglDestroySurface(eGLDisplay, this.f116631g);
            EGL14.eglDestroyContext(this.f116628d, this.f116629e);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f116628d);
        }
        this.f116628d = EGL14.EGL_NO_DISPLAY;
        this.f116629e = EGL14.EGL_NO_CONTEXT;
        this.f116631g = EGL14.EGL_NO_SURFACE;
    }

    /* renamed from: c */
    public Surface m124076c() {
        return this.f116627c;
    }

    /* renamed from: d */
    public void m124077d() {
        C30574b c30574b = this.f116625a;
        if (c30574b != null) {
            c30574b.m124043b();
        }
    }

    /* renamed from: e */
    public void m124078e(int i11) {
        if (i11 == 0) {
            EGLDisplay eGLDisplay = this.f116628d;
            EGLSurface eGLSurface = this.f116631g;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f116629e)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
            return;
        }
        EGLDisplay eGLDisplay2 = this.f116628d;
        EGLSurface eGLSurface2 = this.f116632h;
        if (!EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, this.f116630f)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: f */
    public final void m124079f(Surface surface) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f116628d = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        boolean zEglInitialize = EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig eGLConfig = null;
        if (!zEglInitialize) {
            this.f116628d = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f116628d, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
        }
        EGLConfig[] eGLConfigArr2 = new EGLConfig[1];
        if (EGL14.eglChooseConfig(this.f116628d, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, 0, eGLConfigArr2, 0, 1, new int[1], 0)) {
            eGLConfig = eGLConfigArr2[0];
        } else {
            Log.w("EncodeDecodeSurface", "unable to find RGB8888 / 2 EGLConfig");
        }
        int[] iArr2 = {12440, 2, 12344};
        this.f116629e = EGL14.eglCreateContext(this.f116628d, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, iArr2, 0);
        m124080g("eglCreateContext");
        EGLContext eGLContext = this.f116629e;
        if (eGLContext == null) {
            throw new RuntimeException("null context");
        }
        this.f116630f = EGL14.eglCreateContext(this.f116628d, eGLConfig, eGLContext, iArr2, 0);
        m124080g("eglCreateContext");
        if (this.f116630f == null) {
            throw new RuntimeException("null context2");
        }
        this.f116631g = EGL14.eglCreatePbufferSurface(this.f116628d, eGLConfigArr[0], new int[]{12375, this.f116633i, 12374, this.f116634j, 12344}, 0);
        m124080g("eglCreatePbufferSurface");
        if (this.f116631g == null) {
            throw new RuntimeException("surface was null");
        }
        this.f116632h = EGL14.eglCreateWindowSurface(this.f116628d, eGLConfig, surface, new int[]{12344}, 0);
        m124080g("eglCreateWindowSurface");
        if (this.f116632h == null) {
            throw new RuntimeException("surface was null");
        }
    }

    /* renamed from: h */
    public boolean m124081h() {
        this.f116639o.lock();
        boolean z11 = this.f116638n;
        if (z11) {
            this.f116638n = false;
        }
        this.f116639o.unlock();
        return z11;
    }

    /* renamed from: i */
    public void m124082i() {
        EGLDisplay eGLDisplay = this.f116628d;
        EGLSurface eGLSurface = this.f116631g;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f116629e)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: j */
    public boolean m124083j() {
        EGLDisplay eGLDisplay = this.f116628d;
        if (eGLDisplay == null || this.f116630f == null) {
            return false;
        }
        boolean zEglSwapBuffers = EGL14.eglSwapBuffers(eGLDisplay, this.f116632h);
        m124080g("eglSwapBuffers");
        return zEglSwapBuffers;
    }

    /* renamed from: l */
    public final void m124085l() {
        C30574b c30574b = new C30574b();
        this.f116625a = c30574b;
        c30574b.m124044c();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f116625a.m124042a());
        this.f116626b = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.f116633i, this.f116634j);
        this.f116626b.setOnFrameAvailableListener(this);
        this.f116627c = new Surface(this.f116626b);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f116633i * this.f116634j * 4);
        this.f116635k = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f116639o.lock();
        this.f116638n = true;
        this.f116639o.unlock();
    }

    public C30576d(int i11, int i12, Surface surface) {
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        this.f116629e = eGLContext;
        this.f116630f = eGLContext;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.f116631g = eGLSurface;
        this.f116632h = eGLSurface;
        this.f116637m = 1;
        this.f116638n = false;
        this.f116639o = new ReentrantLock();
        if (i11 > 0 && i12 > 0) {
            this.f116633i = i11;
            this.f116634j = i12;
            m124079f(surface);
            m124082i();
            m124085l();
            a aVar = new a();
            this.f116636l = aVar;
            aVar.start();
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: g */
    public final void m124080g(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }
}
