package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27798x1 extends AbstractC27755s3 {
    @Override // com.huawei.hms.scankit.p319p.AbstractC27755s3
    /* renamed from: a */
    public C27751s mo112005a(C27751s c27751s, int i11, int i12, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, float f27) throws C27573a {
        return mo112006a(c27751s, i11, i12, C27610d6.m111235a(f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, f27), false);
    }

    /* renamed from: b */
    public C27751s m112346b(C27751s c27751s, int i11, int i12, C27610d6 c27610d6) throws C27573a {
        if (i11 <= 0 || i12 <= 0) {
            throw C27573a.m110993a();
        }
        C27751s c27751s2 = new C27751s(i11, i12);
        int i13 = i11 * 2;
        float[] fArr = new float[i13];
        for (int i14 = 0; i14 < i12; i14++) {
            float f11 = i14 + 0.5f;
            for (int i15 = 0; i15 < i13; i15 += 2) {
                fArr[i15] = (i15 / 2) + 0.5f;
                fArr[i15 + 1] = f11;
            }
            if (C27746r3.f104646p && C27746r3.f104643m) {
                c27610d6.m111241b(fArr);
            } else {
                c27610d6.m111240a(fArr);
            }
            int iM111984e = c27751s.m111984e();
            int iM111981c = c27751s.m111981c();
            for (int i16 = 0; i16 < i13; i16 += 2) {
                try {
                    int i17 = (int) fArr[i16];
                    int i18 = (int) fArr[i16 + 1];
                    if (i17 < -1 || i17 > iM111984e || i18 < -1 || i18 > iM111981c) {
                        c27751s2.m111982c(i16 / 2, i14);
                    } else if (c27751s.m111980b(i17, i18)) {
                        c27751s2.m111982c(i16 / 2, i14);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw C27573a.m110993a();
                }
            }
        }
        return c27751s2;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27755s3
    /* renamed from: a */
    public C27751s mo112006a(C27751s c27751s, int i11, int i12, C27610d6 c27610d6, boolean z11) throws C27573a {
        boolean z12 = C27746r3.f104644n;
        if ((z12 && z11) || ((!z12 && !z11) || C27746r3.f104651u)) {
            return m112346b(c27751s, i11, i12, c27610d6);
        }
        return m112345a(c27751s, i11, i12, c27610d6);
    }

    /* renamed from: a */
    public C27751s m112345a(C27751s c27751s, int i11, int i12, C27610d6 c27610d6) throws C27573a {
        if (i11 > 0 && i12 > 0) {
            C27751s c27751s2 = new C27751s(i11, i12);
            char c11 = 0;
            int i13 = 0;
            while (i13 < i12) {
                int i14 = 0;
                while (i14 < i11) {
                    float f11 = i14;
                    float f12 = (f11 - 0.2f) + 0.5f;
                    float f13 = i13;
                    float f14 = f13 + 0.5f;
                    float f15 = f11 + 0.2f + 0.5f;
                    float f16 = f11 + 0.5f;
                    float[] fArr = new float[10];
                    fArr[c11] = f12;
                    fArr[1] = f14;
                    fArr[2] = f15;
                    fArr[3] = f14;
                    fArr[4] = f16;
                    fArr[5] = (f13 - 0.2f) + 0.5f;
                    fArr[6] = f16;
                    fArr[7] = f13 + 0.2f + 0.5f;
                    fArr[8] = f16;
                    fArr[9] = f14;
                    if (C27746r3.f104646p && C27746r3.f104643m) {
                        c27610d6.m111241b(fArr);
                    } else {
                        c27610d6.m111240a(fArr);
                    }
                    int iM111984e = c27751s.m111984e();
                    int iM111981c = c27751s.m111981c();
                    int i15 = 0;
                    for (int i16 = 0; i16 < 5; i16++) {
                        int i17 = i16 * 2;
                        try {
                            int i18 = (int) fArr[i17];
                            int i19 = (int) fArr[i17 + 1];
                            if (i18 >= -1 && i18 <= iM111984e && i19 >= -1 && i19 <= iM111981c) {
                                if (c27751s.m111980b(i18, i19)) {
                                    i15++;
                                }
                            }
                        } catch (ArrayIndexOutOfBoundsException unused) {
                            throw C27573a.m110993a();
                        }
                    }
                    if (i15 >= 3) {
                        c27751s2.m111982c(i14, i13);
                    }
                    i14++;
                    c11 = 0;
                }
                i13++;
                c11 = 0;
            }
            return c27751s2;
        }
        throw C27573a.m110993a();
    }
}
