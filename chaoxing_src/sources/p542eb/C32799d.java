package p542eb;

import android.graphics.RectF;
import com.chaoxing.facedetection.p211rw.FaceDetectAction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eb.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32799d {

    /* renamed from: a */
    public boolean f126426a;

    /* renamed from: c */
    public FaceDetectAction[] f126428c;

    /* renamed from: d */
    public int f126429d;

    /* renamed from: e */
    public int f126430e;

    /* renamed from: j */
    public RectF f126435j;

    /* renamed from: b */
    public int f126427b = 3;

    /* renamed from: f */
    public int f126431f = 20;

    /* renamed from: g */
    public int f126432g = 20;

    /* renamed from: h */
    public int f126433h = 20;

    /* renamed from: i */
    public int f126434i = 20;

    /* renamed from: t */
    public C32799d m133364t(int i11) {
        if (i11 < 1) {
            i11 = 1;
        } else if (i11 > 3) {
            i11 = 3;
        }
        this.f126427b = i11;
        if (i11 == 1) {
            this.f126428c = new FaceDetectAction[]{FaceDetectAction.Eye};
            return this;
        }
        this.f126428c = new FaceDetectAction[]{FaceDetectAction.Mouth, FaceDetectAction.ShakeHead, FaceDetectAction.Nod, FaceDetectAction.Eye};
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eb.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f126436a;

        static {
            int[] iArr = new int[FaceDetectAction.values().length];
            f126436a = iArr;
            try {
                iArr[FaceDetectAction.Eye.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f126436a[FaceDetectAction.Mouth.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f126436a[FaceDetectAction.Nod.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f126436a[FaceDetectAction.ShakeHead.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public int m133345a() {
        return this.f126431f;
    }

    /* renamed from: b */
    public int m133346b() {
        return this.f126430e;
    }

    /* renamed from: c */
    public RectF m133347c() {
        return this.f126435j;
    }

    /* renamed from: d */
    public int m133348d() {
        return this.f126432g;
    }

    /* renamed from: e */
    public int m133349e() {
        return this.f126433h;
    }

    /* renamed from: f */
    public int m133350f() {
        return this.f126434i;
    }

    /* renamed from: g */
    public int m133351g(FaceDetectAction faceDetectAction) {
        if (faceDetectAction == null) {
            return 20;
        }
        int i11 = a.f126436a[faceDetectAction.ordinal()];
        if (i11 == 1) {
            return this.f126431f;
        }
        if (i11 == 2) {
            return this.f126432g;
        }
        if (i11 == 3) {
            return this.f126433h;
        }
        if (i11 != 4) {
            return 20;
        }
        return this.f126434i;
    }

    /* renamed from: h */
    public int m133352h() {
        return this.f126429d;
    }

    /* renamed from: i */
    public FaceDetectAction[] m133353i() {
        return this.f126428c;
    }

    /* renamed from: j */
    public int m133354j() {
        return this.f126427b;
    }

    /* renamed from: k */
    public boolean m133355k() {
        return this.f126426a;
    }

    /* renamed from: l */
    public C32799d m133356l(boolean z11) {
        this.f126426a = z11;
        return this;
    }

    /* renamed from: m */
    public C32799d m133357m(int i11) {
        this.f126431f = i11;
        return this;
    }

    /* renamed from: n */
    public C32799d m133358n(int i11) {
        this.f126430e = i11;
        return this;
    }

    /* renamed from: o */
    public void m133359o(RectF rectF) {
        this.f126435j = rectF;
    }

    /* renamed from: p */
    public C32799d m133360p(int i11) {
        this.f126432g = i11;
        return this;
    }

    /* renamed from: q */
    public C32799d m133361q(int i11) {
        this.f126433h = i11;
        return this;
    }

    /* renamed from: r */
    public C32799d m133362r(int i11) {
        this.f126434i = i11;
        return this;
    }

    /* renamed from: s */
    public C32799d m133363s(int i11) {
        this.f126429d = i11;
        return this;
    }
}
