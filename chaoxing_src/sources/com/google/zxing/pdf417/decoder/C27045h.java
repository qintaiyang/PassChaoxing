package com.google.zxing.pdf417.decoder;

import java.lang.reflect.Array;
import p665ix.C34986a;
import sx.C40104a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.pdf417.decoder.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27045h {

    /* renamed from: a */
    public static final float[][] f101862a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, C40104a.f146173i.length, 8);

    static {
        int i11;
        int i12 = 0;
        while (true) {
            int[] iArr = C40104a.f146173i;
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
                f101862a[i12][7 - i15] = f11 / 17.0f;
                i15++;
                i14 = i11;
            }
            i12++;
        }
    }

    /* renamed from: a */
    public static int m108831a(int[] iArr) {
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
    public static int m108832b(int[] iArr) {
        int iM138945d = C34986a.m138945d(iArr);
        float[] fArr = new float[8];
        if (iM138945d > 1) {
            for (int i11 = 0; i11 < 8; i11++) {
                fArr[i11] = iArr[i11] / iM138945d;
            }
        }
        float f11 = Float.MAX_VALUE;
        int i12 = -1;
        int i13 = 0;
        while (true) {
            float[][] fArr2 = f101862a;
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
                    i12 = C40104a.f146173i[i13];
                    f11 = f12;
                }
                i13++;
            } else {
                return i12;
            }
        }
    }

    /* renamed from: c */
    public static int m108833c(int[] iArr) {
        int iM108831a = m108831a(iArr);
        if (C40104a.m163035b(iM108831a) == -1) {
            return -1;
        }
        return iM108831a;
    }

    /* renamed from: d */
    public static int m108834d(int[] iArr) {
        int iM108833c = m108833c(m108835e(iArr));
        if (iM108833c != -1) {
            return iM108833c;
        }
        return m108832b(iArr);
    }

    /* renamed from: e */
    public static int[] m108835e(int[] iArr) {
        float fM138945d = C34986a.m138945d(iArr);
        int[] iArr2 = new int[8];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 17; i13++) {
            float f11 = (fM138945d / 34.0f) + ((i13 * fM138945d) / 17.0f);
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
