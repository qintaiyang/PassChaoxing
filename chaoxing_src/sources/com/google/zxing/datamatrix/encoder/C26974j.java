package com.google.zxing.datamatrix.encoder;

import com.google.zxing.C26954c;
import java.util.Arrays;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26974j {

    /* renamed from: a */
    public static final char f101572a = 129;

    /* renamed from: b */
    public static final char f101573b = 230;

    /* renamed from: c */
    public static final char f101574c = 231;

    /* renamed from: d */
    public static final char f101575d = 235;

    /* renamed from: e */
    public static final char f101576e = 236;

    /* renamed from: f */
    public static final char f101577f = 237;

    /* renamed from: g */
    public static final char f101578g = 238;

    /* renamed from: h */
    public static final char f101579h = 239;

    /* renamed from: i */
    public static final char f101580i = 240;

    /* renamed from: j */
    public static final char f101581j = 254;

    /* renamed from: k */
    public static final char f101582k = 254;

    /* renamed from: l */
    public static final String f101583l = "[)>\u001e05\u001d";

    /* renamed from: m */
    public static final String f101584m = "[)>\u001e06\u001d";

    /* renamed from: n */
    public static final String f101585n = "\u001e\u0004";

    /* renamed from: o */
    public static final int f101586o = 0;

    /* renamed from: p */
    public static final int f101587p = 1;

    /* renamed from: q */
    public static final int f101588q = 2;

    /* renamed from: r */
    public static final int f101589r = 3;

    /* renamed from: s */
    public static final int f101590s = 4;

    /* renamed from: t */
    public static final int f101591t = 5;

    /* renamed from: c */
    public static String m108560c(String str, SymbolShapeHint symbolShapeHint, C26954c c26954c, C26954c c26954c2) {
        return m108561d(str, symbolShapeHint, c26954c, c26954c2, false);
    }

    /* renamed from: e */
    public static int m108562e(float[] fArr, int[] iArr, int i11, byte[] bArr) {
        for (int i12 = 0; i12 < 6; i12++) {
            int iCeil = (int) Math.ceil(fArr[i12]);
            iArr[i12] = iCeil;
            if (i11 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i11 = iCeil;
            }
            if (i11 == iCeil) {
                bArr[i12] = (byte) (bArr[i12] + 1);
            }
        }
        return i11;
    }

    /* renamed from: f */
    public static int m108563f(byte[] bArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            i11 += bArr[i12];
        }
        return i11;
    }

    /* renamed from: n */
    public static boolean m108571n(char c11) {
        return false;
    }

    /* renamed from: b */
    public static String m108559b(String str) {
        return m108561d(str, SymbolShapeHint.FORCE_NONE, null, null, false);
    }

    /* renamed from: d */
    public static String m108561d(String str, SymbolShapeHint symbolShapeHint, C26954c c26954c, C26954c c26954c2, boolean z11) {
        C26967c c26967c = new C26967c();
        int iM108541f = 0;
        InterfaceC26971g[] interfaceC26971gArr = {new C26965a(), c26967c, new C26976l(), new C26977m(), new C26970f(), new C26966b()};
        C26972h c26972h = new C26972h(str);
        c26972h.m108550o(symbolShapeHint);
        c26972h.m108548m(c26954c, c26954c2);
        if (str.startsWith(f101583l) && str.endsWith(f101585n)) {
            c26972h.m108554s(f101576e);
            c26972h.m108549n(2);
            c26972h.f101563f += 7;
        } else if (str.startsWith(f101584m) && str.endsWith(f101585n)) {
            c26972h.m108554s(f101577f);
            c26972h.m108549n(2);
            c26972h.f101563f += 7;
        }
        if (z11) {
            c26967c.m108516e(c26972h);
            iM108541f = c26972h.m108541f();
            c26972h.m108546k();
        }
        while (c26972h.m108545j()) {
            interfaceC26971gArr[iM108541f].mo108510b(c26972h);
            if (c26972h.m108541f() >= 0) {
                iM108541f = c26972h.m108541f();
                c26972h.m108546k();
            }
        }
        int iM108536a = c26972h.m108536a();
        c26972h.m108552q();
        int iM108585b = c26972h.m108543h().m108585b();
        if (iM108536a < iM108585b && iM108541f != 0 && iM108541f != 5 && iM108541f != 4) {
            c26972h.m108554s((char) 254);
        }
        StringBuilder sbM108537b = c26972h.m108537b();
        if (sbM108537b.length() < iM108585b) {
            sbM108537b.append(f101572a);
        }
        while (sbM108537b.length() < iM108585b) {
            sbM108537b.append(m108577t(sbM108537b.length() + 1));
        }
        return c26972h.m108537b().toString();
    }

    /* renamed from: h */
    public static boolean m108565h(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    /* renamed from: i */
    public static boolean m108566i(char c11) {
        return c11 >= 128 && c11 <= 255;
    }

    /* renamed from: j */
    public static boolean m108567j(char c11) {
        if (c11 == ' ') {
            return true;
        }
        if (c11 < '0' || c11 > '9') {
            return c11 >= 'A' && c11 <= 'Z';
        }
        return true;
    }

    /* renamed from: k */
    public static boolean m108568k(char c11) {
        return c11 >= ' ' && c11 <= '^';
    }

    /* renamed from: l */
    public static boolean m108569l(char c11) {
        if (c11 == ' ') {
            return true;
        }
        if (c11 < '0' || c11 > '9') {
            return c11 >= 'a' && c11 <= 'z';
        }
        return true;
    }

    /* renamed from: o */
    public static boolean m108572o(char c11) {
        return c11 == '\r' || c11 == '*' || c11 == '>';
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0208, code lost:
    
        return r18;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m108574q(CharSequence charSequence, int i11, int i12) {
        float[] fArr;
        float f11;
        int i13;
        if (i11 >= charSequence.length()) {
            return i12;
        }
        int i14 = 5;
        int i15 = 2;
        if (i12 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i12] = 0.0f;
        }
        byte[] bArr = new byte[6];
        int[] iArr = new int[6];
        int i16 = 0;
        while (true) {
            int i17 = i11 + i16;
            if (i17 == charSequence.length()) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                int iM108562e = m108562e(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iM108563f = m108563f(bArr);
                if (iArr[0] == iM108562e) {
                    return 0;
                }
                if (iM108563f == 1) {
                    if (bArr[i14] > 0) {
                        return i14;
                    }
                    if (bArr[4] > 0) {
                        return 4;
                    }
                    if (bArr[i15] > 0) {
                        return i15;
                    }
                    if (bArr[3] > 0) {
                        return 3;
                    }
                }
                return 1;
            }
            char cCharAt = charSequence.charAt(i17);
            i16++;
            if (m108565h(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
                f11 = 1.0f;
                i13 = 5;
            } else if (m108566i(cCharAt)) {
                f11 = 1.0f;
                i13 = 5;
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + 2.0f;
            } else {
                f11 = 1.0f;
                i13 = 5;
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + 1.0f;
            }
            if (m108567j(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m108566i(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m108569l(cCharAt)) {
                fArr[i15] = fArr[i15] + 0.6666667f;
            } else if (m108566i(cCharAt)) {
                fArr[i15] = fArr[i15] + 2.6666667f;
            } else {
                fArr[i15] = fArr[i15] + 1.3333334f;
            }
            if (m108570m(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (m108566i(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (m108568k(cCharAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (m108566i(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (m108571n(cCharAt)) {
                fArr[i13] = fArr[i13] + 4.0f;
            } else {
                fArr[i13] = fArr[i13] + f11;
            }
            if (i16 >= 4) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                m108562e(fArr, iArr, Integer.MAX_VALUE, bArr);
                if (iArr[0] < m108576s(iArr[i13], iArr[1], iArr[i15], iArr[3], iArr[4])) {
                    return 0;
                }
                int i18 = iArr[i13];
                if (i18 < iArr[0] || i18 + 1 < m108575r(iArr[1], iArr[2], iArr[3], iArr[4])) {
                    break;
                }
                if (iArr[4] + 1 < m108576s(iArr[i13], iArr[1], iArr[2], iArr[3], iArr[0])) {
                    return 4;
                }
                if (iArr[2] + 1 < m108576s(iArr[i13], iArr[1], iArr[4], iArr[3], iArr[0])) {
                    return 2;
                }
                if (iArr[3] + 1 < m108576s(iArr[i13], iArr[1], iArr[4], iArr[2], iArr[0])) {
                    return 3;
                }
                if (iArr[1] + 1 >= m108575r(iArr[0], iArr[i13], iArr[4], iArr[2])) {
                    continue;
                } else {
                    int i19 = iArr[1];
                    int i21 = iArr[3];
                    if (i19 < i21) {
                        return 1;
                    }
                    if (i19 == i21) {
                        for (int i22 = i11 + i16 + 1; i22 < charSequence.length(); i22++) {
                            char cCharAt2 = charSequence.charAt(i22);
                            if (m108572o(cCharAt2)) {
                                return 3;
                            }
                            if (!m108570m(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            }
            i14 = 5;
            i15 = 2;
        }
    }

    /* renamed from: t */
    public static char m108577t(int i11) {
        int i12 = (i11 * InterfaceC32369r.f125137C0) % 253;
        int i13 = i12 + 130;
        if (i13 > 254) {
            i13 = i12 - 124;
        }
        return (char) i13;
    }

    /* renamed from: a */
    public static int m108558a(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int i12 = i11;
        while (i12 < length && m108565h(charSequence.charAt(i12))) {
            i12++;
        }
        return i12 - i11;
    }

    /* renamed from: g */
    public static void m108564g(char c11) {
        String hexString = Integer.toHexString(c11);
        throw new IllegalArgumentException("Illegal character: " + c11 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    /* renamed from: m */
    public static boolean m108570m(char c11) {
        if (!m108572o(c11) && c11 != ' ') {
            if (c11 < '0' || c11 > '9') {
                if (c11 < 'A' || c11 > 'Z') {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* renamed from: p */
    public static int m108573p(CharSequence charSequence, int i11, int i12) {
        int iM108574q = m108574q(charSequence, i11, i12);
        if (i12 == 3 && iM108574q == 3) {
            int iMin = Math.min(i11 + 3, charSequence.length());
            while (i11 < iMin) {
                if (!m108570m(charSequence.charAt(i11))) {
                    return 0;
                }
                i11++;
            }
        } else if (i12 == 4 && iM108574q == 4) {
            int iMin2 = Math.min(i11 + 4, charSequence.length());
            while (i11 < iMin2) {
                if (!m108568k(charSequence.charAt(i11))) {
                    return 0;
                }
                i11++;
            }
        }
        return iM108574q;
    }

    /* renamed from: r */
    public static int m108575r(int i11, int i12, int i13, int i14) {
        return Math.min(i11, Math.min(i12, Math.min(i13, i14)));
    }

    /* renamed from: s */
    public static int m108576s(int i11, int i12, int i13, int i14, int i15) {
        return Math.min(m108575r(i11, i12, i13, i14), i15);
    }
}
