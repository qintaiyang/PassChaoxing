package com.baidu.p121b.p122a;

/* renamed from: com.baidu.b.a.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4583k {

    /* renamed from: a */
    private final byte[] f9996a;

    /* renamed from: b */
    private final int[] f9997b;

    /* renamed from: c */
    private final byte[] f9998c;

    /* renamed from: d */
    private final int f9999d;

    /* renamed from: e */
    private int f10000e;

    /* renamed from: f */
    private int f10001f;

    public C4583k() {
        this(0);
    }

    /* renamed from: a */
    private static int m12399a(byte[] bArr, int i11) {
        return (int) (m12400b(bArr, i11, 4) & 4294967295L);
    }

    /* renamed from: b */
    private static long m12400b(byte[] bArr, int i11, int i12) {
        if (i12 > 8) {
            throw new IllegalArgumentException("can't read more than eight bytes into a long value");
        }
        long j11 = 0;
        for (int i13 = 0; i13 < i12; i13++) {
            j11 |= (bArr[i11 + i13] & 255) << (i13 * 8);
        }
        return j11;
    }

    public C4583k(int i11) {
        this.f9996a = new byte[1];
        this.f9997b = new int[4];
        this.f9998c = new byte[16];
        this.f9999d = i11;
        m12401b();
    }

    /* renamed from: b */
    private void m12401b() {
        int[] iArr = this.f9997b;
        int i11 = this.f9999d;
        iArr[0] = 606290984 + i11;
        iArr[1] = (-2048144777) + i11;
        iArr[2] = i11;
        iArr[3] = i11 - (-1640531535);
    }

    /* renamed from: a */
    public long m12403a() {
        int i11 = 0;
        int iRotateLeft = (this.f10000e > 16 ? Integer.rotateLeft(this.f9997b[0], 1) + Integer.rotateLeft(this.f9997b[1], 7) + Integer.rotateLeft(this.f9997b[2], 12) + Integer.rotateLeft(this.f9997b[3], 18) : this.f9997b[2] + 374761393) + this.f10000e;
        int i12 = this.f10001f - 4;
        while (i11 <= i12) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + (m12399a(this.f9998c, i11) * (-1028477379)), 17) * 668265263;
            i11 += 4;
        }
        while (i11 < this.f10001f) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + ((this.f9998c[i11] & 255) * 374761393), 11) * (-1640531535);
            i11++;
        }
        int i13 = (iRotateLeft ^ (iRotateLeft >>> 15)) * (-2048144777);
        int i14 = (i13 ^ (i13 >>> 13)) * (-1028477379);
        return (i14 ^ (i14 >>> 16)) & 4294967295L;
    }

    /* renamed from: b */
    private void m12402b(byte[] bArr, int i11) {
        int[] iArr = this.f9997b;
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        int i15 = iArr[3];
        int iRotateLeft = Integer.rotateLeft(i12 + (m12399a(bArr, i11) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft2 = Integer.rotateLeft(i13 + (m12399a(bArr, i11 + 4) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft3 = Integer.rotateLeft(i14 + (m12399a(bArr, i11 + 8) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft4 = Integer.rotateLeft(i15 + (m12399a(bArr, i11 + 12) * (-2048144777)), 13) * (-1640531535);
        int[] iArr2 = this.f9997b;
        iArr2[0] = iRotateLeft;
        iArr2[1] = iRotateLeft2;
        iArr2[2] = iRotateLeft3;
        iArr2[3] = iRotateLeft4;
        this.f10001f = 0;
    }

    /* renamed from: a */
    public void m12404a(byte[] bArr, int i11, int i12) {
        if (i12 <= 0) {
            return;
        }
        this.f10000e += i12;
        int i13 = i11 + i12;
        int i14 = this.f10001f;
        if (i14 + i12 < 16) {
            System.arraycopy(bArr, i11, this.f9998c, i14, i12);
            this.f10001f += i12;
            return;
        }
        if (i14 > 0) {
            int i15 = 16 - i14;
            System.arraycopy(bArr, i11, this.f9998c, i14, i15);
            m12402b(this.f9998c, 0);
            i11 += i15;
        }
        int i16 = i13 - 16;
        while (i11 <= i16) {
            m12402b(bArr, i11);
            i11 += 16;
        }
        if (i11 < i13) {
            int i17 = i13 - i11;
            this.f10001f = i17;
            System.arraycopy(bArr, i11, this.f9998c, 0, i17);
        }
    }
}
