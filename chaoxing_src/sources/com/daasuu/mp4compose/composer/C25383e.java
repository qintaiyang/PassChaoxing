package com.daasuu.mp4compose.composer;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.daasuu.mp4compose.FillMode;
import com.daasuu.mp4compose.FillModeCustomItem;
import com.daasuu.mp4compose.Rotation;
import com.daasuu.mp4compose.filter.C25411i;
import com.p457uc.crashsdk.export.LogType;
import p606gv.C33413a;
import p606gv.C33415c;
import p606gv.C33416d;
import p635hv.InterfaceC33698b;
import p696jv.C35222a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25383e implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: A */
    public static final String f96624A = "DecoderSurface";

    /* renamed from: B */
    public static final boolean f96625B = false;

    /* renamed from: d */
    public Surface f96629d;

    /* renamed from: f */
    public boolean f96631f;

    /* renamed from: g */
    public C25411i f96632g;

    /* renamed from: h */
    public int f96633h;

    /* renamed from: i */
    public C33416d f96634i;

    /* renamed from: j */
    public C33413a f96635j;

    /* renamed from: k */
    public C33415c f96636k;

    /* renamed from: l */
    public C25411i f96637l;

    /* renamed from: m */
    public C33413a f96638m;

    /* renamed from: t */
    public Size f96645t;

    /* renamed from: u */
    public Size f96646u;

    /* renamed from: w */
    public FillModeCustomItem f96648w;

    /* renamed from: z */
    public final InterfaceC33698b f96651z;

    /* renamed from: a */
    public EGLDisplay f96626a = EGL14.EGL_NO_DISPLAY;

    /* renamed from: b */
    public EGLContext f96627b = EGL14.EGL_NO_CONTEXT;

    /* renamed from: c */
    public EGLSurface f96628c = EGL14.EGL_NO_SURFACE;

    /* renamed from: e */
    public Object f96630e = new Object();

    /* renamed from: n */
    public float[] f96639n = new float[16];

    /* renamed from: o */
    public float[] f96640o = new float[16];

    /* renamed from: p */
    public float[] f96641p = new float[16];

    /* renamed from: q */
    public float[] f96642q = new float[16];

    /* renamed from: r */
    public float[] f96643r = new float[16];

    /* renamed from: s */
    public Rotation f96644s = Rotation.NORMAL;

    /* renamed from: v */
    public FillMode f96647v = FillMode.PRESERVE_ASPECT_FIT;

    /* renamed from: x */
    public boolean f96649x = false;

    /* renamed from: y */
    public boolean f96650y = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.composer.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f96652a;

        static {
            int[] iArr = new int[FillMode.values().length];
            f96652a = iArr;
            try {
                iArr[FillMode.PRESERVE_ASPECT_FIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f96652a[FillMode.PRESERVE_ASPECT_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f96652a[FillMode.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public void m103736a() {
        synchronized (this.f96630e) {
            while (!this.f96631f) {
                try {
                    this.f96630e.wait(10000L);
                    if (!this.f96631f) {
                        throw new RuntimeException("Surface frame wait timed out");
                    }
                } catch (InterruptedException e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f96631f = false;
        }
        this.f96634i.m135367f();
        this.f96634i.m135364c(this.f96643r);
    }

    /* renamed from: b */
    public void m103737b() {
        int width = this.f96645t.getWidth();
        int height = this.f96645t.getHeight();
        this.f96638m.m135357f(width, height);
        this.f96637l.mo103909i(width, height);
        this.f96635j.m135357f(width, height);
        this.f96636k.mo103909i(width, height);
        Matrix.frustumM(this.f96640o, 0, -1.0f, 1.0f, -1.0f, 1.0f, 5.0f, 7.0f);
        Matrix.setIdentityM(this.f96641p, 0);
        C25411i c25411i = this.f96632g;
        if (c25411i != null) {
            c25411i.mo103909i(width, height);
        }
    }

    /* renamed from: c */
    public void m103738c() {
        FillModeCustomItem fillModeCustomItem;
        this.f96638m.m135352a();
        GLES20.glViewport(0, 0, this.f96638m.m135355d(), this.f96638m.m135353b());
        if (this.f96632g != null) {
            this.f96635j.m135352a();
            GLES20.glViewport(0, 0, this.f96635j.m135355d(), this.f96635j.m135353b());
            GLES20.glClearColor(this.f96632g.m103943b()[0], this.f96632g.m103943b()[1], this.f96632g.m103943b()[2], this.f96632g.m103943b()[3]);
        }
        GLES20.glClear(16384);
        Matrix.multiplyMM(this.f96639n, 0, this.f96642q, 0, this.f96641p, 0);
        float[] fArr = this.f96639n;
        Matrix.multiplyMM(fArr, 0, this.f96640o, 0, fArr, 0);
        float f11 = this.f96650y ? -1.0f : 1.0f;
        float f12 = this.f96649x ? -1.0f : 1.0f;
        int i11 = a.f96652a[this.f96647v.ordinal()];
        if (i11 == 1) {
            float[] scaleAspectFit = FillMode.getScaleAspectFit(this.f96644s.getRotation(), this.f96646u.getWidth(), this.f96646u.getHeight(), this.f96645t.getWidth(), this.f96645t.getHeight());
            Matrix.scaleM(this.f96639n, 0, scaleAspectFit[0] * f11, scaleAspectFit[1] * f12, 1.0f);
            if (this.f96644s != Rotation.NORMAL) {
                Matrix.rotateM(this.f96639n, 0, -r2.getRotation(), 0.0f, 0.0f, 1.0f);
            }
        } else if (i11 == 2) {
            float[] scaleAspectCrop = FillMode.getScaleAspectCrop(this.f96644s.getRotation(), this.f96646u.getWidth(), this.f96646u.getHeight(), this.f96645t.getWidth(), this.f96645t.getHeight());
            Matrix.scaleM(this.f96639n, 0, scaleAspectCrop[0] * f11, scaleAspectCrop[1] * f12, 1.0f);
            if (this.f96644s != Rotation.NORMAL) {
                Matrix.rotateM(this.f96639n, 0, -r2.getRotation(), 0.0f, 0.0f, 1.0f);
            }
        } else if (i11 == 3 && (fillModeCustomItem = this.f96648w) != null) {
            Matrix.translateM(this.f96639n, 0, fillModeCustomItem.getTranslateX(), -this.f96648w.getTranslateY(), 0.0f);
            float[] scaleAspectCrop2 = FillMode.getScaleAspectCrop(this.f96644s.getRotation(), this.f96646u.getWidth(), this.f96646u.getHeight(), this.f96645t.getWidth(), this.f96645t.getHeight());
            if (this.f96648w.getRotate() == 0.0f || this.f96648w.getRotate() == 180.0f) {
                Matrix.scaleM(this.f96639n, 0, this.f96648w.getScale() * scaleAspectCrop2[0] * f11, this.f96648w.getScale() * scaleAspectCrop2[1] * f12, 1.0f);
            } else {
                Matrix.scaleM(this.f96639n, 0, this.f96648w.getScale() * scaleAspectCrop2[0] * (1.0f / this.f96648w.getVideoWidth()) * this.f96648w.getVideoHeight() * f11, this.f96648w.getScale() * scaleAspectCrop2[1] * (this.f96648w.getVideoWidth() / this.f96648w.getVideoHeight()) * f12, 1.0f);
            }
            Matrix.rotateM(this.f96639n, 0, -(this.f96644s.getRotation() + this.f96648w.getRotate()), 0.0f, 0.0f, 1.0f);
        }
        this.f96636k.m135361m(this.f96633h, this.f96639n, this.f96643r, 1.0f);
        if (this.f96632g != null) {
            this.f96638m.m135352a();
            GLES20.glClear(16384);
            this.f96632g.mo103942a(this.f96635j.m135354c(), this.f96638m);
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, this.f96638m.m135355d(), this.f96638m.m135353b());
        GLES20.glClear(LogType.UNEXP_RESTART);
        this.f96637l.mo103942a(this.f96638m.m135354c(), null);
    }

    /* renamed from: d */
    public Surface m103739d() {
        return this.f96629d;
    }

    /* renamed from: e */
    public void m103740e() {
        EGLDisplay eGLDisplay = this.f96626a;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglDestroySurface(eGLDisplay, this.f96628c);
            EGL14.eglDestroyContext(this.f96626a, this.f96627b);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f96626a);
        }
        this.f96629d.release();
        this.f96634i.m135365d();
        this.f96626a = EGL14.EGL_NO_DISPLAY;
        this.f96627b = EGL14.EGL_NO_CONTEXT;
        this.f96628c = EGL14.EGL_NO_SURFACE;
        this.f96632g.mo103946f();
        this.f96632g = null;
        this.f96629d = null;
        this.f96634i = null;
    }

    /* renamed from: f */
    public void m103741f(FillMode fillMode) {
        this.f96647v = fillMode;
    }

    /* renamed from: g */
    public void m103742g(FillModeCustomItem fillModeCustomItem) {
        this.f96648w = fillModeCustomItem;
    }

    /* renamed from: h */
    public void m103743h(boolean z11) {
        this.f96650y = z11;
    }

    /* renamed from: i */
    public void m103744i(boolean z11) {
        this.f96649x = z11;
    }

    /* renamed from: j */
    public void m103745j(Size size) {
        this.f96646u = size;
    }

    /* renamed from: k */
    public void m103746k(Size size) {
        this.f96645t = size;
    }

    /* renamed from: l */
    public void m103747l(Rotation rotation) {
        this.f96644s = rotation;
    }

    /* renamed from: m */
    public final void m103748m() {
        this.f96632g.mo103949j();
        this.f96638m = new C33413a();
        C25411i c25411i = new C25411i();
        this.f96637l = c25411i;
        c25411i.mo103949j();
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i11 = iArr[0];
        this.f96633h = i11;
        C33416d c33416d = new C33416d(i11);
        this.f96634i = c33416d;
        c33416d.m135366e(this);
        this.f96629d = new Surface(this.f96634i.m135362a());
        GLES20.glBindTexture(this.f96634i.m135363b(), this.f96633h);
        C35222a.m140155f(this.f96634i.m135363b(), 9729, 9728);
        GLES20.glBindTexture(3553, 0);
        C33415c c33415c = new C33415c(this.f96634i.m135363b());
        this.f96636k = c33415c;
        c33415c.mo103949j();
        this.f96635j = new C33413a();
        Matrix.setLookAtM(this.f96642q, 0, 0.0f, 0.0f, 5.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        GLES20.glGetIntegerv(3379, iArr, 0);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.f96630e) {
            try {
                if (this.f96631f) {
                    throw new RuntimeException("frameAvailable already set, frame could be dropped");
                }
                this.f96631f = true;
                this.f96630e.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C25383e(@NonNull C25411i c25411i, @NonNull InterfaceC33698b interfaceC33698b) {
        this.f96632g = c25411i;
        this.f96651z = interfaceC33698b;
        m103748m();
    }
}
