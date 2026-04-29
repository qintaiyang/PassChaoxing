package p607gx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33435h0 extends AbstractC33449t {

    /* renamed from: g */
    public static final Pattern f128127g = Pattern.compile("[IOQ]");

    /* renamed from: h */
    public static final Pattern f128128h = Pattern.compile("[A-Z0-9]{17}");

    /* renamed from: r */
    public static boolean m135479r(CharSequence charSequence) {
        int i11 = 0;
        int iM135483w = 0;
        while (i11 < charSequence.length()) {
            int i12 = i11 + 1;
            iM135483w += m135483w(i12) * m135482v(charSequence.charAt(i11));
            i11 = i12;
        }
        return charSequence.charAt(8) == m135478q(iM135483w % 11);
    }

    /* renamed from: s */
    public static String m135480s(CharSequence charSequence) {
        char cCharAt = charSequence.charAt(0);
        char cCharAt2 = charSequence.charAt(1);
        if (cCharAt == '9') {
            if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                return "BR";
            }
            if (cCharAt2 < '3' || cCharAt2 > '9') {
                return null;
            }
            return "BR";
        }
        if (cCharAt == 'S') {
            if (cCharAt2 >= 'A' && cCharAt2 <= 'M') {
                return "UK";
            }
            if (cCharAt2 < 'N' || cCharAt2 > 'T') {
                return null;
            }
            return "DE";
        }
        if (cCharAt == 'Z') {
            if (cCharAt2 < 'A' || cCharAt2 > 'R') {
                return null;
            }
            return "IT";
        }
        switch (cCharAt) {
            case '1':
            case '4':
            case '5':
                return "US";
            case '2':
                return "CA";
            case '3':
                if (cCharAt2 < 'A' || cCharAt2 > 'W') {
                    return null;
                }
                return "MX";
            default:
                switch (cCharAt) {
                    case 'J':
                        if (cCharAt2 < 'A' || cCharAt2 > 'T') {
                            return null;
                        }
                        return "JP";
                    case 'K':
                        if (cCharAt2 < 'L' || cCharAt2 > 'R') {
                            return null;
                        }
                        return "KO";
                    case 'L':
                        return C27341e.f103034e;
                    case 'M':
                        if (cCharAt2 < 'A' || cCharAt2 > 'E') {
                            return null;
                        }
                        return "IN";
                    default:
                        switch (cCharAt) {
                            case 'V':
                                if (cCharAt2 >= 'F' && cCharAt2 <= 'R') {
                                    return "FR";
                                }
                                if (cCharAt2 < 'S' || cCharAt2 > 'W') {
                                    return null;
                                }
                                return "ES";
                            case 'W':
                                return "DE";
                            case 'X':
                                if (cCharAt2 == '0') {
                                    return "RU";
                                }
                                if (cCharAt2 < '3' || cCharAt2 > '9') {
                                    return null;
                                }
                                return "RU";
                            default:
                                return null;
                        }
                }
        }
    }

    /* renamed from: w */
    public static int m135483w(int i11) {
        if (i11 >= 1 && i11 <= 7) {
            return 9 - i11;
        }
        if (i11 == 8) {
            return 10;
        }
        if (i11 == 9) {
            return 0;
        }
        if (i11 < 10 || i11 > 17) {
            throw new IllegalArgumentException();
        }
        return 19 - i11;
    }

    /* renamed from: q */
    public static char m135478q(int i11) {
        if (i11 < 10) {
            return (char) (i11 + 48);
        }
        if (i11 == 10) {
            return 'X';
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: t */
    public static int m135481t(char c11) {
        if (c11 >= 'E' && c11 <= 'H') {
            return c11 + 1915;
        }
        if (c11 >= 'J' && c11 <= 'N') {
            return c11 + 1914;
        }
        if (c11 == 'P') {
            return 1993;
        }
        if (c11 >= 'R' && c11 <= 'T') {
            return c11 + 1912;
        }
        if (c11 >= 'V' && c11 <= 'Y') {
            return c11 + 1911;
        }
        if (c11 >= '1' && c11 <= '9') {
            return c11 + 1952;
        }
        if (c11 < 'A' || c11 > 'D') {
            throw new IllegalArgumentException();
        }
        return c11 + 1945;
    }

    /* renamed from: v */
    public static int m135482v(char c11) {
        if (c11 >= 'A' && c11 <= 'I') {
            return c11 - '@';
        }
        if (c11 >= 'J' && c11 <= 'R') {
            return c11 - 'I';
        }
        if (c11 >= 'S' && c11 <= 'Z') {
            return c11 - 'Q';
        }
        if (c11 < '0' || c11 > '9') {
            throw new IllegalArgumentException();
        }
        return c11 - '0';
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public C33433g0 mo135397k(C26984k c26984k) {
        if (c26984k.m108608b() != BarcodeFormat.CODE_39) {
            return null;
        }
        String strTrim = f128127g.matcher(c26984k.m108613g()).replaceAll("").trim();
        if (!f128128h.matcher(strTrim).matches()) {
            return null;
        }
        try {
            if (!m135479r(strTrim)) {
                return null;
            }
            String strSubstring = strTrim.substring(0, 3);
            return new C33433g0(strTrim, strSubstring, strTrim.substring(3, 9), strTrim.substring(9, 17), m135480s(strSubstring), strTrim.substring(3, 8), m135481t(strTrim.charAt(9)), strTrim.charAt(10), strTrim.substring(11));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
