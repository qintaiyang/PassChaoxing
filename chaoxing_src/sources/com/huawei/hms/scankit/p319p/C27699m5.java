package com.huawei.hms.scankit.p319p;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.m5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27699m5 {

    /* renamed from: a */
    private static final float[][] f104464a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, C27709n5.f104489b.length, 8);

    static {
        int i11;
        int i12 = 0;
        while (true) {
            int[] iArr = C27709n5.f104489b;
            if (i12 >= iArr.length) {
                return;
            }
            int i13 = iArr[i12];
            int i14 = i13 & 1;
            int i15 = 0;
            while (i15 < 8) {
                float f11 = 0.0f;
                while (true) {
                    i11 = i13 & 1;
                    if (i11 == i14) {
                        f11 += 1.0f;
                        i13 >>= 1;
                    }
                }
                f104464a[i12][7 - i15] = f11 / 17.0f;
                i15++;
                i14 = i11;
            }
            i12++;
        }
    }

    /* renamed from: a */
    private static int m111697a(int[] iArr) {
        long j11 = 0;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            for (int i12 = 0; i12 < iArr[i11]; i12++) {
                int i13 = 1;
                long j12 = j11 << 1;
                if (i11 % 2 != 0) {
                    i13 = 0;
                }
                j11 = j12 | i13;
            }
        }
        return (int) j11;
    }

    /* renamed from: b */
    private static int m111698b(int[] iArr) {
        int iM112010a = C27756s4.m112010a(iArr);
        float[] fArr = new float[8];
        if (iM112010a > 1) {
            for (int i11 = 0; i11 < 8; i11++) {
                fArr[i11] = iArr[i11] / iM112010a;
            }
        }
        float f11 = Float.MAX_VALUE;
        int i12 = -1;
        int i13 = 0;
        while (true) {
            float[][] fArr2 = f104464a;
            if (i13 < fArr2.length) {
                float[] fArr3 = fArr2[i13];
                float f12 = 0.0f;
                for (int i14 = 0; i14 < 8; i14++) {
                    float f13 = fArr3[i14] - fArr[i14];
                    f12 += f13 * f13;
                    if (f12 >= f11) {
                        break;
                    }
                }
                if (f12 < f11) {
                    i12 = C27709n5.f104489b[i13];
                    f11 = f12;
                }
                i13++;
            } else {
                return i12;
            }
        }
    }

    /* renamed from: c */
    private static int m111699c(int[] iArr) {
        int iM111697a = m111697a(iArr);
        if (C27709n5.m111749a(iM111697a) == -1) {
            return -1;
        }
        return iM111697a;
    }

    /* renamed from: d */
    public static int m111700d(int[] iArr) {
        int iM111699c = m111699c(m111701e(iArr));
        if (iM111699c != -1) {
            return iM111699c;
        }
        return m111698b(iArr);
    }

    /* renamed from: e */
    private static int[] m111701e(int[] iArr) {
        float fM112010a = C27756s4.m112010a(iArr);
        int[] iArr2 = new int[8];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 17; i13++) {
            float f11 = (fM112010a / 34.0f) + ((i13 * fM112010a) / 17.0f);
            int i14 = iArr[i12];
            if (i11 + i14 <= f11) {
                i11 += i14;
                i12++;
            }
            iArr2[i12] = iArr2[i12] + 1;
        }
        return iArr2;
    }
}
