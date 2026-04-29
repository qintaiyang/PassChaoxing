package p637hx;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33703c {

    /* renamed from: a */
    public final byte[] f129013a;

    /* renamed from: b */
    public int f129014b;

    /* renamed from: c */
    public int f129015c;

    /* renamed from: d */
    public int m136487d(int i11) {
        if (i11 < 1 || i11 > 32 || i11 > m136484a()) {
            throw new IllegalArgumentException(String.valueOf(i11));
        }
        int i12 = this.f129015c;
        int i13 = 0;
        if (i12 > 0) {
            int i14 = 8 - i12;
            int iMin = Math.min(i11, i14);
            int i15 = i14 - iMin;
            byte[] bArr = this.f129013a;
            int i16 = this.f129014b;
            int i17 = (((255 >> (8 - iMin)) << i15) & bArr[i16]) >> i15;
            i11 -= iMin;
            int i18 = this.f129015c + iMin;
            this.f129015c = i18;
            if (i18 == 8) {
                this.f129015c = 0;
                this.f129014b = i16 + 1;
            }
            i13 = i17;
        }
        if (i11 > 0) {
            while (i11 >= 8) {
                int i19 = i13 << 8;
                byte[] bArr2 = this.f129013a;
                int i21 = this.f129014b;
                i13 = (bArr2[i21] & 255) | i19;
                this.f129014b = i21 + 1;
                i11 -= 8;
            }
            if (i11 > 0) {
                int i22 = 8 - i11;
                int i23 = ((((255 >> i22) << i22) & this.f129013a[this.f129014b]) >> i22) | (i13 << i11);
                this.f129015c += i11;
                return i23;
            }
        }
        return i13;
    }

    /* renamed from: a */
    public int m136484a() {
        return ((this.f129013a.length - this.f129014b) * 8) - this.f129015c;
    }

    /* renamed from: b */
    public int m136485b() {
        return this.f129015c;
    }

    /* renamed from: c */
    public int m136486c() {
        return this.f129014b;
    }

    public C33703c(byte[] bArr) {
        this.f129013a = bArr;
    }
}
