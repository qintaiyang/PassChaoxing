package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.r4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27747r4 {
    /* renamed from: a */
    public static int m111952a(C27594c0 c27594c0) {
        return m111953a(c27594c0, true) + m111953a(c27594c0, false);
    }

    /* renamed from: a */
    private static boolean m111955a(byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, bArr.length);
        for (int iMax = Math.max(i11, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static int m111957b(C27594c0 c27594c0) {
        byte[][] bArrM111144a = c27594c0.m111144a();
        int iM111146c = c27594c0.m111146c();
        int iM111145b = c27594c0.m111145b();
        int i11 = 0;
        for (int i12 = 0; i12 < iM111145b - 1; i12++) {
            byte[] bArr = bArrM111144a[i12];
            int i13 = 0;
            while (i13 < iM111146c - 1) {
                byte b11 = bArr[i13];
                int i14 = i13 + 1;
                if (b11 == bArr[i14]) {
                    byte[] bArr2 = bArrM111144a[i12 + 1];
                    if (b11 == bArr2[i13] && b11 == bArr2[i14]) {
                        i11++;
                    }
                }
                i13 = i14;
            }
        }
        return i11 * 3;
    }

    /* renamed from: c */
    public static int m111958c(C27594c0 c27594c0) {
        byte[][] bArrM111144a = c27594c0.m111144a();
        int iM111146c = c27594c0.m111146c();
        int iM111145b = c27594c0.m111145b();
        int i11 = 0;
        for (int i12 = 0; i12 < iM111145b; i12++) {
            for (int i13 = 0; i13 < iM111146c; i13++) {
                byte[] bArr = bArrM111144a[i12];
                int i14 = i13 + 6;
                if (i14 < iM111146c && bArr[i13] == 1 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 1 && bArr[i13 + 3] == 1 && bArr[i13 + 4] == 1 && bArr[i13 + 5] == 0 && bArr[i14] == 1 && (m111955a(bArr, i13 - 4, i13) || m111955a(bArr, i13 + 7, i13 + 11))) {
                    i11++;
                }
                int i15 = i12 + 6;
                if (i15 < iM111145b && bArrM111144a[i12][i13] == 1 && bArrM111144a[i12 + 1][i13] == 0 && bArrM111144a[i12 + 2][i13] == 1 && bArrM111144a[i12 + 3][i13] == 1 && bArrM111144a[i12 + 4][i13] == 1 && bArrM111144a[i12 + 5][i13] == 0 && bArrM111144a[i15][i13] == 1 && (m111956a(bArrM111144a, i13, i12 - 4, i12) || m111956a(bArrM111144a, i13, i12 + 7, i12 + 11))) {
                    i11++;
                }
            }
        }
        return i11 * 40;
    }

    /* renamed from: d */
    public static int m111959d(C27594c0 c27594c0) {
        byte[][] bArrM111144a = c27594c0.m111144a();
        int iM111146c = c27594c0.m111146c();
        int iM111145b = c27594c0.m111145b();
        int i11 = 0;
        for (int i12 = 0; i12 < iM111145b; i12++) {
            byte[] bArr = bArrM111144a[i12];
            for (int i13 = 0; i13 < iM111146c; i13++) {
                if (bArr[i13] == 1) {
                    i11++;
                }
            }
        }
        int iM111145b2 = c27594c0.m111145b() * c27594c0.m111146c();
        return ((Math.abs((i11 * 2) - iM111145b2) * 10) / iM111145b2) * 10;
    }

    /* renamed from: a */
    private static boolean m111956a(byte[][] bArr, int i11, int i12, int i13) {
        int iMin = Math.min(i13, bArr.length);
        for (int iMax = Math.max(i12, 0); iMax < iMin; iMax++) {
            if (iMax < bArr.length && i11 < bArr[0].length && bArr[iMax][i11] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m111954a(int i11, int i12, int i13) {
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

    /* renamed from: a */
    private static int m111953a(C27594c0 c27594c0, boolean z11) {
        int iM111145b = z11 ? c27594c0.m111145b() : c27594c0.m111146c();
        int iM111146c = z11 ? c27594c0.m111146c() : c27594c0.m111145b();
        byte[][] bArrM111144a = c27594c0.m111144a();
        int i11 = 0;
        for (int i12 = 0; i12 < iM111145b; i12++) {
            byte b11 = -1;
            int i13 = 0;
            for (int i14 = 0; i14 < iM111146c; i14++) {
                byte b12 = z11 ? bArrM111144a[i12][i14] : bArrM111144a[i14][i12];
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
}
