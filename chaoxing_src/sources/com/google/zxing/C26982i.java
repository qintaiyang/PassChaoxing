package com.google.zxing;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26982i extends AbstractC26978e {

    /* renamed from: c */
    public final byte[] f101614c;

    /* renamed from: d */
    public final int f101615d;

    /* renamed from: e */
    public final int f101616e;

    /* renamed from: f */
    public final int f101617f;

    /* renamed from: g */
    public final int f101618g;

    public C26982i(int i11, int i12, int[] iArr) {
        super(i11, i12);
        this.f101615d = i11;
        this.f101616e = i12;
        this.f101617f = 0;
        this.f101618g = 0;
        int i13 = i11 * i12;
        this.f101614c = new byte[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = iArr[i14];
            this.f101614c[i14] = (byte) (((((i15 >> 16) & 255) + ((i15 >> 7) & 510)) + (i15 & 255)) / 4);
        }
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: g */
    public boolean mo108416g() {
        return true;
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: a */
    public AbstractC26978e mo108412a(int i11, int i12, int i13, int i14) {
        return new C26982i(this.f101614c, this.f101615d, this.f101616e, this.f101617f + i11, this.f101618g + i12, i13, i14);
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: d */
    public byte[] mo108414d(int i11, byte[] bArr) {
        if (i11 < 0 || i11 >= m108594b()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i11);
        }
        int iM108595e = m108595e();
        if (bArr == null || bArr.length < iM108595e) {
            bArr = new byte[iM108595e];
        }
        System.arraycopy(this.f101614c, ((i11 + this.f101618g) * this.f101615d) + this.f101617f, bArr, 0, iM108595e);
        return bArr;
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: c */
    public byte[] mo108413c() {
        int iM108595e = m108595e();
        int iM108594b = m108594b();
        int i11 = this.f101615d;
        if (iM108595e == i11 && iM108594b == this.f101616e) {
            return this.f101614c;
        }
        int i12 = iM108595e * iM108594b;
        byte[] bArr = new byte[i12];
        int i13 = (this.f101618g * i11) + this.f101617f;
        if (iM108595e == i11) {
            System.arraycopy(this.f101614c, i13, bArr, 0, i12);
            return bArr;
        }
        for (int i14 = 0; i14 < iM108594b; i14++) {
            System.arraycopy(this.f101614c, i13, bArr, i14 * iM108595e, iM108595e);
            i13 += this.f101615d;
        }
        return bArr;
    }

    public C26982i(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16) {
        super(i15, i16);
        if (i15 + i13 <= i11 && i16 + i14 <= i12) {
            this.f101614c = bArr;
            this.f101615d = i11;
            this.f101616e = i12;
            this.f101617f = i13;
            this.f101618g = i14;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }
}
