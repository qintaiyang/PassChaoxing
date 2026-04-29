package com.google.zxing.qrcode.decoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.decoder.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27059e {

    /* renamed from: c */
    public static final int f101881c = 21522;

    /* renamed from: d */
    public static final int[][] f101882d = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: a */
    public final ErrorCorrectionLevel f101883a;

    /* renamed from: b */
    public final byte f101884b;

    /* renamed from: e */
    public static int m108886e(int i11, int i12) {
        return Integer.bitCount(i11 ^ i12);
    }

    /* renamed from: b */
    public static C27059e m108885b(int i11, int i12) {
        int iM108886e;
        int i13 = Integer.MAX_VALUE;
        int i14 = 0;
        for (int[] iArr : f101882d) {
            int i15 = iArr[0];
            if (i15 == i11 || i15 == i12) {
                return new C27059e(iArr[1]);
            }
            int iM108886e2 = m108886e(i11, i15);
            if (iM108886e2 < i13) {
                i14 = iArr[1];
                i13 = iM108886e2;
            }
            if (i11 != i12 && (iM108886e = m108886e(i12, i15)) < i13) {
                i14 = iArr[1];
                i13 = iM108886e;
            }
        }
        if (i13 <= 3) {
            return new C27059e(i14);
        }
        return null;
    }

    /* renamed from: c */
    public byte m108887c() {
        return this.f101884b;
    }

    /* renamed from: d */
    public ErrorCorrectionLevel m108888d() {
        return this.f101883a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C27059e)) {
            return false;
        }
        C27059e c27059e = (C27059e) obj;
        return this.f101883a == c27059e.f101883a && this.f101884b == c27059e.f101884b;
    }

    public int hashCode() {
        return (this.f101883a.ordinal() << 3) | this.f101884b;
    }

    public C27059e(int i11) {
        this.f101883a = ErrorCorrectionLevel.forBits((i11 >> 3) & 3);
        this.f101884b = (byte) (i11 & 7);
    }

    /* renamed from: a */
    public static C27059e m108884a(int i11, int i12) {
        C27059e c27059eM108885b = m108885b(i11, i12);
        if (c27059eM108885b != null) {
            return c27059eM108885b;
        }
        return m108885b(i11 ^ 21522, i12 ^ 21522);
    }
}
