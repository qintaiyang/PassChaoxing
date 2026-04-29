package p1079xa;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41356m extends AbstractC41344a {

    /* renamed from: k */
    public float f150317k;

    /* renamed from: l */
    public float f150318l;

    /* renamed from: m */
    public float f150319m;

    /* renamed from: n */
    public float f150320n;

    /* renamed from: o */
    public float f150321o;

    /* renamed from: p */
    public float f150322p;

    /* renamed from: q */
    public boolean f150323q;

    public C41356m(float rx2, float ry2, float rz2) {
        this.f150317k = rx2;
        this.f150318l = ry2;
        this.f150319m = rz2;
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: a */
    public void mo24915a(float interpolatedTime, C41349f target) {
        float f11 = this.f150320n;
        target.f150286e = f11 + ((this.f150317k - f11) * interpolatedTime);
        float f12 = this.f150321o;
        target.f150287f = f12 + ((this.f150318l - f12) * interpolatedTime);
        float f13 = this.f150322p;
        target.f150288g = f13 + ((this.f150319m - f13) * interpolatedTime);
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: n */
    public void mo167364n(C41349f target) {
        super.mo167364n(target);
        if (!this.f150323q) {
            this.f150320n = target.f150286e;
            this.f150321o = target.f150287f;
            this.f150322p = target.f150288g;
        }
    }

    public C41356m(float _rx, float _ry, float _rz, float rx2, float ry2, float rz2) {
        this.f150320n = _rx;
        this.f150321o = _ry;
        this.f150322p = _rz;
        this.f150317k = rx2;
        this.f150318l = ry2;
        this.f150319m = rz2;
        this.f150323q = true;
    }
}
