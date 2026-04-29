package b00;

import androidx.annotation.NonNull;
import b00.C2835b;
import com.p434rd.animation.type.AbstractC29915a;
import com.p434rd.animation.type.AnimationType;
import com.p434rd.animation.type.C29923i;
import com.p434rd.animation.type.DropAnimation;
import com.p434rd.draw.data.Orientation;
import g00.C33204a;
import k00.C35237a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2834a {

    /* renamed from: a */
    public C2835b f2799a;

    /* renamed from: b */
    public C2835b.a f2800b;

    /* renamed from: c */
    public AbstractC29915a f2801c;

    /* renamed from: d */
    public C33204a f2802d;

    /* renamed from: e */
    public float f2803e;

    /* renamed from: f */
    public boolean f2804f;

    /* renamed from: b */
    public void m3063b() {
        this.f2804f = false;
        this.f2803e = 0.0f;
        m3062a();
    }

    /* renamed from: g */
    public void m3068g(float f11) {
        this.f2804f = true;
        this.f2803e = f11;
        m3062a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b00.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2805a;

        static {
            int[] iArr = new int[AnimationType.values().length];
            f2805a = iArr;
            try {
                iArr[AnimationType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2805a[AnimationType.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2805a[AnimationType.SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2805a[AnimationType.WORM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2805a[AnimationType.FILL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2805a[AnimationType.SLIDE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2805a[AnimationType.THIN_WORM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2805a[AnimationType.DROP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2805a[AnimationType.SWAP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2805a[AnimationType.SCALE_DOWN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: a */
    public final void m3062a() {
        switch (a.f2805a[this.f2802d.m134871b().ordinal()]) {
            case 1:
                this.f2800b.mo3084a(null);
                break;
            case 2:
                m3064c();
                break;
            case 3:
                m3069h();
                break;
            case 4:
                m3074m();
                break;
            case 5:
                m3067f();
                break;
            case 6:
                m3071j();
                break;
            case 7:
                m3073l();
                break;
            case 8:
                m3065d();
                break;
            case 9:
                m3072k();
                break;
            case 10:
                m3070i();
                break;
        }
    }

    /* renamed from: c */
    public final void m3064c() {
        int iM134886p = this.f2802d.m134886p();
        int iM134890t = this.f2802d.m134890t();
        AbstractC29915a abstractC29915aMo121084j = this.f2799a.m3075a().m121056l(iM134890t, iM134886p).mo121084j(this.f2802d.m134869a());
        if (this.f2804f) {
            abstractC29915aMo121084j.mo121085m(this.f2803e);
        } else {
            abstractC29915aMo121084j.m121049e();
        }
        this.f2801c = abstractC29915aMo121084j;
    }

    /* renamed from: d */
    public final void m3065d() {
        int iM134887q = this.f2802d.m134843A() ? this.f2802d.m134887q() : this.f2802d.m134876f();
        int iM134888r = this.f2802d.m134843A() ? this.f2802d.m134888r() : this.f2802d.m134887q();
        int iM140234a = C35237a.m140234a(this.f2802d, iM134887q);
        int iM140234a2 = C35237a.m140234a(this.f2802d, iM134888r);
        int iM134882l = this.f2802d.m134882l();
        int iM134880j = this.f2802d.m134880j();
        if (this.f2802d.m134877g() != Orientation.HORIZONTAL) {
            iM134882l = iM134880j;
        }
        int iM134883m = this.f2802d.m134883m();
        DropAnimation dropAnimationM121047m = this.f2799a.m3076b().mo121039b(this.f2802d.m134869a()).m121047m(iM140234a, iM140234a2, (iM134883m * 3) + iM134882l, iM134883m + iM134882l, iM134883m);
        if (this.f2804f) {
            dropAnimationM121047m.mo121085m(this.f2803e);
        } else {
            dropAnimationM121047m.m121049e();
        }
        this.f2801c = dropAnimationM121047m;
    }

    /* renamed from: e */
    public void m3066e() {
        AbstractC29915a abstractC29915a = this.f2801c;
        if (abstractC29915a != null) {
            abstractC29915a.m121048c();
        }
    }

    /* renamed from: f */
    public final void m3067f() {
        int iM134886p = this.f2802d.m134886p();
        int iM134890t = this.f2802d.m134890t();
        int iM134883m = this.f2802d.m134883m();
        int iM134889s = this.f2802d.m134889s();
        AbstractC29915a abstractC29915aMo121084j = this.f2799a.m3077c().m121062q(iM134890t, iM134886p, iM134883m, iM134889s).mo121084j(this.f2802d.m134869a());
        if (this.f2804f) {
            abstractC29915aMo121084j.mo121085m(this.f2803e);
        } else {
            abstractC29915aMo121084j.m121049e();
        }
        this.f2801c = abstractC29915aMo121084j;
    }

    /* renamed from: h */
    public final void m3069h() {
        int iM134886p = this.f2802d.m134886p();
        int iM134890t = this.f2802d.m134890t();
        int iM134883m = this.f2802d.m134883m();
        float fM134885o = this.f2802d.m134885o();
        AbstractC29915a abstractC29915aMo121084j = this.f2799a.m3078d().m121067p(iM134890t, iM134886p, iM134883m, fM134885o).mo121084j(this.f2802d.m134869a());
        if (this.f2804f) {
            abstractC29915aMo121084j.mo121085m(this.f2803e);
        } else {
            abstractC29915aMo121084j.m121049e();
        }
        this.f2801c = abstractC29915aMo121084j;
    }

    /* renamed from: i */
    public final void m3070i() {
        int iM134886p = this.f2802d.m134886p();
        int iM134890t = this.f2802d.m134890t();
        int iM134883m = this.f2802d.m134883m();
        float fM134885o = this.f2802d.m134885o();
        AbstractC29915a abstractC29915aMo121084j = this.f2799a.m3079e().m121067p(iM134890t, iM134886p, iM134883m, fM134885o).mo121084j(this.f2802d.m134869a());
        if (this.f2804f) {
            abstractC29915aMo121084j.mo121085m(this.f2803e);
        } else {
            abstractC29915aMo121084j.m121049e();
        }
        this.f2801c = abstractC29915aMo121084j;
    }

    /* renamed from: j */
    public final void m3071j() {
        int iM134887q = this.f2802d.m134843A() ? this.f2802d.m134887q() : this.f2802d.m134876f();
        int iM134888r = this.f2802d.m134843A() ? this.f2802d.m134888r() : this.f2802d.m134887q();
        AbstractC29915a abstractC29915aMo121084j = this.f2799a.m3080f().m121074l(C35237a.m140234a(this.f2802d, iM134887q), C35237a.m140234a(this.f2802d, iM134888r)).mo121084j(this.f2802d.m134869a());
        if (this.f2804f) {
            abstractC29915aMo121084j.mo121085m(this.f2803e);
        } else {
            abstractC29915aMo121084j.m121049e();
        }
        this.f2801c = abstractC29915aMo121084j;
    }

    /* renamed from: k */
    public final void m3072k() {
        int iM134887q = this.f2802d.m134843A() ? this.f2802d.m134887q() : this.f2802d.m134876f();
        int iM134888r = this.f2802d.m134843A() ? this.f2802d.m134888r() : this.f2802d.m134887q();
        AbstractC29915a abstractC29915aMo121084j = this.f2799a.m3081g().m121081l(C35237a.m140234a(this.f2802d, iM134887q), C35237a.m140234a(this.f2802d, iM134888r)).mo121084j(this.f2802d.m134869a());
        if (this.f2804f) {
            abstractC29915aMo121084j.mo121085m(this.f2803e);
        } else {
            abstractC29915aMo121084j.m121049e();
        }
        this.f2801c = abstractC29915aMo121084j;
    }

    /* renamed from: l */
    public final void m3073l() {
        int iM134887q = this.f2802d.m134843A() ? this.f2802d.m134887q() : this.f2802d.m134876f();
        int iM134888r = this.f2802d.m134843A() ? this.f2802d.m134888r() : this.f2802d.m134887q();
        int iM140234a = C35237a.m140234a(this.f2802d, iM134887q);
        int iM140234a2 = C35237a.m140234a(this.f2802d, iM134888r);
        boolean z11 = iM134888r > iM134887q;
        C29923i c29923iMo121084j = this.f2799a.m3082h().mo121086n(iM140234a, iM140234a2, this.f2802d.m134883m(), z11).mo121084j(this.f2802d.m134869a());
        if (this.f2804f) {
            c29923iMo121084j.mo121085m(this.f2803e);
        } else {
            c29923iMo121084j.m121049e();
        }
        this.f2801c = c29923iMo121084j;
    }

    /* renamed from: m */
    public final void m3074m() {
        int iM134887q = this.f2802d.m134843A() ? this.f2802d.m134887q() : this.f2802d.m134876f();
        int iM134888r = this.f2802d.m134843A() ? this.f2802d.m134888r() : this.f2802d.m134887q();
        int iM140234a = C35237a.m140234a(this.f2802d, iM134887q);
        int iM140234a2 = C35237a.m140234a(this.f2802d, iM134888r);
        boolean z11 = iM134888r > iM134887q;
        C29923i c29923iMo121084j = this.f2799a.m3083i().mo121086n(iM140234a, iM140234a2, this.f2802d.m134883m(), z11).mo121084j(this.f2802d.m134869a());
        if (this.f2804f) {
            c29923iMo121084j.mo121085m(this.f2803e);
        } else {
            c29923iMo121084j.m121049e();
        }
        this.f2801c = c29923iMo121084j;
    }

    public C2834a(@NonNull C33204a c33204a, @NonNull C2835b.a aVar) {
        this.f2799a = new C2835b(aVar);
        this.f2800b = aVar;
        this.f2802d = c33204a;
    }
}
