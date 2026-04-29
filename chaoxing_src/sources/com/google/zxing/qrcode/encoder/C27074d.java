package com.google.zxing.qrcode.encoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.encoder.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27074d {

    /* renamed from: a */
    public static final int f101951a = 3;

    /* renamed from: b */
    public static final int f101952b = 3;

    /* renamed from: c */
    public static final int f101953c = 40;

    /* renamed from: d */
    public static final int f101954d = 10;

    /* renamed from: a */
    public static int m109022a(C27072b c27072b) {
        return m109023b(c27072b, true) + m109023b(c27072b, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m109027f(int i11, int i12, int i13) {
        int i14;
        int i15;
        switch (i11) {
            case 0:
                i13 += i12;
                i14 = i13 & 1;
                return i14 != 0;
            case 1:
                i14 = i13 & 1;
                if (i14 != 0) {
                }
                break;
            case 2:
                i14 = i12 % 3;
                if (i14 != 0) {
                }
                break;
            case 3:
                i14 = (i13 + i12) % 3;
                if (i14 != 0) {
                }
                break;
            case 4:
                i13 /= 2;
                i12 /= 3;
                i13 += i12;
                i14 = i13 & 1;
                if (i14 != 0) {
                }
                break;
            case 5:
                int i16 = i13 * i12;
                i14 = (i16 & 1) + (i16 % 3);
                if (i14 != 0) {
                }
                break;
            case 6:
                int i17 = i13 * i12;
                i15 = (i17 & 1) + (i17 % 3);
                i14 = i15 & 1;
                if (i14 != 0) {
                }
                break;
            case 7:
                i15 = ((i13 * i12) % 3) + ((i13 + i12) & 1);
                i14 = i15 & 1;
                if (i14 != 0) {
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: " + i11);
        }
    }

    /* renamed from: g */
    public static boolean m109028g(byte[] bArr, int i11, int i12) {
        if (i11 < 0 || bArr.length < i12) {
            return false;
        }
        while (i11 < i12) {
            if (bArr[i11] == 1) {
                return false;
            }
            i11++;
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m109029h(byte[][] bArr, int i11, int i12, int i13) {
        if (i12 < 0 || bArr.length < i13) {
            return false;
        }
        while (i12 < i13) {
            if (bArr[i12][i11] == 1) {
                return false;
            }
            i12++;
        }
        return true;
    }

    /* renamed from: b */
    public static int m109023b(C27072b c27072b, boolean z11) {
        int iM108993d = z11 ? c27072b.m108993d() : c27072b.m108994e();
        int iM108994e = z11 ? c27072b.m108994e() : c27072b.m108993d();
        byte[][] bArrM108992c = c27072b.m108992c();
        int i11 = 0;
        for (int i12 = 0; i12 < iM108993d; i12++) {
            byte b11 = -1;
            int i13 = 0;
            for (int i14 = 0; i14 < iM108994e; i14++) {
                byte b12 = z11 ? bArrM108992c[i12][i14] : bArrM108992c[i14][i12];
                if (b12 == b11) {
                    i13++;
                } else {
                    if (i13 >= 5) {
                        i11 += i13 - 2;
                    }
                    b11 = b12;
                    i13 = 1;
                }
            }
            if (i13 >= 5) {
                i11 += i13 - 2;
            }
        }
        return i11;
    }

    /* renamed from: c */
    public static int m109024c(C27072b c27072b) {
        byte[][] bArrM108992c = c27072b.m108992c();
        int iM108994e = c27072b.m108994e();
        int iM108993d = c27072b.m108993d();
        int i11 = 0;
        for (int i12 = 0; i12 < iM108993d - 1; i12++) {
            byte[] bArr = bArrM108992c[i12];
            int i13 = 0;
            while (i13 < iM108994e - 1) {
                byte b11 = bArr[i13];
                int i14 = i13 + 1;
                if (b11 == bArr[i14]) {
                    byte[] bArr2 = bArrM108992c[i12 + 1];
                    if (b11 == bArr2[i13] && b11 == bArr2[i14]) {
                        i11++;
                    }
                }
                i13 = i14;
            }
        }
        return i11 * 3;
    }

    /* renamed from: d */
    public static int m109025d(C27072b c27072b) {
        byte[][] bArrM108992c = c27072b.m108992c();
        int iM108994e = c27072b.m108994e();
        int iM108993d = c27072b.m108993d();
        int i11 = 0;
        for (int i12 = 0; i12 < iM108993d; i12++) {
            for (int i13 = 0; i13 < iM108994e; i13++) {
                byte[] bArr = bArrM108992c[i12];
                int i14 = i13 + 6;
                if (i14 < iM108994e && bArr[i13] == 1 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 1 && bArr[i13 + 3] == 1 && bArr[i13 + 4] == 1 && bArr[i13 + 5] == 0 && bArr[i14] == 1 && (m109028g(bArr, i13 - 4, i13) || m109028g(bArr, i13 + 7, i13 + 11))) {
                    i11++;
                }
                int i15 = i12 + 6;
                if (i15 < iM108993d && bArrM108992c[i12][i13] == 1 && bArrM108992c[i12 + 1][i13] == 0 && bArrM108992c[i12 + 2][i13] == 1 && bArrM108992c[i12 + 3][i13] == 1 && bArrM108992c[i12 + 4][i13] == 1 && bArrM108992c[i12 + 5][i13] == 0 && bArrM108992c[i15][i13] == 1 && (m109029h(bArrM108992c, i13, i12 - 4, i12) || m109029h(bArrM108992c, i13, i12 + 7, i12 + 11))) {
                    i11++;
                }
            }
        }
        return i11 * 40;
    }

    /* renamed from: e */
    public static int m109026e(C27072b c27072b) {
        byte[][] bArrM108992c = c27072b.m108992c();
        int iM108994e = c27072b.m108994e();
        int iM108993d = c27072b.m108993d();
        int i11 = 0;
        for (int i12 = 0; i12 < iM108993d; i12++) {
            byte[] bArr = bArrM108992c[i12];
            for (int i13 = 0; i13 < iM108994e; i13++) {
                if (bArr[i13] == 1) {
                    i11++;
                }
            }
        }
        int iM108993d2 = c27072b.m108993d() * c27072b.m108994e();
        return ((Math.abs((i11 * 2) - iM108993d2) * 10) / iM108993d2) * 10;
    }
}
