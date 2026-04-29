package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.k5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27679k5 extends C27737q3 {

    /* renamed from: e */
    private C27751s f104391e;

    /* renamed from: f */
    private AbstractC27728p4 f104392f;

    @Override // com.huawei.hms.scankit.p319p.C27737q3, com.huawei.hms.scankit.p319p.AbstractC27713o
    /* renamed from: a */
    public C27751s mo111301a() {
        C27751s c27751s = this.f104391e;
        if (c27751s != null) {
            return c27751s;
        }
        AbstractC27728p4 abstractC27728p4M111757c = m111757c();
        int iM111850c = abstractC27728p4M111757c.m111850c();
        int iM111849a = abstractC27728p4M111757c.m111849a();
        byte[] bArrMo111305b = abstractC27728p4M111757c.mo111305b();
        C27751s c27751s2 = new C27751s(iM111850c, iM111849a);
        byte[] bArrMo111305b2 = this.f104392f.mo111305b();
        int iM111850c2 = this.f104392f.m111850c();
        int iM111849a2 = this.f104392f.m111849a();
        int[] iArr = new int[256];
        for (int i11 = 0; i11 < iM111849a2; i11++) {
            int i12 = i11 * iM111850c2;
            for (int i13 = 0; i13 < iM111850c2; i13++) {
                int i14 = bArrMo111305b2[i12 + i13] & 255;
                iArr[i14] = iArr[i14] + 1;
            }
        }
        int i15 = 0;
        int i16 = 0;
        double d11 = 0.0d;
        for (int i17 = 256; i15 < i17; i17 = 256) {
            int i18 = 0;
            int i19 = 0;
            double d12 = 0.0d;
            while (i18 < i15) {
                i19 += iArr[i18];
                d12 += r12 * i18;
                i18++;
                iArr = iArr;
            }
            int[] iArr2 = iArr;
            int i21 = i15;
            int i22 = 0;
            double d13 = 0.0d;
            while (i21 < 256) {
                i22 += iArr2[i21];
                d13 += r12 * i21;
                i21++;
                i19 = i19;
            }
            int i23 = i19;
            double d14 = i23;
            int i24 = i15;
            int i25 = iM111850c2;
            double d15 = iM111850c2 * iM111849a2;
            double d16 = d14 / d15;
            double d17 = i22;
            double d18 = d17 / d15;
            double d19 = i23 > 0 ? d12 / d14 : 0.0d;
            double d21 = i22 > 0 ? d13 / d17 : 0.0d;
            double d22 = (d16 * d19) + (d18 * d21);
            double d23 = d19 - d22;
            double d24 = d21 - d22;
            double d25 = (d16 * d23 * d23) + (d18 * d24 * d24);
            if (d25 > d11) {
                i16 = i24;
                d11 = d25;
            }
            i15 = i24 + 1;
            iM111850c2 = i25;
            iArr = iArr2;
        }
        for (int i26 = 0; i26 < iM111849a; i26++) {
            int i27 = i26 * iM111850c;
            for (int i28 = 0; i28 < iM111850c; i28++) {
                if ((bArrMo111305b[i27 + i28] & 255) <= i16) {
                    c27751s2.m111982c(i28, i26);
                }
            }
        }
        this.f104391e = c27751s2;
        return c27751s2;
    }

    public C27679k5(AbstractC27728p4 abstractC27728p4) {
        super(abstractC27728p4);
        this.f104392f = abstractC27728p4;
    }
}
