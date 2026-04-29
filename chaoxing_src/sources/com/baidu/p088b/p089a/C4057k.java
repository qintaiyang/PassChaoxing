package com.baidu.p088b.p089a;

/* renamed from: com.baidu.b.a.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4057k {

    /* renamed from: a */
    private final byte[] f8269a;

    /* renamed from: b */
    private final int[] f8270b;

    /* renamed from: c */
    private final byte[] f8271c;

    /* renamed from: d */
    private final int f8272d;

    /* renamed from: e */
    private int f8273e;

    /* renamed from: f */
    private int f8274f;

    public C4057k() {
        this(0);
    }

    /* renamed from: a */
    private static int m9118a(byte[] bArr, int i9) {
        return (int) (m9119b(bArr, i9, 4) & 4294967295L);
    }

    /* renamed from: b */
    private static long m9119b(byte[] bArr, int i9, int i10) {
        if (i10 > 8) {
            throw new IllegalArgumentException("can't read more than eight bytes into a long value");
        }
        long j9 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j9 |= (bArr[i9 + i11] & 255) << (i11 * 8);
        }
        return j9;
    }

    public C4057k(int i9) {
        this.f8269a = new byte[1];
        this.f8270b = new int[4];
        this.f8271c = new byte[16];
        this.f8272d = i9;
        m9120b();
    }

    /* renamed from: b */
    private void m9120b() {
        int[] iArr = this.f8270b;
        int i9 = this.f8272d;
        iArr[0] = 606290984 + i9;
        iArr[1] = (-2048144777) + i9;
        iArr[2] = i9;
        iArr[3] = i9 - (-1640531535);
    }

    /* renamed from: a */
    public long m9122a() {
        int i9 = 0;
        int iRotateLeft = (this.f8273e > 16 ? Integer.rotateLeft(this.f8270b[0], 1) + Integer.rotateLeft(this.f8270b[1], 7) + Integer.rotateLeft(this.f8270b[2], 12) + Integer.rotateLeft(this.f8270b[3], 18) : this.f8270b[2] + 374761393) + this.f8273e;
        int i10 = this.f8274f - 4;
        while (i9 <= i10) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + (m9118a(this.f8271c, i9) * (-1028477379)), 17) * 668265263;
            i9 += 4;
        }
        while (i9 < this.f8274f) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + ((this.f8271c[i9] & 255) * 374761393), 11) * (-1640531535);
            i9++;
        }
        int i11 = (iRotateLeft ^ (iRotateLeft >>> 15)) * (-2048144777);
        int i12 = (i11 ^ (i11 >>> 13)) * (-1028477379);
        return (i12 ^ (i12 >>> 16)) & 4294967295L;
    }

    /* renamed from: b */
    private void m9121b(byte[] bArr, int i9) {
        int[] iArr = this.f8270b;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int iRotateLeft = Integer.rotateLeft(i10 + (m9118a(bArr, i9) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft2 = Integer.rotateLeft(i11 + (m9118a(bArr, i9 + 4) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft3 = Integer.rotateLeft(i12 + (m9118a(bArr, i9 + 8) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft4 = Integer.rotateLeft(i13 + (m9118a(bArr, i9 + 12) * (-2048144777)), 13) * (-1640531535);
        int[] iArr2 = this.f8270b;
        iArr2[0] = iRotateLeft;
        iArr2[1] = iRotateLeft2;
        iArr2[2] = iRotateLeft3;
        iArr2[3] = iRotateLeft4;
        this.f8274f = 0;
    }

    /* renamed from: a */
    public void m9123a(byte[] bArr, int i9, int i10) {
        if (i10 <= 0) {
            return;
        }
        this.f8273e += i10;
        int i11 = i9 + i10;
        int i12 = this.f8274f;
        if (i12 + i10 < 16) {
            System.arraycopy(bArr, i9, this.f8271c, i12, i10);
            this.f8274f += i10;
            return;
        }
        if (i12 > 0) {
            int i13 = 16 - i12;
            System.arraycopy(bArr, i9, this.f8271c, i12, i13);
            m9121b(this.f8271c, 0);
            i9 += i13;
        }
        int i14 = i11 - 16;
        while (i9 <= i14) {
            m9121b(bArr, i9);
            i9 += 16;
        }
        if (i9 < i11) {
            int i15 = i11 - i9;
            this.f8274f = i15;
            System.arraycopy(bArr, i9, this.f8271c, 0, i15);
        }
    }
}
