package com.google.zxing;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26955d extends AbstractC26978e {

    /* renamed from: c */
    public final AbstractC26978e f101513c;

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: a */
    public AbstractC26978e mo108412a(int i11, int i12, int i13, int i14) {
        return new C26955d(this.f101513c.mo108412a(i11, i12, i13, i14));
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: c */
    public byte[] mo108413c() {
        byte[] bArrMo108413c = this.f101513c.mo108413c();
        int iM108595e = m108595e() * m108594b();
        byte[] bArr = new byte[iM108595e];
        for (int i11 = 0; i11 < iM108595e; i11++) {
            bArr[i11] = (byte) (255 - (bArrMo108413c[i11] & 255));
        }
        return bArr;
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: d */
    public byte[] mo108414d(int i11, byte[] bArr) {
        byte[] bArrMo108414d = this.f101513c.mo108414d(i11, bArr);
        int iM108595e = m108595e();
        for (int i12 = 0; i12 < iM108595e; i12++) {
            bArrMo108414d[i12] = (byte) (255 - (bArrMo108414d[i12] & 255));
        }
        return bArrMo108414d;
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: f */
    public AbstractC26978e mo108415f() {
        return this.f101513c;
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: g */
    public boolean mo108416g() {
        return this.f101513c.mo108416g();
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: h */
    public boolean mo108417h() {
        return this.f101513c.mo108417h();
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: i */
    public AbstractC26978e mo108418i() {
        return new C26955d(this.f101513c.mo108418i());
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: j */
    public AbstractC26978e mo108419j() {
        return new C26955d(this.f101513c.mo108419j());
    }

    public C26955d(AbstractC26978e abstractC26978e) {
        super(abstractC26978e.m108595e(), abstractC26978e.m108594b());
        this.f101513c = abstractC26978e;
    }
}
