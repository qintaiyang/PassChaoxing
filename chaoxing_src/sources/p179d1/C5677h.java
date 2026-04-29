package p179d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5677h {

    /* renamed from: a */
    public byte[] f17335a;

    /* renamed from: b */
    public int f17336b;

    /* renamed from: b */
    public final void m19088b(int i9) {
        byte[] bArr = this.f17335a;
        int length = bArr.length * 2;
        int i10 = this.f17336b;
        int i11 = i9 + i10;
        if (length <= i11) {
            length = i11;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        this.f17335a = bArr2;
    }

    /* renamed from: c */
    public final C5677h m19089c(int i9, int i10) {
        int i11 = this.f17336b;
        if (i11 + 2 > this.f17335a.length) {
            m19088b(2);
        }
        byte[] bArr = this.f17335a;
        bArr[i11] = (byte) i9;
        bArr[i11 + 1] = (byte) i10;
        this.f17336b = i11 + 2;
        return this;
    }

    /* renamed from: d */
    public final C5677h m19090d(int i9, int i10) {
        int i11 = this.f17336b;
        if (i11 + 3 > this.f17335a.length) {
            m19088b(3);
        }
        byte[] bArr = this.f17335a;
        bArr[i11] = (byte) i9;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) i10;
        this.f17336b = i11 + 3;
        return this;
    }

    /* renamed from: e */
    public final C5677h m19091e(int i9, int i10, int i11) {
        int i12 = this.f17336b;
        if (i12 + 5 > this.f17335a.length) {
            m19088b(5);
        }
        byte[] bArr = this.f17335a;
        bArr[i12] = (byte) i9;
        bArr[i12 + 1] = (byte) (i10 >>> 8);
        bArr[i12 + 2] = (byte) i10;
        bArr[i12 + 3] = (byte) (i11 >>> 8);
        bArr[i12 + 4] = (byte) i11;
        this.f17336b = i12 + 5;
        return this;
    }

    /* renamed from: f */
    public C5677h m19092f(int i9) {
        int i10 = this.f17336b;
        int i11 = i10 + 1;
        if (i11 > this.f17335a.length) {
            m19088b(1);
        }
        this.f17335a[i10] = (byte) i9;
        this.f17336b = i11;
        return this;
    }

    /* renamed from: g */
    public C5677h m19093g(byte[] bArr, int i9, int i10) {
        if (this.f17336b + i10 > this.f17335a.length) {
            m19088b(i10);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i9, this.f17335a, this.f17336b, i10);
        }
        this.f17336b += i10;
        return this;
    }

    /* renamed from: h */
    public C5677h m19094h(int i9) {
        int i10 = this.f17336b;
        if (i10 + 4 > this.f17335a.length) {
            m19088b(4);
        }
        byte[] bArr = this.f17335a;
        bArr[i10] = (byte) (i9 >>> 24);
        bArr[i10 + 1] = (byte) (i9 >>> 16);
        bArr[i10 + 2] = (byte) (i9 >>> 8);
        bArr[i10 + 3] = (byte) i9;
        this.f17336b = i10 + 4;
        return this;
    }

    /* renamed from: i */
    public C5677h m19095i(long j9) {
        int i9 = this.f17336b;
        if (i9 + 8 > this.f17335a.length) {
            m19088b(8);
        }
        byte[] bArr = this.f17335a;
        int i10 = (int) (j9 >>> 32);
        bArr[i9] = (byte) (i10 >>> 24);
        bArr[i9 + 1] = (byte) (i10 >>> 16);
        bArr[i9 + 2] = (byte) (i10 >>> 8);
        bArr[i9 + 3] = (byte) i10;
        int i11 = (int) j9;
        bArr[i9 + 4] = (byte) (i11 >>> 24);
        bArr[i9 + 5] = (byte) (i11 >>> 16);
        bArr[i9 + 6] = (byte) (i11 >>> 8);
        bArr[i9 + 7] = (byte) i11;
        this.f17336b = i9 + 8;
        return this;
    }

    /* renamed from: j */
    public C5677h m19096j(int i9) {
        int i10 = this.f17336b;
        if (i10 + 2 > this.f17335a.length) {
            m19088b(2);
        }
        byte[] bArr = this.f17335a;
        bArr[i10] = (byte) (i9 >>> 8);
        bArr[i10 + 1] = (byte) i9;
        this.f17336b = i10 + 2;
        return this;
    }

    public C5677h(int i9) {
        this.f17335a = new byte[i9];
    }

    /* renamed from: a */
    public final C5677h m19087a(String str, int i9, int i10) {
        int length = str.length();
        int i11 = i9;
        int i12 = i11;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 1 && cCharAt <= 127) {
                i12++;
            } else if (cCharAt <= 2047) {
                i12 += 2;
            } else {
                i12 += 3;
            }
            i11++;
        }
        if (i12 <= i10) {
            int i13 = this.f17336b;
            int i14 = i13 - i9;
            int i15 = i14 - 2;
            if (i15 >= 0) {
                byte[] bArr = this.f17335a;
                bArr[i15] = (byte) (i12 >>> 8);
                bArr[i14 - 1] = (byte) i12;
            }
            if ((i13 + i12) - i9 > this.f17335a.length) {
                m19088b(i12 - i9);
            }
            int i16 = this.f17336b;
            while (i9 < length) {
                char cCharAt2 = str.charAt(i9);
                if (cCharAt2 >= 1 && cCharAt2 <= 127) {
                    this.f17335a[i16] = (byte) cCharAt2;
                    i16++;
                } else if (cCharAt2 <= 2047) {
                    byte[] bArr2 = this.f17335a;
                    int i17 = i16 + 1;
                    bArr2[i16] = (byte) (((cCharAt2 >> 6) & 31) | InterfaceC5687r.f17574p1);
                    i16 += 2;
                    bArr2[i17] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    byte[] bArr3 = this.f17335a;
                    bArr3[i16] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                    int i18 = i16 + 2;
                    bArr3[i16 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    i16 += 3;
                    bArr3[i18] = (byte) ((cCharAt2 & '?') | 128);
                }
                i9++;
            }
            this.f17336b = i16;
            return this;
        }
        throw new IllegalArgumentException("UTF8 string too large");
    }

    /* renamed from: k */
    public C5677h m19097k(String str) {
        int length = str.length();
        if (length <= 65535) {
            int i9 = this.f17336b;
            if (i9 + 2 + length > this.f17335a.length) {
                m19088b(length + 2);
            }
            byte[] bArr = this.f17335a;
            int i10 = i9 + 1;
            bArr[i9] = (byte) (length >>> 8);
            int i11 = i9 + 2;
            bArr[i10] = (byte) length;
            int i12 = 0;
            while (i12 < length) {
                char cCharAt = str.charAt(i12);
                if (cCharAt >= 1 && cCharAt <= 127) {
                    bArr[i11] = (byte) cCharAt;
                    i12++;
                    i11++;
                } else {
                    this.f17336b = i11;
                    return m19087a(str, i12, 65535);
                }
            }
            this.f17336b = i11;
            return this;
        }
        throw new IllegalArgumentException("UTF8 string too large");
    }
}
