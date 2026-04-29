package com.huawei.hms.scankit.p319p;

import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27671j7 {

    /* renamed from: a */
    private static float f104354a = 2.51f;

    /* renamed from: b */
    private static float f104355b = 0.03f;

    /* renamed from: c */
    private static float f104356c = 2.43f;

    /* renamed from: d */
    private static float f104357d = 0.59f;

    /* renamed from: e */
    private static float f104358e = 0.14f;

    /* renamed from: f */
    private static HashMap<Integer, Integer> f104359f = new HashMap<>(255);

    /* renamed from: a */
    private static int m111573a(int i11, float f11) {
        if (f104359f.containsKey(Integer.valueOf(i11))) {
            return f104359f.get(Integer.valueOf(i11)).intValue();
        }
        float f12 = i11 / f11;
        int i12 = (int) ((f11 * (((f104354a * f12) + f104355b) * f12)) / ((f12 * ((f104356c * f12) + f104357d)) + f104358e));
        f104359f.put(Integer.valueOf(i11), Integer.valueOf(i12));
        return i12;
    }

    /* renamed from: b */
    public static AbstractC27728p4 m111575b(AbstractC27728p4 abstractC27728p4) {
        int iM111574a = m111574a(abstractC27728p4);
        int iM111850c = abstractC27728p4.m111850c();
        int iM111849a = abstractC27728p4.m111849a();
        byte[] bArrMo111305b = abstractC27728p4.mo111305b();
        byte[] bArr = new byte[iM111849a * iM111850c];
        for (int i11 = 0; i11 < iM111849a; i11++) {
            for (int i12 = 0; i12 < iM111850c; i12++) {
                int i13 = (i11 * iM111850c) + i12;
                bArr[i13] = (byte) (m111573a(bArrMo111305b[i13] & 255, iM111574a) & 255);
            }
        }
        f104359f = new HashMap<>(255);
        return new C27620e6(bArr, iM111850c, iM111849a, 0, 0, iM111850c, iM111849a, false);
    }

    /* renamed from: a */
    private static int m111574a(AbstractC27728p4 abstractC27728p4) {
        if (abstractC27728p4.mo111305b() == null) {
            return 1;
        }
        int iM111850c = abstractC27728p4.m111850c();
        int iM111849a = abstractC27728p4.m111849a();
        long j11 = 0;
        for (int i11 = iM111849a / 4; i11 < (iM111849a * 3) / 4; i11++) {
            for (int i12 = iM111850c / 4; i12 < (iM111850c * 3) / 4; i12++) {
                j11 += r0[(i11 * iM111850c) + i12] & 255;
            }
        }
        return (int) ((j11 / r0.length) * 4);
    }
}
