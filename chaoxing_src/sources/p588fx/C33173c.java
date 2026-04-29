package p588fx;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p637hx.C33701a;
import p637hx.C33702b;
import p698jx.C35226a;
import p698jx.C35229d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33173c {

    /* renamed from: a */
    public static final int f127528a = 33;

    /* renamed from: b */
    public static final int f127529b = 0;

    /* renamed from: c */
    public static final int f127530c = 32;

    /* renamed from: d */
    public static final int f127531d = 4;

    /* renamed from: e */
    public static final int[] f127532e = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* renamed from: b */
    public static void m134788b(C33702b c33702b, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13 += 2) {
            int i14 = i11 - i13;
            int i15 = i14;
            while (true) {
                int i16 = i11 + i13;
                if (i15 <= i16) {
                    c33702b.m136478u(i15, i14);
                    c33702b.m136478u(i15, i16);
                    c33702b.m136478u(i14, i15);
                    c33702b.m136478u(i16, i15);
                    i15++;
                }
            }
        }
        int i17 = i11 - i12;
        c33702b.m136478u(i17, i17);
        int i18 = i17 + 1;
        c33702b.m136478u(i18, i17);
        c33702b.m136478u(i17, i18);
        int i19 = i11 + i12;
        c33702b.m136478u(i19, i17);
        c33702b.m136478u(i19, i18);
        c33702b.m136478u(i19, i19 - 1);
    }

    /* renamed from: g */
    public static C33171a m134793g(byte[] bArr) {
        return m134795i(bArr, 33, 0, null);
    }

    /* renamed from: h */
    public static C33171a m134794h(byte[] bArr, int i11, int i12) {
        return m134795i(bArr, i11, i12, null);
    }

    /* renamed from: l */
    public static C35226a m134798l(int i11) {
        if (i11 == 4) {
            return C35226a.f133067k;
        }
        if (i11 == 6) {
            return C35226a.f133066j;
        }
        if (i11 == 8) {
            return C35226a.f133070n;
        }
        if (i11 == 10) {
            return C35226a.f133065i;
        }
        if (i11 == 12) {
            return C35226a.f133064h;
        }
        throw new IllegalArgumentException("Unsupported word size " + i11);
    }

    /* renamed from: a */
    public static int[] m134787a(C33701a c33701a, int i11, int i12) {
        int[] iArr = new int[i12];
        int iM136450n = c33701a.m136450n() / i11;
        for (int i13 = 0; i13 < iM136450n; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 |= c33701a.m136446j((i13 * i11) + i15) ? 1 << ((i11 - i15) - 1) : 0;
            }
            iArr[i13] = i14;
        }
        return iArr;
    }

    /* renamed from: c */
    public static void m134789c(C33702b c33702b, boolean z11, int i11, C33701a c33701a) {
        int i12 = i11 / 2;
        int i13 = 0;
        if (z11) {
            while (i13 < 7) {
                int i14 = (i12 - 3) + i13;
                if (c33701a.m136446j(i13)) {
                    c33702b.m136478u(i14, i12 - 5);
                }
                if (c33701a.m136446j(i13 + 7)) {
                    c33702b.m136478u(i12 + 5, i14);
                }
                if (c33701a.m136446j(20 - i13)) {
                    c33702b.m136478u(i14, i12 + 5);
                }
                if (c33701a.m136446j(27 - i13)) {
                    c33702b.m136478u(i12 - 5, i14);
                }
                i13++;
            }
            return;
        }
        while (i13 < 10) {
            int i15 = (i12 - 5) + i13 + (i13 / 5);
            if (c33701a.m136446j(i13)) {
                c33702b.m136478u(i15, i12 - 7);
            }
            if (c33701a.m136446j(i13 + 10)) {
                c33702b.m136478u(i12 + 7, i15);
            }
            if (c33701a.m136446j(29 - i13)) {
                c33702b.m136478u(i15, i12 + 7);
            }
            if (c33701a.m136446j(39 - i13)) {
                c33702b.m136478u(i12 - 7, i15);
            }
            i13++;
        }
    }

    /* renamed from: d */
    public static C33171a m134790d(String str) {
        return m134793g(str.getBytes(StandardCharsets.ISO_8859_1));
    }

    /* renamed from: e */
    public static C33171a m134791e(String str, int i11, int i12) {
        return m134795i(str.getBytes(StandardCharsets.ISO_8859_1), i11, i12, null);
    }

    /* renamed from: f */
    public static C33171a m134792f(String str, int i11, int i12, Charset charset) {
        return m134795i(str.getBytes(charset != null ? charset : StandardCharsets.ISO_8859_1), i11, i12, charset);
    }

    /* renamed from: i */
    public static C33171a m134795i(byte[] bArr, int i11, int i12, Charset charset) {
        C33701a c33701aM134799m;
        int i13;
        boolean z11;
        int iAbs;
        int iM134800n;
        int i14;
        C33701a c33701aM134804a = new C33174d(bArr, charset).m134804a();
        int iM136450n = ((c33701aM134804a.m136450n() * i11) / 100) + 11;
        int iM136450n2 = c33701aM134804a.m136450n() + iM136450n;
        int i15 = 0;
        int i16 = 1;
        if (i12 == 0) {
            C33701a c33701aM134799m2 = null;
            int i17 = 0;
            int i18 = 0;
            while (i17 <= 32) {
                boolean z12 = i17 <= 3;
                int i19 = z12 ? i17 + 1 : i17;
                int iM134800n2 = m134800n(i19, z12);
                if (iM136450n2 <= iM134800n2) {
                    if (c33701aM134799m2 == null || i18 != f127532e[i19]) {
                        int i21 = f127532e[i19];
                        i18 = i21;
                        c33701aM134799m2 = m134799m(c33701aM134804a, i21);
                    }
                    int i22 = iM134800n2 - (iM134800n2 % i18);
                    if ((!z12 || c33701aM134799m2.m136450n() <= i18 * 64) && c33701aM134799m2.m136450n() + iM136450n <= i22) {
                        c33701aM134799m = c33701aM134799m2;
                        i13 = i18;
                        z11 = z12;
                        iAbs = i19;
                        iM134800n = iM134800n2;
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
            throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i12)));
        }
        iM134800n = m134800n(iAbs, z11);
        i13 = f127532e[iAbs];
        int i23 = iM134800n - (iM134800n % i13);
        c33701aM134799m = m134799m(c33701aM134804a, i13);
        if (c33701aM134799m.m136450n() + iM136450n > i23) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        if (z11 && c33701aM134799m.m136450n() > i13 * 64) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        C33701a c33701aM134796j = m134796j(c33701aM134799m, iM134800n, i13);
        int iM136450n3 = c33701aM134799m.m136450n() / i13;
        C33701a c33701aM134797k = m134797k(z11, iAbs, iM136450n3);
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
        C33702b c33702b = new C33702b(i14);
        int i31 = 0;
        int i32 = 0;
        while (i31 < iAbs) {
            int i33 = ((iAbs - i31) * 4) + (z11 ? 9 : 12);
            int i34 = 0;
            while (i34 < i33) {
                int i35 = i34 * 2;
                while (i15 < i25) {
                    if (c33701aM134796j.m136446j(i32 + i35 + i15)) {
                        int i36 = i31 * 2;
                        c33702b.m136478u(iArr[i36 + i15], iArr[i36 + i34]);
                    }
                    if (c33701aM134796j.m136446j((i33 * 2) + i32 + i35 + i15)) {
                        int i37 = i31 * 2;
                        c33702b.m136478u(iArr[i37 + i34], iArr[((i24 - 1) - i37) - i15]);
                    }
                    if (c33701aM134796j.m136446j((i33 * 4) + i32 + i35 + i15)) {
                        int i38 = (i24 - 1) - (i31 * 2);
                        c33702b.m136478u(iArr[i38 - i15], iArr[i38 - i34]);
                    }
                    if (c33701aM134796j.m136446j((i33 * 6) + i32 + i35 + i15)) {
                        int i39 = i31 * 2;
                        c33702b.m136478u(iArr[((i24 - 1) - i39) - i34], iArr[i39 + i15]);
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
        m134789c(c33702b, z11, i14, c33701aM134797k);
        if (z11) {
            m134788b(c33702b, i14 / 2, 5);
        } else {
            int i41 = i14 / 2;
            m134788b(c33702b, i41, 7);
            int i42 = 0;
            int i43 = 0;
            while (i43 < (i24 / 2) - 1) {
                for (int i44 = i41 & 1; i44 < i14; i44 += 2) {
                    int i45 = i41 - i42;
                    c33702b.m136478u(i45, i44);
                    int i46 = i41 + i42;
                    c33702b.m136478u(i46, i44);
                    c33702b.m136478u(i44, i45);
                    c33702b.m136478u(i44, i46);
                }
                i43 += 15;
                i42 += 16;
            }
        }
        C33171a c33171a = new C33171a();
        c33171a.m134782g(z11);
        c33171a.m134785j(i14);
        c33171a.m134783h(iAbs);
        c33171a.m134781f(iM136450n3);
        c33171a.m134784i(c33702b);
        return c33171a;
    }

    /* renamed from: k */
    public static C33701a m134797k(boolean z11, int i11, int i12) {
        C33701a c33701a = new C33701a();
        if (z11) {
            c33701a.m136441c(i11 - 1, 2);
            c33701a.m136441c(i12 - 1, 6);
            return m134796j(c33701a, 28, 4);
        }
        c33701a.m136441c(i11 - 1, 5);
        c33701a.m136441c(i12 - 1, 11);
        return m134796j(c33701a, 40, 4);
    }

    /* renamed from: m */
    public static C33701a m134799m(C33701a c33701a, int i11) {
        C33701a c33701a2 = new C33701a();
        int iM136450n = c33701a.m136450n();
        int i12 = (1 << i11) - 2;
        int i13 = 0;
        while (i13 < iM136450n) {
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = i13 + i15;
                if (i16 >= iM136450n || c33701a.m136446j(i16)) {
                    i14 |= 1 << ((i11 - 1) - i15);
                }
            }
            int i17 = i14 & i12;
            if (i17 == i12) {
                c33701a2.m136441c(i17, i11);
            } else if (i17 == 0) {
                c33701a2.m136441c(i14 | 1, i11);
            } else {
                c33701a2.m136441c(i14, i11);
                i13 += i11;
            }
            i13--;
            i13 += i11;
        }
        return c33701a2;
    }

    /* renamed from: n */
    public static int m134800n(int i11, boolean z11) {
        return ((z11 ? 88 : 112) + (i11 * 16)) * i11;
    }

    /* renamed from: j */
    public static C33701a m134796j(C33701a c33701a, int i11, int i12) {
        int iM136450n = c33701a.m136450n() / i12;
        C35229d c35229d = new C35229d(m134798l(i12));
        int i13 = i11 / i12;
        int[] iArrM134787a = m134787a(c33701a, i12, i13);
        c35229d.m140184b(iArrM134787a, i13 - iM136450n);
        C33701a c33701a2 = new C33701a();
        c33701a2.m136441c(0, i11 % i12);
        for (int i14 : iArrM134787a) {
            c33701a2.m136441c(i14, i12);
        }
        return c33701a2;
    }
}
