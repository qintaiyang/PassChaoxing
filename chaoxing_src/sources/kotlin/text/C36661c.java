package kotlin.text;

import j50.InterfaceC35063f;
import java.util.Locale;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36762y0;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36661c {
    @InterfaceC36762y0
    /* renamed from: a */
    public static int m149711a(int i11) {
        if (2 <= i11 && i11 < 37) {
            return i11;
        }
        throw new IllegalArgumentException("radix " + i11 + " was not in valid range " + new C41568l(2, 36));
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: B */
    public static final String m149709B(char c11, @NotNull Locale locale) {
        C35645f0.m144276p(locale, "locale");
        String strValueOf = String.valueOf(c11);
        C35645f0.m144274n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        C35645f0.m144275o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @NotNull
    /* renamed from: c */
    public static final CharCategory m149713c(char c11) {
        return CharCategory.Companion.m149693a(Character.getType(c11));
    }

    @NotNull
    /* renamed from: d */
    public static final CharDirectionality m149714d(char c11) {
        return CharDirectionality.Companion.m149696b(Character.getDirectionality(c11));
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: t */
    public static final String m149730t(char c11, @NotNull Locale locale) {
        C35645f0.m144276p(locale, "locale");
        String strValueOf = String.valueOf(c11);
        C35645f0.m144274n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(locale);
        C35645f0.m144275o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: v */
    public static final String m149732v(char c11, @NotNull Locale locale) {
        C35645f0.m144276p(locale, "locale");
        String strM149709B = m149709B(c11, locale);
        if (strM149709B.length() <= 1) {
            String strValueOf = String.valueOf(c11);
            C35645f0.m144274n(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            C35645f0.m144275o(upperCase, "toUpperCase(...)");
            if (C35645f0.m144267g(strM149709B, upperCase)) {
                return String.valueOf(Character.toTitleCase(c11));
            }
        } else if (c11 != 329) {
            char cCharAt = strM149709B.charAt(0);
            C35645f0.m144274n(strM149709B, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strM149709B.substring(1);
            C35645f0.m144275o(strSubstring, "substring(...)");
            C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            C35645f0.m144275o(lowerCase, "toLowerCase(...)");
            return cCharAt + lowerCase;
        }
        return strM149709B;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: A */
    public static final String m149708A(char c11) {
        String strValueOf = String.valueOf(c11);
        C35645f0.m144274n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        C35645f0.m144275o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: C */
    public static final char m149710C(char c11) {
        return Character.toUpperCase(c11);
    }

    /* renamed from: b */
    public static final int m149712b(char c11, int i11) {
        return Character.digit((int) c11, i11);
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final boolean m149715e(char c11) {
        return Character.isDefined(c11);
    }

    @InterfaceC35063f
    /* renamed from: f */
    public static final boolean m149716f(char c11) {
        return Character.isDigit(c11);
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final boolean m149717g(char c11) {
        return Character.isHighSurrogate(c11);
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final boolean m149718h(char c11) {
        return Character.isISOControl(c11);
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final boolean m149719i(char c11) {
        return Character.isIdentifierIgnorable(c11);
    }

    @InterfaceC35063f
    /* renamed from: j */
    public static final boolean m149720j(char c11) {
        return Character.isJavaIdentifierPart(c11);
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final boolean m149721k(char c11) {
        return Character.isJavaIdentifierStart(c11);
    }

    @InterfaceC35063f
    /* renamed from: l */
    public static final boolean m149722l(char c11) {
        return Character.isLetter(c11);
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final boolean m149723m(char c11) {
        return Character.isLetterOrDigit(c11);
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final boolean m149724n(char c11) {
        return Character.isLowSurrogate(c11);
    }

    @InterfaceC35063f
    /* renamed from: o */
    public static final boolean m149725o(char c11) {
        return Character.isLowerCase(c11);
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final boolean m149726p(char c11) {
        return Character.isTitleCase(c11);
    }

    @InterfaceC35063f
    /* renamed from: q */
    public static final boolean m149727q(char c11) {
        return Character.isUpperCase(c11);
    }

    /* renamed from: r */
    public static boolean m149728r(char c11) {
        if (!Character.isWhitespace(c11) && !Character.isSpaceChar(c11)) {
            return false;
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: s */
    public static final String m149729s(char c11) {
        String strValueOf = String.valueOf(c11);
        C35645f0.m144274n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
        C35645f0.m144275o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: u */
    public static final char m149731u(char c11) {
        return Character.toLowerCase(c11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: w */
    public static final char m149733w(char c11) {
        return Character.toTitleCase(c11);
    }

    @InterfaceC35700o(message = "Use lowercaseChar() instead.", replaceWith = @InterfaceC36765z0(expression = "lowercaseChar()", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: x */
    public static final char m149734x(char c11) {
        return Character.toLowerCase(c11);
    }

    @InterfaceC35700o(message = "Use titlecaseChar() instead.", replaceWith = @InterfaceC36765z0(expression = "titlecaseChar()", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: y */
    public static final char m149735y(char c11) {
        return Character.toTitleCase(c11);
    }

    @InterfaceC35700o(message = "Use uppercaseChar() instead.", replaceWith = @InterfaceC36765z0(expression = "uppercaseChar()", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: z */
    public static final char m149736z(char c11) {
        return Character.toUpperCase(c11);
    }
}
