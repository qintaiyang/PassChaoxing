package com.huawei.hms.scankit.p319p;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.e4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27618e4 extends C27737q3 {

    /* renamed from: f */
    private static int f104109f = 3;

    /* renamed from: g */
    private static int f104110g = 8;

    /* renamed from: h */
    private static int f104111h = 7;

    /* renamed from: i */
    private static int f104112i = 40;

    /* renamed from: j */
    private static int f104113j = 24;

    /* renamed from: e */
    private C27751s f104114e;

    /* renamed from: a */
    private static int m111294a(int i11, int i12, int i13) {
        return i11 < i12 ? i12 : i11 > i13 ? i13 : i11;
    }

    /* renamed from: a */
    private void m111296a(boolean z11) {
        if (z11) {
            f104109f = 2;
            f104110g = 4;
            f104111h = 3;
            f104112i = 20;
            return;
        }
        f104109f = 3;
        f104110g = 8;
        f104111h = 7;
        f104112i = 40;
    }

    public C27618e4(AbstractC27728p4 abstractC27728p4) {
        super(abstractC27728p4);
        m111296a(C27746r3.f104644n);
    }

    @Override // com.huawei.hms.scankit.p319p.C27737q3, com.huawei.hms.scankit.p319p.AbstractC27713o
    /* renamed from: a */
    public C27751s mo111301a() throws C27573a {
        C27751s c27751s = this.f104114e;
        if (c27751s != null) {
            return c27751s;
        }
        AbstractC27728p4 abstractC27728p4M111757c = m111757c();
        int iM111850c = abstractC27728p4M111757c.m111850c();
        int iM111849a = abstractC27728p4M111757c.m111849a();
        int i11 = f104112i;
        if (iM111850c >= i11 && iM111849a >= i11) {
            byte[] bArrMo111305b = abstractC27728p4M111757c.mo111305b();
            int i12 = f104109f;
            int i13 = iM111850c >> i12;
            int i14 = f104111h;
            if ((iM111850c & i14) != 0) {
                i13++;
            }
            int i15 = iM111849a >> i12;
            if ((i14 & iM111849a) != 0) {
                i15++;
            }
            int i16 = i15;
            this.f104114e = m111295a(bArrMo111305b, i13, i16, iM111850c, iM111849a, m111299a(bArrMo111305b, i13, i16, iM111850c, iM111849a));
        } else {
            this.f104114e = super.mo111301a();
        }
        return this.f104114e;
    }

    @Override // com.huawei.hms.scankit.p319p.C27737q3, com.huawei.hms.scankit.p319p.AbstractC27713o
    /* renamed from: a */
    public AbstractC27713o mo111300a(AbstractC27728p4 abstractC27728p4) {
        return new C27618e4(abstractC27728p4);
    }

    /* renamed from: a */
    private static C27751s m111295a(byte[] bArr, int i11, int i12, int i13, int i14, int[][] iArr) {
        int i15;
        int i16;
        int i17;
        int[] iArr2 = new int[i11 * i12];
        for (int i18 = 0; i18 < i12; i18++) {
            int iM111294a = m111294a(i18, 2, i12 - 3);
            for (int i19 = 0; i19 < i11; i19++) {
                int iM111294a2 = m111294a(i19, 2, i11 - 3);
                int[] iArr3 = iArr[iM111294a + 2];
                int i21 = iM111294a2 + 2;
                int i22 = iArr3[i21];
                if (iM111294a == 2 && iM111294a2 == 2) {
                    i17 = 0;
                } else if (iM111294a == 2) {
                    i16 = iArr3[iM111294a2 - 3];
                    i17 = 0;
                    i15 = 0;
                    iArr2[(i18 * i11) + i19] = (((i22 + i15) - i17) - i16) / 25;
                } else if (iM111294a2 == 2) {
                    i17 = iArr[iM111294a - 3][i21];
                } else {
                    int[] iArr4 = iArr[iM111294a - 3];
                    int i23 = iM111294a2 - 3;
                    i15 = iArr4[i23];
                    int i24 = iArr4[i21];
                    i16 = iArr3[i23];
                    i17 = i24;
                    iArr2[(i18 * i11) + i19] = (((i22 + i15) - i17) - i16) / 25;
                }
                i16 = 0;
                i15 = 0;
                iArr2[(i18 * i11) + i19] = (((i22 + i15) - i17) - i16) / 25;
            }
        }
        return new C27751s(i13, i14, (i13 + 31) / 32, m111298a(bArr, iArr2, i11, i12, i13, i14));
    }

    /* renamed from: a */
    private static int[] m111298a(byte[] bArr, int[] iArr, int i11, int i12, int i13, int i14) {
        int i15;
        int i16 = (i13 + 31) / 32;
        int i17 = i16 * i14;
        int[] iArr2 = new int[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            iArr2[i18] = 0;
        }
        int i19 = f104110g;
        for (int i21 = 0; i21 < i14; i21++) {
            int i22 = i21 / i19;
            for (int i23 = 0; i23 < i13; i23++) {
                if ((bArr[(i21 * i13) + i23] & 255) <= iArr[(i22 * i11) + (i23 / i19)] && (i15 = (i21 * i16) + (i23 / 32)) < i17) {
                    iArr2[i15] = iArr2[i15] | (1 << (i23 & 31));
                }
            }
        }
        return iArr2;
    }

    /* renamed from: a */
    private static int[][] m111299a(byte[] bArr, int i11, int i12, int i13, int i14) {
        int i15 = f104110g;
        int i16 = i14 - i15;
        int i17 = i13 - i15;
        char c11 = 1;
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, i12, i11);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, i12, i11);
        int i18 = 0;
        while (i18 < i12) {
            int i19 = i18 << f104109f;
            if (i19 > i16) {
                i19 = i16;
            }
            int i21 = 0;
            int i22 = 0;
            while (i21 < i11) {
                int i23 = i21 << f104109f;
                if (i23 > i17) {
                    i23 = i17;
                }
                int[] iArrM111297a = m111297a(i23, i19, i13, bArr);
                int i24 = iArrM111297a[0];
                int i25 = iArrM111297a[c11];
                int i26 = iArrM111297a[2];
                int i27 = i24 >> (f104109f * 2);
                if (i26 - i25 <= f104113j) {
                    i27 = i25 / 2;
                    if (i18 > 0 && i21 > 0) {
                        int[] iArr3 = iArr2[i18 - 1];
                        int i28 = i21 - 1;
                        int i29 = ((iArr3[i21] + (iArr2[i18][i28] * 2)) + iArr3[i28]) / 4;
                        if (i25 < i29) {
                            i27 = i29;
                        }
                    }
                }
                i22 += i27;
                iArr2[i18][i21] = i27;
                if (i18 == 0 && i21 == 0) {
                    iArr[i18][i21] = i27;
                } else if (i18 == 0) {
                    iArr[i18][i21] = i22;
                } else {
                    iArr[i18][i21] = iArr[i18 - 1][i21] + i22;
                }
                i21++;
                c11 = 1;
            }
            i18++;
            c11 = 1;
        }
        return iArr;
    }

    /* renamed from: a */
    private static int[] m111297a(int i11, int i12, int i13, byte[] bArr) {
        int i14 = (i12 * i13) + i11;
        int i15 = 0;
        int i16 = 0;
        int i17 = 255;
        int i18 = 0;
        while (i15 < f104110g) {
            for (int i19 = 0; i19 < f104110g; i19++) {
                int i21 = bArr[i14 + i19] & 255;
                i16 += i21;
                if (i21 < i17) {
                    i17 = i21;
                }
                if (i21 > i18) {
                    i18 = i21;
                }
            }
            if (i18 - i17 > f104113j) {
                while (true) {
                    i15++;
                    i14 += i13;
                    if (i15 < f104110g) {
                        for (int i22 = 0; i22 < f104110g; i22++) {
                            i16 += bArr[i14 + i22] & 255;
                        }
                    }
                }
            }
            i15++;
            i14 += i13;
        }
        return new int[]{i16, i17, i18};
    }
}
