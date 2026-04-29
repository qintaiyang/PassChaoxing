package p1079xa;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41357n extends AbstractC41344a {

    /* renamed from: k */
    public float f150324k;

    /* renamed from: l */
    public float f150325l;

    /* renamed from: m */
    public float f150326m;

    /* renamed from: n */
    public float f150327n;

    /* renamed from: o */
    public float f150328o;

    /* renamed from: p */
    public float f150329p;

    /* renamed from: q */
    public boolean f150330q;

    public C41357n(float sx2, float sy2, float sz2) {
        this.f150324k = sx2;
        this.f150325l = sy2;
        this.f150326m = sz2;
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: a */
    public void mo24915a(float interpolatedTime, C41349f target) {
        float f11 = this.f150327n;
        target.f150289h = f11 + ((this.f150324k - f11) * interpolatedTime);
        float f12 = this.f150328o;
        target.f150290i = f12 + ((this.f150325l - f12) * interpolatedTime);
        float f13 = this.f150329p;
        target.f150291j = f13 + ((this.f150326m - f13) * interpolatedTime);
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: n */
    public void mo167364n(C41349f target) {
        super.mo167364n(target);
        if (!this.f150330q) {
            this.f150327n = target.f150289h;
            this.f150328o = target.f150290i;
            this.f150329p = target.f150291j;
        }
    }

    public C41357n(float _sx, float _sy, float _sz, float sx2, float sy2, float sz2) {
        this.f150327n = _sx;
        this.f150328o = _sy;
        this.f150329p = _sz;
        this.f150324k = sx2;
        this.f150325l = sy2;
        this.f150326m = sz2;
        this.f150330q = true;
    }

    public C41357n(float scale) {
        this(scale, scale, scale);
    }

    public C41357n(float _scale, float scale) {
        this(_scale, _scale, _scale, scale, scale, scale);
    }
}
