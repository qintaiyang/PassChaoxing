package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.q3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27737q3 extends AbstractC27713o {

    /* renamed from: d */
    private static final byte[] f104605d = new byte[0];

    /* renamed from: b */
    private byte[] f104606b;

    /* renamed from: c */
    private final int[] f104607c;

    @Override // com.huawei.hms.scankit.p319p.AbstractC27713o
    /* renamed from: a */
    public C27742r mo111755a(int i11, C27742r c27742r) throws C27573a {
        AbstractC27728p4 abstractC27728p4M111757c = m111757c();
        int iM111850c = abstractC27728p4M111757c.m111850c();
        if (c27742r == null || c27742r.m111924e() < iM111850c) {
            c27742r = new C27742r(iM111850c);
        } else {
            c27742r.m111909a();
        }
        m111878a(iM111850c);
        byte[] bArrMo111304a = abstractC27728p4M111757c.mo111304a(i11, this.f104606b);
        int[] iArr = this.f104607c;
        for (int i12 = 0; i12 < iM111850c; i12++) {
            int i13 = (bArrMo111304a[i12] & 255) >> 3;
            iArr[i13] = iArr[i13] + 1;
        }
        int iM111877a = m111877a(iArr, false);
        if (iM111850c < 3) {
            for (int i14 = 0; i14 < iM111850c; i14++) {
                if ((bArrMo111304a[i14] & 255) < iM111877a) {
                    c27742r.m111927g(i14);
                }
            }
        } else {
            int i15 = bArrMo111304a[0] & 255;
            int i16 = bArrMo111304a[1] & 255;
            int i17 = 1;
            while (i17 < iM111850c - 1) {
                int i18 = i17 + 1;
                int i19 = bArrMo111304a[i18] & 255;
                if ((((i16 * 4) - i15) - i19) / 2 < iM111877a) {
                    c27742r.m111927g(i17);
                }
                i15 = i16;
                i17 = i18;
                i16 = i19;
            }
        }
        return c27742r;
    }

    public C27737q3(AbstractC27728p4 abstractC27728p4) {
        super(abstractC27728p4);
        this.f104606b = f104605d;
        this.f104607c = new int[32];
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27713o
    /* renamed from: a */
    public C27751s mo111301a() throws C27573a {
        AbstractC27728p4 abstractC27728p4M111757c = m111757c();
        int iM111850c = abstractC27728p4M111757c.m111850c();
        int iM111849a = abstractC27728p4M111757c.m111849a();
        m111878a(iM111850c);
        int[] iArr = this.f104607c;
        for (int i11 = 1; i11 < 5; i11++) {
            byte[] bArrMo111304a = abstractC27728p4M111757c.mo111304a((iM111849a * i11) / 5, this.f104606b);
            int i12 = (iM111850c * 4) / 5;
            for (int i13 = iM111850c / 5; i13 < i12; i13++) {
                int i14 = (bArrMo111304a[i13] & 255) >> 3;
                iArr[i14] = iArr[i14] + 1;
            }
        }
        int iM111877a = m111877a(iArr, true);
        byte[] bArrMo111305b = abstractC27728p4M111757c.mo111305b();
        int i15 = (iM111850c + 31) / 32;
        int[] iArr2 = new int[i15 * iM111849a];
        for (int i16 = 0; i16 < iM111849a; i16++) {
            int i17 = i16 * iM111850c;
            for (int i18 = 0; i18 < iM111850c; i18++) {
                if ((bArrMo111305b[i17 + i18] & 255) < iM111877a) {
                    int i19 = (i16 * i15) + (i18 >> 5);
                    iArr2[i19] = iArr2[i19] | (1 << (i18 & 31));
                }
            }
        }
        return new C27751s(iM111850c, iM111849a, i15, iArr2);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27713o
    /* renamed from: a */
    public AbstractC27713o mo111300a(AbstractC27728p4 abstractC27728p4) {
        return new C27737q3(abstractC27728p4);
    }

    /* renamed from: a */
    private void m111878a(int i11) {
        if (this.f104606b.length < i11) {
            this.f104606b = new byte[i11];
        }
        for (int i12 = 0; i12 < 32; i12++) {
            this.f104607c[i12] = 0;
        }
    }

    /* renamed from: a */
    private static int m111877a(int[] iArr, boolean z11) throws C27573a {
        int length = iArr.length;
        boolean z12 = false;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = iArr[i14];
            if (i15 > i11) {
                i13 = i14;
                i11 = i15;
            }
            if (i15 > i12) {
                i12 = i15;
            }
        }
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < length; i18++) {
            int i19 = i18 - i13;
            int i21 = iArr[i18] * i19 * i19;
            if (i21 > i17) {
                i16 = i18;
                i17 = i21;
            }
        }
        if (i13 <= i16) {
            int i22 = i13;
            i13 = i16;
            i16 = i22;
        }
        int i23 = i13 - i16;
        if (i23 <= length / 16) {
            throw C27573a.m110993a();
        }
        int i24 = i13 - 1;
        int i25 = i24;
        int i26 = -1;
        while (i24 > i16) {
            int i27 = i24 - i16;
            int i28 = i27 * i27 * (i13 - i24) * (i12 - iArr[i24]);
            if (i28 > i26) {
                i25 = i24;
                i26 = i28;
            }
            i24--;
        }
        if (z11) {
            if (i25 < 10 && i26 < 100000 && i23 < 10) {
                z12 = true;
            }
            C27746r3.f104650t = z12;
        }
        return i25 << 3;
    }
}
