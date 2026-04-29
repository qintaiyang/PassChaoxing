package com.google.zxing;

import io.agora.rtc2.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26981h extends AbstractC26978e {

    /* renamed from: h */
    public static final int f101608h = 2;

    /* renamed from: c */
    public final byte[] f101609c;

    /* renamed from: d */
    public final int f101610d;

    /* renamed from: e */
    public final int f101611e;

    /* renamed from: f */
    public final int f101612f;

    /* renamed from: g */
    public final int f101613g;

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: g */
    public boolean mo108416g() {
        return true;
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: a */
    public AbstractC26978e mo108412a(int i11, int i12, int i13, int i14) {
        return new C26981h(this.f101609c, this.f101610d, this.f101611e, this.f101612f + i11, this.f101613g + i12, i13, i14, false);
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
        System.arraycopy(this.f101609c, ((i11 + this.f101613g) * this.f101610d) + this.f101612f, bArr, 0, iM108595e);
        return bArr;
    }

    /* renamed from: n */
    public final void m108606n(int i11, int i12) {
        byte[] bArr = this.f101609c;
        int i13 = (this.f101613g * this.f101610d) + this.f101612f;
        int i14 = 0;
        while (i14 < i12) {
            int i15 = (i11 / 2) + i13;
            int i16 = (i13 + i11) - 1;
            int i17 = i13;
            while (i17 < i15) {
                byte b11 = bArr[i17];
                bArr[i17] = bArr[i16];
                bArr[i16] = b11;
                i17++;
                i16--;
            }
            i14++;
            i13 += this.f101610d;
        }
    }

    public C26981h(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11) {
        super(i15, i16);
        if (i13 + i15 <= i11 && i14 + i16 <= i12) {
            this.f101609c = bArr;
            this.f101610d = i11;
            this.f101611e = i12;
            this.f101612f = i13;
            this.f101613g = i14;
            if (z11) {
                m108606n(i15, i16);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }

    @Override // com.google.zxing.AbstractC26978e
    /* renamed from: c */
    public byte[] mo108413c() {
        int iM108595e = m108595e();
        int iM108594b = m108594b();
        int i11 = this.f101610d;
        if (iM108595e == i11 && iM108594b == this.f101611e) {
            return this.f101609c;
        }
        int i12 = iM108595e * iM108594b;
        byte[] bArr = new byte[i12];
        int i13 = (this.f101613g * i11) + this.f101612f;
        if (iM108595e == i11) {
            System.arraycopy(this.f101609c, i13, bArr, 0, i12);
            return bArr;
        }
        for (int i14 = 0; i14 < iM108594b; i14++) {
            System.arraycopy(this.f101609c, i13, bArr, i14 * iM108595e, iM108595e);
            i13 += this.f101610d;
        }
        return bArr;
    }

    /* renamed from: k */
    public int m108603k() {
        return m108594b() / 2;
    }

    /* renamed from: l */
    public int m108604l() {
        return m108595e() / 2;
    }

    /* renamed from: m */
    public int[] m108605m() {
        int iM108595e = m108595e() / 2;
        int iM108594b = m108594b() / 2;
        int[] iArr = new int[iM108595e * iM108594b];
        byte[] bArr = this.f101609c;
        int i11 = (this.f101613g * this.f101610d) + this.f101612f;
        for (int i12 = 0; i12 < iM108594b; i12++) {
            int i13 = i12 * iM108595e;
            for (int i14 = 0; i14 < iM108595e; i14++) {
                iArr[i13 + i14] = ((bArr[(i14 * 2) + i11] & 255) * Constants.AUDIO_ENCODING_TYPE_AAC_16000_LOW) | (-16777216);
            }
            i11 += this.f101610d * 2;
        }
        return iArr;
    }
}
