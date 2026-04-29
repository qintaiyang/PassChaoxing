package kotlin.text;

import io.noties.markwon.ext.latex.C34207e;
import j50.InterfaceC35063f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStringNumberConversionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringNumberConversionsJVM.kt\nkotlin/text/StringsKt__StringNumberConversionsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,512:1\n267#1,7:513\n267#1,7:520\n267#1,7:527\n267#1,7:534\n1#2:541\n*S KotlinDebug\n*F\n+ 1 StringNumberConversionsJVM.kt\nkotlin/text/StringsKt__StringNumberConversionsJVMKt\n*L\n166#1:513,7\n173#1:520,7\n253#1:527,7\n264#1:534,7\n*E\n"})
/* renamed from: kotlin.text.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36666e0 extends C36664d0 {
    @InterfaceC35063f
    /* renamed from: E0 */
    public static final int m149805E0(String str, int i11, int i12, boolean z11, InterfaceC39210l<? super Character, Boolean> interfaceC39210l) {
        boolean z12;
        int i13 = i11;
        while (i13 <= i12 && interfaceC39210l.invoke(Character.valueOf(str.charAt(i13))).booleanValue()) {
            i13++;
        }
        boolean z13 = i11 != i13;
        if (i13 > i12) {
            if (z11) {
                return -1;
            }
            return i13;
        }
        if (str.charAt(i13) == '.') {
            int i14 = i13 + 1;
            int i15 = i14;
            while (i15 <= i12 && interfaceC39210l.invoke(Character.valueOf(str.charAt(i15))).booleanValue()) {
                i15++;
            }
            z12 = i14 != i15;
            i13 = i15;
        } else {
            z12 = false;
        }
        if (z13 || z12) {
            return i13;
        }
        if (z11) {
            return -1;
        }
        String str2 = i12 == i13 + 2 ? "NaN" : i12 == i13 + 7 ? "Infinity" : null;
        if (str2 != null && C36680l0.m150095F3(str, str2, i13, false) == i13) {
            return i12 + 1;
        }
        return -1;
    }

    /* renamed from: M0 */
    public static final <T> T m149813M0(String str, InterfaceC39210l<? super String, ? extends T> interfaceC39210l) {
        try {
            if (m149812L0(str)) {
                return interfaceC39210l.invoke(str);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @InterfaceC35063f
    /* renamed from: F0 */
    public static final int m149806F0(String str, int i11, int i12, InterfaceC39210l<? super Character, Boolean> interfaceC39210l) {
        while (i11 <= i12 && interfaceC39210l.invoke(Character.valueOf(str.charAt(i11))).booleanValue()) {
            i11++;
        }
        return i11;
    }

    @InterfaceC35063f
    /* renamed from: G0 */
    public static final int m149807G0(char c11) {
        return c11 | C34207e.f129636e;
    }

    @InterfaceC35063f
    /* renamed from: H0 */
    public static final int m149808H0(String str, int i11, int i12, InterfaceC39210l<? super Character, Boolean> interfaceC39210l) {
        while (i12 > i11 && interfaceC39210l.invoke(Character.valueOf(str.charAt(i12))).booleanValue()) {
            i12--;
        }
        return i12;
    }

    @InterfaceC35063f
    /* renamed from: I0 */
    public static final String m149809I0(int i11, int i12) {
        if (i12 == i11 + 2) {
            return "NaN";
        }
        if (i12 == i11 + 7) {
            return "Infinity";
        }
        return null;
    }

    @InterfaceC35063f
    /* renamed from: J0 */
    public static final boolean m149810J0(char c11) {
        return ((c11 + 65488) & 65535) < 10;
    }

    @InterfaceC35063f
    /* renamed from: K0 */
    public static final boolean m149811K0(char c11) {
        return (((c11 | C34207e.f129636e) + (-97)) & 65535) < 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m149812L0(String str) {
        boolean z11;
        boolean z12;
        int i11;
        boolean z13;
        int length = str.length() - 1;
        int i12 = 0;
        while (i12 <= length && str.charAt(i12) <= ' ') {
            i12++;
        }
        if (i12 > length) {
            return false;
        }
        while (length > i12 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i12) == '+' || str.charAt(i12) == '-') {
            i12++;
        }
        if (i12 > length) {
            return false;
        }
        if (str.charAt(i12) != '0') {
            z11 = true;
            z12 = false;
        } else {
            int i13 = i12 + 1;
            if (i13 > length) {
                return true;
            }
            if ((str.charAt(i13) | C34207e.f129636e) == 120) {
                int i14 = i12 + 2;
                int i15 = i14;
                while (true) {
                    if (i15 > length) {
                        z11 = true;
                        break;
                    }
                    z11 = true;
                    if (((str.charAt(i15) - '0') & 65535) >= 10 && (((r15 | C34207e.f129636e) - 97) & 65535) >= 6) {
                        break;
                    }
                    i15++;
                }
                boolean z14 = i14 != i15;
                if (i15 > length) {
                    i12 = -1;
                } else {
                    if (str.charAt(i15) == '.') {
                        int i16 = i15 + 1;
                        int i17 = i16;
                        while (i17 <= length) {
                            if (((str.charAt(i17) - '0') & 65535) >= 10 && (((r15 | C34207e.f129636e) - 97) & 65535) >= 6) {
                                break;
                            }
                            i17++;
                        }
                        z13 = i16 != i17;
                        i15 = i17;
                    } else {
                        z13 = false;
                    }
                    i12 = (z14 || z13) ? i15 : -1;
                }
                if (i12 == -1 || i12 > length) {
                    return false;
                }
                z12 = true;
            }
        }
        if (!z12) {
            int i18 = i12;
            while (i18 <= length && ((str.charAt(i18) - '0') & 65535) < 10) {
                i18++;
            }
            boolean z15 = i12 != i18;
            if (i18 > length) {
                i12 = i18;
            } else {
                if (str.charAt(i18) == '.') {
                    int i19 = i18 + 1;
                    i11 = i19;
                    while (i11 <= length && ((str.charAt(i11) - '0') & 65535) < 10) {
                        i11++;
                    }
                    boolean z16 = i19 != i11;
                    if (!z15 || z16) {
                        i12 = i11;
                    } else {
                        String str2 = length == i11 + 2 ? "NaN" : length == i11 + 7 ? "Infinity" : null;
                        i12 = (str2 != null && C36680l0.m150095F3(str, str2, i11, false) == i11) ? length + 1 : -1;
                    }
                } else {
                    i11 = i18;
                }
                if (z15) {
                    i12 = i11;
                }
            }
            if (i12 == -1) {
                return false;
            }
            if (i12 > length) {
                return z11;
            }
        }
        int i21 = i12 + 1;
        int iCharAt = str.charAt(i12) | C34207e.f129636e;
        if (iCharAt != (z12 ? 112 : 101)) {
            if (z12 || (!(iCharAt == 102 || iCharAt == 100) || i21 <= length)) {
                return false;
            }
            return z11;
        }
        if (i21 > length) {
            return false;
        }
        if ((str.charAt(i21) == '+' || str.charAt(i21) == '-') && (i21 = i12 + 2) > length) {
            return false;
        }
        while (i21 <= length && ((str.charAt(i21) - '0') & 65535) < 10) {
            i21++;
        }
        if (i21 > length) {
            return z11;
        }
        if (i21 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i21) | C34207e.f129636e;
        if (iCharAt2 == 102 || iCharAt2 == 100) {
            return z11;
        }
        return false;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: N0 */
    public static final BigDecimal m149814N0(String str) {
        C35645f0.m144276p(str, "<this>");
        return new BigDecimal(str);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: O0 */
    public static final BigDecimal m149815O0(String str, MathContext mathContext) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(mathContext, "mathContext");
        return new BigDecimal(str, mathContext);
    }

    @InterfaceC35332b1(version = "1.2")
    @Nullable
    /* renamed from: P0 */
    public static final BigDecimal m149816P0(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        try {
            if (m149812L0(str)) {
                return new BigDecimal(str);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.2")
    @Nullable
    /* renamed from: Q0 */
    public static final BigDecimal m149817Q0(@NotNull String str, @NotNull MathContext mathContext) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(mathContext, "mathContext");
        try {
            if (m149812L0(str)) {
                return new BigDecimal(str, mathContext);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: R0 */
    public static final BigInteger m149818R0(String str) {
        C35645f0.m144276p(str, "<this>");
        return new BigInteger(str);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: S0 */
    public static final BigInteger m149819S0(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        return new BigInteger(str, C36661c.m149711a(i11));
    }

    @InterfaceC35332b1(version = "1.2")
    @Nullable
    /* renamed from: T0 */
    public static final BigInteger m149820T0(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m149821U0(str, 10);
    }

    @InterfaceC35332b1(version = "1.2")
    @Nullable
    /* renamed from: U0 */
    public static final BigInteger m149821U0(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        C36661c.m149711a(i11);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (length != 1) {
            for (int i12 = str.charAt(0) == '-' ? 1 : 0; i12 < length; i12++) {
                if (C36661c.m149712b(str.charAt(i12), i11) < 0) {
                    return null;
                }
            }
        } else if (C36661c.m149712b(str.charAt(0), i11) < 0) {
            return null;
        }
        return new BigInteger(str, C36661c.m149711a(i11));
    }

    @InterfaceC35063f
    /* renamed from: W0 */
    public static final byte m149823W0(String str) {
        C35645f0.m144276p(str, "<this>");
        return Byte.parseByte(str);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: X0 */
    public static final byte m149824X0(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        return Byte.parseByte(str, C36661c.m149711a(i11));
    }

    @InterfaceC35063f
    /* renamed from: Y0 */
    public static final double m149825Y0(String str) {
        C35645f0.m144276p(str, "<this>");
        return Double.parseDouble(str);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: Z0 */
    public static final Double m149826Z0(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        try {
            if (m149812L0(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @InterfaceC35063f
    /* renamed from: a1 */
    public static final float m149827a1(String str) {
        C35645f0.m144276p(str, "<this>");
        return Float.parseFloat(str);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: b1 */
    public static final Float m149828b1(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        try {
            if (m149812L0(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @InterfaceC35063f
    /* renamed from: c1 */
    public static final int m149829c1(String str) {
        C35645f0.m144276p(str, "<this>");
        return Integer.parseInt(str);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: d1 */
    public static final int m149830d1(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        return Integer.parseInt(str, C36661c.m149711a(i11));
    }

    @InterfaceC35063f
    /* renamed from: e1 */
    public static final long m149831e1(String str) {
        C35645f0.m144276p(str, "<this>");
        return Long.parseLong(str);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: f1 */
    public static final long m149832f1(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        return Long.parseLong(str, C36661c.m149711a(i11));
    }

    @InterfaceC35063f
    /* renamed from: g1 */
    public static final short m149833g1(String str) {
        C35645f0.m144276p(str, "<this>");
        return Short.parseShort(str);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: h1 */
    public static final short m149834h1(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        return Short.parseShort(str, C36661c.m149711a(i11));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: V0 */
    public static final boolean m149822V0(String str) {
        return Boolean.parseBoolean(str);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: i1 */
    public static final String m149835i1(byte b11, int i11) {
        String string = Integer.toString(b11, C36661c.m149711a(i11));
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: j1 */
    public static final String m149836j1(int i11, int i12) {
        String string = Integer.toString(i11, C36661c.m149711a(i12));
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: k1 */
    public static final String m149837k1(long j11, int i11) {
        String string = Long.toString(j11, C36661c.m149711a(i11));
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: l1 */
    public static final String m149838l1(short s11, int i11) {
        String string = Integer.toString(s11, C36661c.m149711a(i11));
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }
}
