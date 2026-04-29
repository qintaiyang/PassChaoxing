package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.e6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27620e6 extends AbstractC27728p4 {

    /* renamed from: c */
    private final byte[] f104115c;

    /* renamed from: d */
    private final int f104116d;

    /* renamed from: e */
    private final int f104117e;

    /* renamed from: f */
    private final int f104118f;

    /* renamed from: g */
    private final int f104119g;

    @Override // com.huawei.hms.scankit.p319p.AbstractC27728p4
    /* renamed from: a */
    public byte[] mo111304a(int i11, byte[] bArr) {
        if (i11 < 0 || i11 >= m111849a()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i11);
        }
        int iM111850c = m111850c();
        if (bArr == null || bArr.length < iM111850c) {
            bArr = new byte[iM111850c];
        }
        System.arraycopy(this.f104115c, ((i11 + this.f104119g) * this.f104116d) + this.f104118f, bArr, 0, iM111850c);
        return bArr;
    }

    public C27620e6(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11) {
        super(i15, i16);
        if (i13 + i15 <= i11 && i14 + i16 <= i12) {
            this.f104115c = bArr;
            this.f104116d = i11;
            this.f104117e = i12;
            this.f104118f = i13;
            this.f104119g = i14;
            if (z11) {
                m111302a(i15, i16);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27728p4
    /* renamed from: b */
    public byte[] mo111305b() {
        int iM111850c = m111850c();
        int iM111849a = m111849a();
        int i11 = this.f104116d;
        if (iM111850c == i11 && iM111849a == this.f104117e) {
            return this.f104115c;
        }
        int i12 = iM111850c * iM111849a;
        byte[] bArr = new byte[i12];
        int i13 = (this.f104119g * i11) + this.f104118f;
        if (iM111850c == i11) {
            try {
                System.arraycopy(this.f104115c, i13, bArr, 0, i12);
                return bArr;
            } catch (ArrayIndexOutOfBoundsException | Exception unused) {
                return null;
            }
        }
        for (int i14 = 0; i14 < iM111849a; i14++) {
            try {
                System.arraycopy(this.f104115c, i13, bArr, i14 * iM111850c, iM111850c);
                i13 += this.f104116d;
            } catch (ArrayIndexOutOfBoundsException | Exception unused2) {
                return null;
            }
        }
        return bArr;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27728p4
    /* renamed from: a */
    public AbstractC27728p4 mo111303a(int i11, int i12, int i13, int i14) {
        return new C27620e6(this.f104115c, this.f104116d, this.f104117e, this.f104118f + i11, this.f104119g + i12, i13, i14, false);
    }

    /* renamed from: a */
    private void m111302a(int i11, int i12) {
        byte[] bArr = this.f104115c;
        int i13 = (this.f104119g * this.f104116d) + this.f104118f;
        int i14 = 0;
        while (i14 < i12) {
            int i15 = (i11 / 2) + i13;
            int i16 = (i13 + i11) - 1;
            int i17 = i13;
            while (i17 < i15) {
                if (C27795w7.m112303a(bArr, i17) && C27795w7.m112303a(bArr, i16)) {
                    byte b11 = bArr[i17];
                    bArr[i17] = bArr[i16];
                    bArr[i16] = b11;
                }
                i17++;
                i16--;
            }
            i14++;
            i13 += this.f104116d;
        }
    }
}
