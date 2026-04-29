package p1079xa;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41358o extends AbstractC41344a {

    /* renamed from: k */
    public float f150331k;

    /* renamed from: l */
    public float f150332l;

    /* renamed from: m */
    public float f150333m;

    /* renamed from: n */
    public float f150334n;

    /* renamed from: o */
    public float f150335o;

    /* renamed from: p */
    public float f150336p;

    /* renamed from: q */
    public boolean f150337q;

    public C41358o(float x11, float y11, float z11) {
        this.f150331k = x11;
        this.f150332l = y11;
        this.f150333m = z11;
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: a */
    public void mo24915a(float interpolatedTime, C41349f target) {
        float f11 = this.f150334n;
        target.f150283b = f11 + ((this.f150331k - f11) * interpolatedTime);
        float f12 = this.f150335o;
        target.f150284c = f12 + ((this.f150332l - f12) * interpolatedTime);
        float f13 = this.f150336p;
        target.f150285d = f13 + ((this.f150333m - f13) * interpolatedTime);
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: n */
    public void mo167364n(C41349f target) {
        super.mo167364n(target);
        if (!this.f150337q) {
            C41355l c41355l = target.f150282a;
            this.f150334n = c41355l.f150314a;
            this.f150335o = c41355l.f150315b;
            this.f150336p = c41355l.f150316c;
        }
    }

    public C41358o(float _x, float _y, float _z, float x11, float y11, float z11) {
        this.f150331k = x11;
        this.f150332l = y11;
        this.f150333m = z11;
        this.f150334n = _x;
        this.f150335o = _y;
        this.f150336p = _z;
        this.f150337q = true;
    }
}
