package p1079xa;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41355l {

    /* renamed from: a */
    public float f150314a;

    /* renamed from: b */
    public float f150315b;

    /* renamed from: c */
    public float f150316c;

    public C41355l() {
    }

    public C41355l(float x11, float y11, float z11) {
        this.f150314a = x11;
        this.f150315b = y11;
        this.f150316c = z11;
    }

    /* renamed from: c */
    public static float m167453c(float x11, float y11, float z11) {
        return (float) Math.sqrt((x11 * x11) + (y11 * y11) + (z11 * z11));
    }

    /* renamed from: a */
    public final boolean m167454a(float x11, float y11) {
        if (this.f150314a != x11 || this.f150315b != y11) {
            return false;
        }
        float f11 = this.f150316c;
        return f11 == f11;
    }

    /* renamed from: b */
    public final float m167455b() {
        return m167453c(this.f150314a, this.f150315b, this.f150316c);
    }

    /* renamed from: d */
    public final void m167456d() {
        this.f150314a = -this.f150314a;
        this.f150315b = -this.f150315b;
        this.f150316c = -this.f150316c;
    }

    /* renamed from: e */
    public final void m167457e(float dx2, float dy2, float dz2) {
        this.f150314a += dx2;
        this.f150315b += dy2;
        this.f150316c += dz2;
    }

    /* renamed from: f */
    public final void m167458f(float x11, float y11, float z11) {
        this.f150314a = x11;
        this.f150315b = y11;
        this.f150316c = z11;
    }

    /* renamed from: g */
    public final void m167459g(C41355l p11) {
        this.f150314a = p11.f150314a;
        this.f150315b = p11.f150315b;
        this.f150316c = p11.f150316c;
    }

    public C41355l(C41355l p11) {
        this.f150314a = p11.f150314a;
        this.f150315b = p11.f150315b;
        this.f150316c = p11.f150316c;
    }
}
