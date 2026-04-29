package com.umeng.analytics.pro;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.dt */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30831dt extends AbstractC30832du {

    /* renamed from: a */
    private byte[] f118297a;

    /* renamed from: b */
    private int f118298b;

    /* renamed from: c */
    private int f118299c;

    public C30831dt() {
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: a */
    public boolean mo125604a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: b */
    public void mo125605b() throws C30833dv {
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: c */
    public void mo125607c() {
    }

    /* renamed from: e */
    public void m125612e() {
        this.f118297a = null;
    }

    public C30831dt(byte[] bArr) {
        m125610a(bArr);
    }

    /* renamed from: a */
    public void m125610a(byte[] bArr) {
        m125611c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: b */
    public void mo125606b(byte[] bArr, int i11, int i12) throws C30833dv {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    /* renamed from: c */
    public void m125611c(byte[] bArr, int i11, int i12) {
        this.f118297a = bArr;
        this.f118298b = i11;
        this.f118299c = i11 + i12;
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: f */
    public byte[] mo125613f() {
        return this.f118297a;
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: g */
    public int mo125614g() {
        return this.f118298b;
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: h */
    public int mo125615h() {
        return this.f118299c - this.f118298b;
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: a */
    public int mo125603a(byte[] bArr, int i11, int i12) throws C30833dv {
        int iMo125615h = mo125615h();
        if (i12 > iMo125615h) {
            i12 = iMo125615h;
        }
        if (i12 > 0) {
            System.arraycopy(this.f118297a, this.f118298b, bArr, i11, i12);
            mo125609a(i12);
        }
        return i12;
    }

    public C30831dt(byte[] bArr, int i11, int i12) {
        m125611c(bArr, i11, i12);
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: a */
    public void mo125609a(int i11) {
        this.f118298b += i11;
    }
}
