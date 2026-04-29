package kotlin.time;

import j50.InterfaceC35063f;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36694s0;
import kotlin.time.C36723h;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import v50.C40659d;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1062:1\n1015#1,6:1064\n1018#1,3:1070\n1015#1,6:1073\n1015#1,6:1079\n1018#1,3:1085\n1#2:1063\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n*L\n930#1:1064,6\n964#1:1070,3\n967#1:1073,6\n970#1:1079,6\n1015#1:1085,3\n*E\n"})
/* renamed from: kotlin.time.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36725j {

    /* renamed from: a */
    public static final int f136626a = 1000000;

    /* renamed from: b */
    public static final long f136627b = 4611686018426999999L;

    /* renamed from: c */
    public static final long f136628c = 4611686018427387903L;

    /* renamed from: d */
    public static final long f136629d = 4611686018426L;

    /* renamed from: i */
    public static final long m150763i(long j11, int i11) {
        return C36723h.m150681k((j11 << 1) + i11);
    }

    /* renamed from: j */
    public static final long m150764j(long j11) {
        return C36723h.m150681k((j11 << 1) + 1);
    }

    /* renamed from: l */
    public static final long m150766l(long j11) {
        return C36723h.m150681k(j11 << 1);
    }

    /* renamed from: p */
    public static final long m150770p(String str, boolean z11) {
        int i11;
        char cCharAt;
        char cCharAt2;
        int i12;
        boolean z12;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        C36723h.a aVar = C36723h.f136619b;
        long jM150733T = aVar.m150733T();
        char cCharAt3 = str.charAt(0);
        int length2 = (cCharAt3 == '+' || cCharAt3 == '-') ? 1 : 0;
        boolean z13 = length2 > 0;
        boolean z14 = z13 && C36680l0.m150082A5(str, '-', false, 2, null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c11 = ':';
        char c12 = '0';
        if (str.charAt(length2) == 'P') {
            int i13 = length2 + 1;
            if (i13 == length) {
                throw new IllegalArgumentException();
            }
            boolean z15 = false;
            DurationUnit durationUnit = null;
            while (i13 < length) {
                if (str.charAt(i13) != 'T') {
                    int i14 = i13;
                    while (true) {
                        if (i14 >= str.length()) {
                            i12 = length;
                            break;
                        }
                        char cCharAt4 = str.charAt(i14);
                        if (c12 > cCharAt4 || cCharAt4 >= c11) {
                            i12 = length;
                            if (!C36680l0.m150205m3("+-.", cCharAt4, false, 2, null)) {
                                break;
                            }
                        } else {
                            i12 = length;
                        }
                        i14++;
                        length = i12;
                        c12 = '0';
                        c11 = ':';
                    }
                    C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str.substring(i13, i14);
                    C35645f0.m144275o(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i13 + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt5 = str.charAt(length3);
                    i13 = length3 + 1;
                    DurationUnit durationUnitM150784f = C36728m.m150784f(cCharAt5, z15);
                    if (durationUnit != null && durationUnit.compareTo(durationUnitM150784f) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iM150104I3 = C36680l0.m150104I3(strSubstring, '.', 0, false, 6, null);
                    if (durationUnitM150784f != DurationUnit.SECONDS || iM150104I3 <= 0) {
                        z12 = z15;
                        jM150733T = C36723h.m150662Y(jM150733T, m150778x(m150771q(strSubstring), durationUnitM150784f));
                    } else {
                        C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iM150104I3);
                        C35645f0.m144275o(strSubstring2, "substring(...)");
                        z12 = z15;
                        long jM150662Y = C36723h.m150662Y(jM150733T, m150778x(m150771q(strSubstring2), durationUnitM150784f));
                        C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iM150104I3);
                        C35645f0.m144275o(strSubstring3, "substring(...)");
                        jM150733T = C36723h.m150662Y(jM150662Y, m150776v(Double.parseDouble(strSubstring3), durationUnitM150784f));
                    }
                    z15 = z12;
                    durationUnit = durationUnitM150784f;
                    length = i12;
                    c12 = '0';
                    c11 = ':';
                } else {
                    if (z15 || (i13 = i13 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z15 = true;
                }
            }
        } else {
            if (z11) {
                throw new IllegalArgumentException();
            }
            char c13 = '0';
            if (C36670g0.m149936s2(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jM150733T = aVar.m150745n();
            } else {
                boolean z16 = !z13;
                if (z13 && str.charAt(length2) == '(' && C36694s0.m150380W7(str) == ')') {
                    length2++;
                    int i15 = length - 1;
                    if (length2 == i15) {
                        throw new IllegalArgumentException("No components");
                    }
                    i11 = i15;
                    z16 = true;
                } else {
                    i11 = length;
                }
                boolean z17 = false;
                DurationUnit durationUnit2 = null;
                while (length2 < i11) {
                    if (z17 && z16) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i16 = length2;
                    while (i16 < str.length() && ((c13 <= (cCharAt2 = str.charAt(i16)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i16++;
                    }
                    C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring4 = str.substring(length2, i16);
                    C35645f0.m144275o(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i17 = length4;
                    while (i17 < str.length() && 'a' <= (cCharAt = str.charAt(i17)) && cCharAt < '{') {
                        i17++;
                    }
                    C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring5 = str.substring(length4, i17);
                    C35645f0.m144275o(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    DurationUnit durationUnitM150785g = C36728m.m150785g(strSubstring5);
                    if (durationUnit2 != null && durationUnit2.compareTo(durationUnitM150785g) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iM150104I32 = C36680l0.m150104I3(strSubstring4, '.', 0, false, 6, null);
                    if (iM150104I32 > 0) {
                        C35645f0.m144274n(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring6 = strSubstring4.substring(0, iM150104I32);
                        C35645f0.m144275o(strSubstring6, "substring(...)");
                        long jM150662Y2 = C36723h.m150662Y(jM150733T, m150778x(Long.parseLong(strSubstring6), durationUnitM150785g));
                        C35645f0.m144274n(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring7 = strSubstring4.substring(iM150104I32);
                        C35645f0.m144275o(strSubstring7, "substring(...)");
                        jM150733T = C36723h.m150662Y(jM150662Y2, m150776v(Double.parseDouble(strSubstring7), durationUnitM150785g));
                        if (length2 < i11) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                    } else {
                        jM150733T = C36723h.m150662Y(jM150733T, m150778x(Long.parseLong(strSubstring4), durationUnitM150785g));
                    }
                    durationUnit2 = durationUnitM150785g;
                    z17 = true;
                    c13 = '0';
                }
            }
        }
        return z14 ? C36723h.m150687n0(jM150733T) : jM150733T;
    }

    /* renamed from: s */
    public static final String m150773s(String str, int i11, InterfaceC39210l<? super Character, Boolean> interfaceC39210l) {
        int i12 = i11;
        while (i12 < str.length() && interfaceC39210l.invoke(Character.valueOf(str.charAt(i12))).booleanValue()) {
            i12++;
        }
        C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i11, i12);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: v */
    public static final long m150776v(double d11, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        double dM150779a = C36727l.m150779a(d11, unit, DurationUnit.NANOSECONDS);
        if (Double.isNaN(dM150779a)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jM165442M0 = C40659d.m165442M0(dM150779a);
        return (-4611686018426999999L > jM165442M0 || jM165442M0 >= 4611686018427000000L) ? m150765k(C40659d.m165442M0(C36727l.m150779a(d11, unit, DurationUnit.MILLISECONDS))) : m150766l(jM165442M0);
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: w */
    public static final long m150777w(int i11, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        return unit.compareTo(DurationUnit.SECONDS) <= 0 ? m150766l(C36727l.m150781c(i11, unit, DurationUnit.NANOSECONDS)) : m150778x(i11, unit);
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: x */
    public static final long m150778x(long j11, @NotNull DurationUnit unit) {
        C35645f0.m144276p(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jM150781c = C36727l.m150781c(f136627b, durationUnit, unit);
        return ((-jM150781c) > j11 || j11 > jM150781c) ? m150764j(C41577u.m168278K(C36727l.m150780b(j11, unit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : m150766l(C36727l.m150781c(j11, unit, durationUnit));
    }

    /* renamed from: n */
    public static final long m150768n(long j11) {
        return j11 * 1000000;
    }

    /* renamed from: o */
    public static final long m150769o(long j11) {
        return j11 / 1000000;
    }

    /* renamed from: q */
    public static final long m150771q(String str) {
        int i11;
        char cCharAt;
        int length = str.length();
        if (length > 0 && C36680l0.m150205m3("+-", str.charAt(0), false, 2, null)) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (length - i11 > 16) {
            int i12 = i11;
            while (true) {
                if (i11 < length) {
                    char cCharAt2 = str.charAt(i11);
                    if (cCharAt2 == '0') {
                        if (i12 == i11) {
                            i12++;
                        }
                    } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                        break;
                    }
                    i11++;
                } else if (length - i12 > 16) {
                    if (str.charAt(0) == '-') {
                        return Long.MIN_VALUE;
                    }
                    return Long.MAX_VALUE;
                }
            }
        }
        if (C36670g0.m149884J2(str, "+", false, 2, null) && length > 1 && '0' <= (cCharAt = str.charAt(1)) && cCharAt < ':') {
            return Long.parseLong(C36694s0.m150407d7(str, 1));
        }
        return Long.parseLong(str);
    }

    /* renamed from: r */
    public static final int m150772r(String str, int i11, InterfaceC39210l<? super Character, Boolean> interfaceC39210l) {
        while (i11 < str.length() && interfaceC39210l.invoke(Character.valueOf(str.charAt(i11))).booleanValue()) {
            i11++;
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: t */
    public static final long m150774t(double d11, long j11) {
        return C36723h.m150663Z(j11, d11);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: u */
    public static final long m150775u(int i11, long j11) {
        return C36723h.m150665a0(j11, i11);
    }

    /* renamed from: k */
    public static final long m150765k(long j11) {
        if (-4611686018426L <= j11 && j11 < 4611686018427L) {
            return m150766l(m150768n(j11));
        }
        return m150764j(C41577u.m168278K(j11, -4611686018427387903L, 4611686018427387903L));
    }

    /* renamed from: m */
    public static final long m150767m(long j11) {
        if (-4611686018426999999L <= j11 && j11 < 4611686018427000000L) {
            return m150766l(j11);
        }
        return m150764j(m150769o(j11));
    }
}
