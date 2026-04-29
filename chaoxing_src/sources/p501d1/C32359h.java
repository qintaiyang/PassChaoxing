package p501d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32359h {

    /* renamed from: a */
    public byte[] f124992a;

    /* renamed from: b */
    public int f124993b;

    /* renamed from: b */
    public final void m131843b(int i11) {
        byte[] bArr = this.f124992a;
        int length = bArr.length * 2;
        int i12 = this.f124993b;
        int i13 = i11 + i12;
        if (length <= i13) {
            length = i13;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i12);
        this.f124992a = bArr2;
    }

    /* renamed from: c */
    public final C32359h m131844c(int i11, int i12) {
        int i13 = this.f124993b;
        if (i13 + 2 > this.f124992a.length) {
            m131843b(2);
        }
        byte[] bArr = this.f124992a;
        bArr[i13] = (byte) i11;
        bArr[i13 + 1] = (byte) i12;
        this.f124993b = i13 + 2;
        return this;
    }

    /* renamed from: d */
    public final C32359h m131845d(int i11, int i12) {
        int i13 = this.f124993b;
        if (i13 + 3 > this.f124992a.length) {
            m131843b(3);
        }
        byte[] bArr = this.f124992a;
        bArr[i13] = (byte) i11;
        bArr[i13 + 1] = (byte) (i12 >>> 8);
        bArr[i13 + 2] = (byte) i12;
        this.f124993b = i13 + 3;
        return this;
    }

    /* renamed from: e */
    public final C32359h m131846e(int i11, int i12, int i13) {
        int i14 = this.f124993b;
        if (i14 + 5 > this.f124992a.length) {
            m131843b(5);
        }
        byte[] bArr = this.f124992a;
        bArr[i14] = (byte) i11;
        bArr[i14 + 1] = (byte) (i12 >>> 8);
        bArr[i14 + 2] = (byte) i12;
        bArr[i14 + 3] = (byte) (i13 >>> 8);
        bArr[i14 + 4] = (byte) i13;
        this.f124993b = i14 + 5;
        return this;
    }

    /* renamed from: f */
    public C32359h m131847f(int i11) {
        int i12 = this.f124993b;
        int i13 = i12 + 1;
        if (i13 > this.f124992a.length) {
            m131843b(1);
        }
        this.f124992a[i12] = (byte) i11;
        this.f124993b = i13;
        return this;
    }

    /* renamed from: g */
    public C32359h m131848g(byte[] bArr, int i11, int i12) {
        if (this.f124993b + i12 > this.f124992a.length) {
            m131843b(i12);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i11, this.f124992a, this.f124993b, i12);
        }
        this.f124993b += i12;
        return this;
    }

    /* renamed from: h */
    public C32359h m131849h(int i11) {
        int i12 = this.f124993b;
        if (i12 + 4 > this.f124992a.length) {
            m131843b(4);
        }
        byte[] bArr = this.f124992a;
        bArr[i12] = (byte) (i11 >>> 24);
        bArr[i12 + 1] = (byte) (i11 >>> 16);
        bArr[i12 + 2] = (byte) (i11 >>> 8);
        bArr[i12 + 3] = (byte) i11;
        this.f124993b = i12 + 4;
        return this;
    }

    /* renamed from: i */
    public C32359h m131850i(long j11) {
        int i11 = this.f124993b;
        if (i11 + 8 > this.f124992a.length) {
            m131843b(8);
        }
        byte[] bArr = this.f124992a;
        int i12 = (int) (j11 >>> 32);
        bArr[i11] = (byte) (i12 >>> 24);
        bArr[i11 + 1] = (byte) (i12 >>> 16);
        bArr[i11 + 2] = (byte) (i12 >>> 8);
        bArr[i11 + 3] = (byte) i12;
        int i13 = (int) j11;
        bArr[i11 + 4] = (byte) (i13 >>> 24);
        bArr[i11 + 5] = (byte) (i13 >>> 16);
        bArr[i11 + 6] = (byte) (i13 >>> 8);
        bArr[i11 + 7] = (byte) i13;
        this.f124993b = i11 + 8;
        return this;
    }

    /* renamed from: j */
    public C32359h m131851j(int i11) {
        int i12 = this.f124993b;
        if (i12 + 2 > this.f124992a.length) {
            m131843b(2);
        }
        byte[] bArr = this.f124992a;
        bArr[i12] = (byte) (i11 >>> 8);
        bArr[i12 + 1] = (byte) i11;
        this.f124993b = i12 + 2;
        return this;
    }

    public C32359h(int i11) {
        this.f124992a = new byte[i11];
    }

    /* renamed from: a */
    public final C32359h m131842a(String str, int i11, int i12) {
        int length = str.length();
        int i13 = i11;
        int i14 = i13;
        while (i13 < length) {
            char cCharAt = str.charAt(i13);
            if (cCharAt >= 1 && cCharAt <= 127) {
                i14++;
            } else if (cCharAt <= 2047) {
                i14 += 2;
            } else {
                i14 += 3;
            }
            i13++;
        }
        if (i14 <= i12) {
            int i15 = this.f124993b;
            int i16 = i15 - i11;
            int i17 = i16 - 2;
            if (i17 >= 0) {
                byte[] bArr = this.f124992a;
                bArr[i17] = (byte) (i14 >>> 8);
                bArr[i16 - 1] = (byte) i14;
            }
            if ((i15 + i14) - i11 > this.f124992a.length) {
                m131843b(i14 - i11);
            }
            int i18 = this.f124993b;
            while (i11 < length) {
                char cCharAt2 = str.charAt(i11);
                if (cCharAt2 >= 1 && cCharAt2 <= 127) {
                    this.f124992a[i18] = (byte) cCharAt2;
                    i18++;
                } else if (cCharAt2 <= 2047) {
                    byte[] bArr2 = this.f124992a;
                    int i19 = i18 + 1;
                    bArr2[i18] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                    i18 += 2;
                    bArr2[i19] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    byte[] bArr3 = this.f124992a;
                    bArr3[i18] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                    int i21 = i18 + 2;
                    bArr3[i18 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    i18 += 3;
                    bArr3[i21] = (byte) ((cCharAt2 & '?') | 128);
                }
                i11++;
            }
            this.f124993b = i18;
            return this;
        }
        throw new IllegalArgumentException("UTF8 string too large");
    }

    /* renamed from: k */
    public C32359h m131852k(String str) {
        int length = str.length();
        if (length <= 65535) {
            int i11 = this.f124993b;
            if (i11 + 2 + length > this.f124992a.length) {
                m131843b(length + 2);
            }
            byte[] bArr = this.f124992a;
            int i12 = i11 + 1;
            bArr[i11] = (byte) (length >>> 8);
            int i13 = i11 + 2;
            bArr[i12] = (byte) length;
            int i14 = 0;
            while (i14 < length) {
                char cCharAt = str.charAt(i14);
                if (cCharAt >= 1 && cCharAt <= 127) {
                    bArr[i13] = (byte) cCharAt;
                    i14++;
                    i13++;
                } else {
                    this.f124993b = i13;
                    return m131842a(str, i14, 65535);
                }
            }
            this.f124993b = i13;
            return this;
        }
        throw new IllegalArgumentException("UTF8 string too large");
    }
}
