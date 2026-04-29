package com.huawei.hms.scankit.p319p;

import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.x2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27799x2 {

    /* renamed from: a */
    private static final int[] f104902a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* renamed from: a */
    private static int m112347a(int i11, boolean z11) {
        return ((z11 ? 88 : 112) + (i11 * 16)) * i11;
    }

    /* renamed from: a */
    public static C27623f m112348a(byte[] bArr, int i11, int i12) {
        C27742r c27742rM112350a;
        int i13;
        boolean z11;
        int iAbs;
        int iM112347a;
        int i14;
        C27742r c27742rM111180a = new C27598c4(bArr).m111180a();
        int iM111924e = ((c27742rM111180a.m111924e() * i11) / 100) + 11;
        int iM111924e2 = c27742rM111180a.m111924e() + iM111924e;
        int i15 = 0;
        int i16 = 1;
        if (i12 == 0) {
            C27742r c27742rM112350a2 = null;
            int i17 = 0;
            int i18 = 0;
            while (i17 <= 32) {
                boolean z12 = i17 <= 3;
                int i19 = z12 ? i17 + 1 : i17;
                int iM112347a2 = m112347a(i19, z12);
                if (iM111924e2 <= iM112347a2) {
                    if (c27742rM112350a2 == null || i18 != f104902a[i19]) {
                        int i21 = f104902a[i19];
                        i18 = i21;
                        c27742rM112350a2 = m112350a(c27742rM111180a, i21);
                    }
                    int i22 = iM112347a2 - (iM112347a2 % i18);
                    if ((!z12 || c27742rM112350a2.m111924e() <= i18 * 64) && c27742rM112350a2.m111924e() + iM111924e <= i22) {
                        c27742rM112350a = c27742rM112350a2;
                        i13 = i18;
                        z11 = z12;
                        iAbs = i19;
                        iM112347a = iM112347a2;
                    }
                }
                i17++;
                i15 = 0;
                i16 = 1;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        z11 = i12 < 0;
        iAbs = Math.abs(i12);
        if (iAbs > (z11 ? 4 : 32)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Illegal value %s for layers", Integer.valueOf(i12)));
        }
        iM112347a = m112347a(iAbs, z11);
        i13 = f104902a[iAbs];
        int i23 = iM112347a - (iM112347a % i13);
        c27742rM112350a = m112350a(c27742rM111180a, i13);
        if (c27742rM112350a.m111924e() + iM111924e > i23) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        if (z11 && c27742rM112350a.m111924e() > i13 * 64) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        C27742r c27742rM112355b = m112355b(c27742rM112350a, iM112347a, i13);
        int iM111924e3 = c27742rM112350a.m111924e() / i13;
        C27742r c27742rM112351a = m112351a(z11, iAbs, iM111924e3);
        int i24 = (z11 ? 11 : 14) + (iAbs * 4);
        int[] iArr = new int[i24];
        int i25 = 2;
        if (z11) {
            for (int i26 = 0; i26 < i24; i26++) {
                iArr[i26] = i26;
            }
            i14 = i24;
        } else {
            int i27 = i24 / 2;
            i14 = i24 + 1 + (((i27 - 1) / 15) * 2);
            int i28 = i14 / 2;
            for (int i29 = 0; i29 < i27; i29++) {
                iArr[(i27 - i29) - 1] = (i28 - r15) - 1;
                iArr[i27 + i29] = (i29 / 15) + i29 + i28 + i16;
            }
        }
        C27751s c27751s = new C27751s(i14);
        int i31 = 0;
        int i32 = 0;
        while (i31 < iAbs) {
            int i33 = ((iAbs - i31) * 4) + (z11 ? 9 : 12);
            int i34 = 0;
            while (i34 < i33) {
                int i35 = i34 * 2;
                while (i15 < i25) {
                    if (c27742rM112355b.m111918b(i32 + i35 + i15)) {
                        int i36 = i31 * 2;
                        c27751s.m111982c(iArr[i36 + i15], iArr[i36 + i34]);
                    }
                    if (c27742rM112355b.m111918b((i33 * 2) + i32 + i35 + i15)) {
                        int i37 = i31 * 2;
                        c27751s.m111982c(iArr[i37 + i34], iArr[((i24 - 1) - i37) - i15]);
                    }
                    if (c27742rM112355b.m111918b((i33 * 4) + i32 + i35 + i15)) {
                        int i38 = (i24 - 1) - (i31 * 2);
                        c27751s.m111982c(iArr[i38 - i15], iArr[i38 - i34]);
                    }
                    if (c27742rM112355b.m111918b((i33 * 6) + i32 + i35 + i15)) {
                        int i39 = i31 * 2;
                        c27751s.m111982c(iArr[((i24 - 1) - i39) - i34], iArr[i39 + i15]);
                    }
                    i15++;
                    i25 = 2;
                }
                i34++;
                i15 = 0;
                i25 = 2;
            }
            i32 += i33 * 8;
            i31++;
            i15 = 0;
            i25 = 2;
        }
        m112353a(c27751s, z11, i14, c27742rM112351a);
        if (z11) {
            m112352a(c27751s, i14 / 2, 5);
        } else {
            int i41 = i14 / 2;
            m112352a(c27751s, i41, 7);
            int i42 = 0;
            int i43 = 0;
            while (i42 < (i24 / 2) - 1) {
                for (int i44 = i41 & 1; i44 < i14; i44 += 2) {
                    int i45 = i41 - i43;
                    c27751s.m111982c(i45, i44);
                    int i46 = i41 + i43;
                    c27751s.m111982c(i46, i44);
                    c27751s.m111982c(i44, i45);
                    c27751s.m111982c(i44, i46);
                }
                i42 += 15;
                i43 += 16;
            }
        }
        C27623f c27623f = new C27623f();
        c27623f.m111311a(z11);
        c27623f.m111313c(i14);
        c27623f.m111312b(iAbs);
        c27623f.m111309a(iM111924e3);
        c27623f.m111310a(c27751s);
        return c27623f;
    }

    /* renamed from: b */
    private static C27742r m112355b(C27742r c27742r, int i11, int i12) {
        int iM111924e = c27742r.m111924e() / i12;
        C27740q6 c27740q6 = new C27740q6(m112349a(i12));
        int i13 = i11 / i12;
        int[] iArrM112354a = m112354a(c27742r, i12, i13);
        c27740q6.m111894a(iArrM112354a, i13 - iM111924e);
        C27742r c27742r2 = new C27742r();
        c27742r2.m111910a(0, i11 % i12);
        for (int i14 : iArrM112354a) {
            c27742r2.m111910a(i14, i12);
        }
        return c27742r2;
    }

    /* renamed from: a */
    private static void m112352a(C27751s c27751s, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13 += 2) {
            int i14 = i11 - i13;
            int i15 = i14;
            while (true) {
                int i16 = i11 + i13;
                if (i15 <= i16) {
                    c27751s.m111982c(i15, i14);
                    c27751s.m111982c(i15, i16);
                    c27751s.m111982c(i14, i15);
                    c27751s.m111982c(i16, i15);
                    i15++;
                }
            }
        }
        int i17 = i11 - i12;
        c27751s.m111982c(i17, i17);
        int i18 = i17 + 1;
        c27751s.m111982c(i18, i17);
        c27751s.m111982c(i17, i18);
        int i19 = i11 + i12;
        c27751s.m111982c(i19, i17);
        c27751s.m111982c(i19, i18);
        c27751s.m111982c(i19, i19 - 1);
    }

    /* renamed from: a */
    public static C27742r m112351a(boolean z11, int i11, int i12) {
        C27742r c27742r = new C27742r();
        if (z11) {
            c27742r.m111910a(i11 - 1, 2);
            c27742r.m111910a(i12 - 1, 6);
            return m112355b(c27742r, 28, 4);
        }
        c27742r.m111910a(i11 - 1, 5);
        c27742r.m111910a(i12 - 1, 11);
        return m112355b(c27742r, 40, 4);
    }

    /* renamed from: a */
    private static void m112353a(C27751s c27751s, boolean z11, int i11, C27742r c27742r) {
        int i12 = i11 / 2;
        int i13 = 0;
        if (z11) {
            while (i13 < 7) {
                int i14 = (i12 - 3) + i13;
                if (c27742r.m111918b(i13)) {
                    c27751s.m111982c(i14, i12 - 5);
                }
                if (c27742r.m111918b(i13 + 7)) {
                    c27751s.m111982c(i12 + 5, i14);
                }
                if (c27742r.m111918b(20 - i13)) {
                    c27751s.m111982c(i14, i12 + 5);
                }
                if (c27742r.m111918b(27 - i13)) {
                    c27751s.m111982c(i12 - 5, i14);
                }
                i13++;
            }
            return;
        }
        while (i13 < 10) {
            int i15 = (i12 - 5) + i13 + (i13 / 5);
            if (c27742r.m111918b(i13)) {
                c27751s.m111982c(i15, i12 - 7);
            }
            if (c27742r.m111918b(i13 + 10)) {
                c27751s.m111982c(i12 + 7, i15);
            }
            if (c27742r.m111918b(29 - i13)) {
                c27751s.m111982c(i15, i12 + 7);
            }
            if (c27742r.m111918b(39 - i13)) {
                c27751s.m111982c(i12 - 7, i15);
            }
            i13++;
        }
    }

    /* renamed from: a */
    private static int[] m112354a(C27742r c27742r, int i11, int i12) {
        int[] iArr = new int[i12];
        int iM111924e = c27742r.m111924e() / i11;
        for (int i13 = 0; i13 < iM111924e; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 |= c27742r.m111918b((i13 * i11) + i15) ? 1 << ((i11 - i15) - 1) : 0;
            }
            iArr[i13] = i14;
        }
        return iArr;
    }

    /* renamed from: a */
    private static C27717o3 m112349a(int i11) {
        if (i11 == 4) {
            return C27717o3.f104548k;
        }
        if (i11 == 6) {
            return C27717o3.f104547j;
        }
        if (i11 == 8) {
            return C27717o3.f104551n;
        }
        if (i11 == 10) {
            return C27717o3.f104546i;
        }
        if (i11 == 12) {
            return C27717o3.f104545h;
        }
        throw new IllegalArgumentException("Unsupported word size " + i11);
    }

    /* renamed from: a */
    public static C27742r m112350a(C27742r c27742r, int i11) {
        C27742r c27742r2 = new C27742r();
        int iM111924e = c27742r.m111924e();
        int i12 = (1 << i11) - 2;
        int i13 = 0;
        while (i13 < iM111924e) {
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = i13 + i15;
                if (i16 >= iM111924e || c27742r.m111918b(i16)) {
                    i14 |= 1 << ((i11 - 1) - i15);
                }
            }
            int i17 = i14 & i12;
            if (i17 == i12) {
                c27742r2.m111910a(i17, i11);
            } else if (i17 == 0) {
                c27742r2.m111910a(i14 | 1, i11);
            } else {
                c27742r2.m111910a(i14, i11);
                i13 += i11;
            }
            i13--;
            i13 += i11;
        }
        return c27742r2;
    }
}
