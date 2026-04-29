package kotlin.text;

import j50.InterfaceC35063f;
import j50.InterfaceC35066i;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36765z0;
import kotlin.collections.AbstractC35368d;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStringsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,814:1\n1179#2,2:815\n1#3:817\n*S KotlinDebug\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n*L\n73#1:815,2\n*E\n"})
/* renamed from: kotlin.text.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36670g0 extends C36668f0 {
    @InterfaceC35063f
    /* renamed from: A1 */
    public static final String m149865A1(byte[] bytes, Charset charset) {
        C35645f0.m144276p(bytes, "bytes");
        C35645f0.m144276p(charset, "charset");
        return new String(bytes, charset);
    }

    @NotNull
    /* renamed from: A2 */
    public static final String m149866A2(@NotNull String str, char c11, char c12, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        int iM150104I3 = C36680l0.m150104I3(str, c11, 0, z11, 2, null);
        return iM150104I3 < 0 ? str : C36680l0.m150171d5(str, iM150104I3, iM150104I3 + 1, String.valueOf(c12)).toString();
    }

    @InterfaceC35063f
    /* renamed from: B1 */
    public static final String m149867B1(char[] chars) {
        C35645f0.m144276p(chars, "chars");
        return new String(chars);
    }

    @NotNull
    /* renamed from: B2 */
    public static final String m149868B2(@NotNull String str, @NotNull String oldValue, @NotNull String newValue, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(oldValue, "oldValue");
        C35645f0.m144276p(newValue, "newValue");
        int iM150107J3 = C36680l0.m150107J3(str, oldValue, 0, z11, 2, null);
        return iM150107J3 < 0 ? str : C36680l0.m150171d5(str, iM150107J3, oldValue.length() + iM150107J3, newValue).toString();
    }

    @InterfaceC35063f
    /* renamed from: C1 */
    public static final String m149869C1(char[] chars, int i11, int i12) {
        C35645f0.m144276p(chars, "chars");
        return new String(chars, i11, i12);
    }

    /* renamed from: C2 */
    public static /* synthetic */ String m149870C2(String str, char c11, char c12, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return m149866A2(str, c11, c12, z11);
    }

    @InterfaceC35063f
    /* renamed from: D1 */
    public static final String m149871D1(int[] codePoints, int i11, int i12) {
        C35645f0.m144276p(codePoints, "codePoints");
        return new String(codePoints, i11, i12);
    }

    /* renamed from: D2 */
    public static /* synthetic */ String m149872D2(String str, String str2, String str3, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return m149868B2(str, str2, str3, z11);
    }

    @InterfaceC35700o(message = "Use replaceFirstChar instead.", replaceWith = @InterfaceC36765z0(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }", imports = {"java.util.Locale"}))
    @InterfaceC35703p(warningSince = "1.5")
    @NotNull
    /* renamed from: E1 */
    public static final String m149873E1(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        Locale locale = Locale.getDefault();
        C35645f0.m144275o(locale, "getDefault(...)");
        return m149875F1(str, locale);
    }

    @NotNull
    /* renamed from: E2 */
    public static final List<String> m149874E2(@NotNull CharSequence charSequence, @NotNull Pattern regex, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        C36680l0.m150187h5(i11);
        if (i11 == 0) {
            i11 = -1;
        }
        String[] strArrSplit = regex.split(charSequence, i11);
        C35645f0.m144275o(strArrSplit, "split(...)");
        return C35407q.m143078t(strArrSplit);
    }

    @NotNull
    @InterfaceC35066i
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35700o(message = "Use replaceFirstChar instead.", replaceWith = @InterfaceC36765z0(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: F1 */
    public static final String m149875F1(@NotNull String str, @NotNull Locale locale) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(locale, "locale");
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb2.append(titleCase);
        } else {
            String strSubstring = str.substring(0, 1);
            C35645f0.m144275o(strSubstring, "substring(...)");
            C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strSubstring.toUpperCase(locale);
            C35645f0.m144275o(upperCase, "toUpperCase(...)");
            sb2.append(upperCase);
        }
        String strSubstring2 = str.substring(1);
        C35645f0.m144275o(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        return sb2.toString();
    }

    /* renamed from: F2 */
    public static /* synthetic */ List m149876F2(CharSequence charSequence, Pattern pattern, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m149874E2(charSequence, pattern, i11);
    }

    @InterfaceC35063f
    /* renamed from: G1 */
    public static final int m149877G1(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        return str.codePointAt(i11);
    }

    /* renamed from: G2 */
    public static boolean m149878G2(@NotNull String str, @NotNull String prefix, int i11, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        return !z11 ? str.startsWith(prefix, i11) : m149936s2(str, i11, prefix, 0, prefix.length(), z11);
    }

    @InterfaceC35063f
    /* renamed from: H1 */
    public static final int m149879H1(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        return str.codePointBefore(i11);
    }

    /* renamed from: H2 */
    public static boolean m149880H2(@NotNull String str, @NotNull String prefix, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        return !z11 ? str.startsWith(prefix) : m149936s2(str, 0, prefix, 0, prefix.length(), z11);
    }

    @InterfaceC35063f
    /* renamed from: I1 */
    public static final int m149881I1(String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        return str.codePointCount(i11, i12);
    }

    /* renamed from: I2 */
    public static /* synthetic */ boolean m149882I2(String str, String str2, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m149878G2(str, str2, i11, z11);
    }

    /* renamed from: J1 */
    public static final int m149883J1(@NotNull String str, @NotNull String other, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(other, "other");
        return z11 ? str.compareToIgnoreCase(other) : str.compareTo(other);
    }

    /* renamed from: J2 */
    public static /* synthetic */ boolean m149884J2(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m149880H2(str, str2, z11);
    }

    /* renamed from: K1 */
    public static /* synthetic */ int m149885K1(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m149883J1(str, str2, z11);
    }

    @InterfaceC35063f
    /* renamed from: K2 */
    public static final String m149886K2(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        String strSubstring = str.substring(i11);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: L1 */
    public static String m149887L1(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return new String(cArr);
    }

    @InterfaceC35063f
    /* renamed from: L2 */
    public static final String m149888L2(String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        String strSubstring = str.substring(i11, i12);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: M1 */
    public static String m149889M1(@NotNull char[] cArr, int i11, int i12) {
        C35645f0.m144276p(cArr, "<this>");
        AbstractC35368d.Companion.m142475a(i11, i12, cArr.length);
        return new String(cArr, i11, i12 - i11);
    }

    @InterfaceC35063f
    /* renamed from: M2 */
    public static final byte[] m149890M2(String str, Charset charset) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C35645f0.m144275o(bytes, "getBytes(...)");
        return bytes;
    }

    /* renamed from: N1 */
    public static /* synthetic */ String m149891N1(char[] cArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = cArr.length;
        }
        return m149889M1(cArr, i11, i12);
    }

    /* renamed from: N2 */
    public static /* synthetic */ byte[] m149892N2(String str, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C35645f0.m144275o(bytes, "getBytes(...)");
        return bytes;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: O1 */
    public static final boolean m149893O1(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        return (!(charSequence instanceof String) || charSequence2 == null) ? C36680l0.m150217p3(charSequence, charSequence2) : ((String) charSequence).contentEquals(charSequence2);
    }

    @InterfaceC35063f
    /* renamed from: O2 */
    public static final char[] m149894O2(String str) {
        C35645f0.m144276p(str, "<this>");
        char[] charArray = str.toCharArray();
        C35645f0.m144275o(charArray, "toCharArray(...)");
        return charArray;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: P1 */
    public static final boolean m149895P1(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, boolean z11) {
        return z11 ? C36680l0.m150213o3(charSequence, charSequence2) : m149893O1(charSequence, charSequence2);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: P2 */
    public static final char[] m149896P2(@NotNull String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        AbstractC35368d.Companion.m142475a(i11, i12, str.length());
        char[] cArr = new char[i12 - i11];
        str.getChars(i11, i12, cArr, 0);
        return cArr;
    }

    @InterfaceC35063f
    /* renamed from: Q1 */
    public static final boolean m149897Q1(String str, CharSequence charSequence) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(charSequence, "charSequence");
        return str.contentEquals(charSequence);
    }

    @InterfaceC35063f
    /* renamed from: Q2 */
    public static final char[] m149898Q2(String str, char[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(destination, "destination");
        str.getChars(i12, i13, destination, i11);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: R1 */
    public static final boolean m149899R1(String str, StringBuffer stringBuilder) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(stringBuilder, "stringBuilder");
        return str.contentEquals(stringBuilder);
    }

    /* renamed from: R2 */
    public static /* synthetic */ char[] m149900R2(String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        return m149896P2(str, i11, i12);
    }

    @InterfaceC35700o(message = "Use replaceFirstChar instead.", replaceWith = @InterfaceC36765z0(expression = "replaceFirstChar { it.lowercase(Locale.getDefault()) }", imports = {"java.util.Locale"}))
    @InterfaceC35703p(warningSince = "1.5")
    @NotNull
    /* renamed from: S1 */
    public static String m149901S1(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        if (str.length() <= 0 || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        C35645f0.m144275o(strSubstring, "substring(...)");
        Locale locale = Locale.getDefault();
        C35645f0.m144275o(locale, "getDefault(...)");
        C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        C35645f0.m144275o(lowerCase, "toLowerCase(...)");
        sb2.append(lowerCase);
        String strSubstring2 = str.substring(1);
        C35645f0.m144275o(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        return sb2.toString();
    }

    /* renamed from: S2 */
    public static /* synthetic */ char[] m149902S2(String str, char[] destination, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = str.length();
        }
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(destination, "destination");
        str.getChars(i12, i13, destination, i11);
        return destination;
    }

    @NotNull
    @InterfaceC35066i
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35700o(message = "Use replaceFirstChar instead.", replaceWith = @InterfaceC36765z0(expression = "replaceFirstChar { it.lowercase(locale) }", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: T1 */
    public static final String m149903T1(@NotNull String str, @NotNull Locale locale) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(locale, "locale");
        if (str.length() <= 0 || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        C35645f0.m144275o(strSubstring, "substring(...)");
        C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        C35645f0.m144275o(lowerCase, "toLowerCase(...)");
        sb2.append(lowerCase);
        String strSubstring2 = str.substring(1);
        C35645f0.m144275o(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        return sb2.toString();
    }

    @InterfaceC35700o(message = "Use lowercase() instead.", replaceWith = @InterfaceC36765z0(expression = "lowercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: T2 */
    public static final String m149904T2(String str) {
        C35645f0.m144276p(str, "<this>");
        String lowerCase = str.toLowerCase();
        C35645f0.m144275o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: U1 */
    public static String m149905U1(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return new String(bArr, C36665e.f136435b);
    }

    @InterfaceC35700o(message = "Use lowercase() instead.", replaceWith = @InterfaceC36765z0(expression = "lowercase(locale)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: U2 */
    public static final String m149906U2(String str, Locale locale) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(locale, "locale");
        String lowerCase = str.toLowerCase(locale);
        C35645f0.m144275o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: V1 */
    public static final String m149907V1(@NotNull byte[] bArr, int i11, int i12, boolean z11) {
        C35645f0.m144276p(bArr, "<this>");
        AbstractC35368d.Companion.m142475a(i11, i12, bArr.length);
        if (!z11) {
            return new String(bArr, i11, i12 - i11, C36665e.f136435b);
        }
        CharsetDecoder charsetDecoderNewDecoder = C36665e.f136435b.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i11, i12 - i11)).toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35063f
    /* renamed from: V2 */
    public static final Pattern m149908V2(String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        Pattern patternCompile = Pattern.compile(str, i11);
        C35645f0.m144275o(patternCompile, "compile(...)");
        return patternCompile;
    }

    /* renamed from: W1 */
    public static /* synthetic */ String m149909W1(byte[] bArr, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = bArr.length;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m149907V1(bArr, i11, i12, z11);
    }

    /* renamed from: W2 */
    public static /* synthetic */ Pattern m149910W2(String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        C35645f0.m144276p(str, "<this>");
        Pattern patternCompile = Pattern.compile(str, i11);
        C35645f0.m144275o(patternCompile, "compile(...)");
        return patternCompile;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: X1 */
    public static final byte[] m149911X1(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        byte[] bytes = str.getBytes(C36665e.f136435b);
        C35645f0.m144275o(bytes, "getBytes(...)");
        return bytes;
    }

    @InterfaceC35700o(message = "Use uppercase() instead.", replaceWith = @InterfaceC36765z0(expression = "uppercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: X2 */
    public static final String m149912X2(String str) {
        C35645f0.m144276p(str, "<this>");
        String upperCase = str.toUpperCase();
        C35645f0.m144275o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: Y1 */
    public static final byte[] m149913Y1(@NotNull String str, int i11, int i12, boolean z11) throws CharacterCodingException {
        C35645f0.m144276p(str, "<this>");
        AbstractC35368d.Companion.m142475a(i11, i12, str.length());
        if (!z11) {
            String strSubstring = str.substring(i11, i12);
            C35645f0.m144275o(strSubstring, "substring(...)");
            Charset charset = C36665e.f136435b;
            C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = strSubstring.getBytes(charset);
            C35645f0.m144275o(bytes, "getBytes(...)");
            return bytes;
        }
        CharsetEncoder charsetEncoderNewEncoder = C36665e.f136435b.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, i11, i12));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            C35645f0.m144273m(bArrArray);
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                C35645f0.m144273m(bArrArray2);
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    @InterfaceC35700o(message = "Use uppercase() instead.", replaceWith = @InterfaceC36765z0(expression = "uppercase(locale)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.5")
    @InterfaceC35063f
    /* renamed from: Y2 */
    public static final String m149914Y2(String str, Locale locale) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(locale, "locale");
        String upperCase = str.toUpperCase(locale);
        C35645f0.m144275o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* renamed from: Z1 */
    public static /* synthetic */ byte[] m149915Z1(String str, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m149913Y1(str, i11, i12, z11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: Z2 */
    public static final String m149916Z2(String str) {
        C35645f0.m144276p(str, "<this>");
        String upperCase = str.toUpperCase(Locale.ROOT);
        C35645f0.m144275o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* renamed from: a2 */
    public static boolean m149917a2(@NotNull String str, @NotNull String suffix, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(suffix, "suffix");
        return !z11 ? str.endsWith(suffix) : m149936s2(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: a3 */
    public static final String m149918a3(String str, Locale locale) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(locale, "locale");
        String upperCase = str.toUpperCase(locale);
        C35645f0.m144275o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* renamed from: b2 */
    public static /* synthetic */ boolean m149919b2(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m149917a2(str, str2, z11);
    }

    /* renamed from: c2 */
    public static boolean m149920c2(@Nullable String str, @Nullable String str2, boolean z11) {
        return str == null ? str2 == null : !z11 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* renamed from: d2 */
    public static /* synthetic */ boolean m149921d2(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m149920c2(str, str2, z11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: e2 */
    public static final String m149922e2(String str, Locale locale, Object... args) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(args, "args");
        String str2 = String.format(locale, str, Arrays.copyOf(args, args.length));
        C35645f0.m144275o(str2, "format(...)");
        return str2;
    }

    @InterfaceC35063f
    /* renamed from: f2 */
    public static final String m149923f2(String str, Object... args) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(args, "args");
        String str2 = String.format(str, Arrays.copyOf(args, args.length));
        C35645f0.m144275o(str2, "format(...)");
        return str2;
    }

    @InterfaceC35063f
    /* renamed from: g2 */
    public static final String m149924g2(C35677v0 c35677v0, String format, Object... args) {
        C35645f0.m144276p(c35677v0, "<this>");
        C35645f0.m144276p(format, "format");
        C35645f0.m144276p(args, "args");
        String str = String.format(format, Arrays.copyOf(args, args.length));
        C35645f0.m144275o(str, "format(...)");
        return str;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: h2 */
    public static final String m149925h2(C35677v0 c35677v0, Locale locale, String format, Object... args) {
        C35645f0.m144276p(c35677v0, "<this>");
        C35645f0.m144276p(format, "format");
        C35645f0.m144276p(args, "args");
        String str = String.format(locale, format, Arrays.copyOf(args, args.length));
        C35645f0.m144275o(str, "format(...)");
        return str;
    }

    @NotNull
    /* renamed from: i2 */
    public static Comparator<String> m149926i2(@NotNull C35677v0 c35677v0) {
        C35645f0.m144276p(c35677v0, "<this>");
        Comparator<String> CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        C35645f0.m144275o(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    @InterfaceC35063f
    /* renamed from: j2 */
    public static final String m149927j2(String str) {
        C35645f0.m144276p(str, "<this>");
        String strIntern = str.intern();
        C35645f0.m144275o(strIntern, "intern(...)");
        return strIntern;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: k2 */
    public static final String m149928k2(String str) {
        C35645f0.m144276p(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C35645f0.m144275o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: l2 */
    public static final String m149929l2(String str, Locale locale) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(locale, "locale");
        String lowerCase = str.toLowerCase(locale);
        C35645f0.m144275o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC35063f
    /* renamed from: m2 */
    public static final int m149930m2(String str, char c11, int i11) {
        C35645f0.m144276p(str, "<this>");
        return str.indexOf(c11, i11);
    }

    @InterfaceC35063f
    /* renamed from: n2 */
    public static final int m149931n2(String str, String str2, int i11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(str2, "str");
        return str.indexOf(str2, i11);
    }

    @InterfaceC35063f
    /* renamed from: o2 */
    public static final int m149932o2(String str, char c11, int i11) {
        C35645f0.m144276p(str, "<this>");
        return str.lastIndexOf(c11, i11);
    }

    @InterfaceC35063f
    /* renamed from: p2 */
    public static final int m149933p2(String str, String str2, int i11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(str2, "str");
        return str.lastIndexOf(str2, i11);
    }

    @InterfaceC35063f
    /* renamed from: q2 */
    public static final int m149934q2(String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        return str.offsetByCodePoints(i11, i12);
    }

    /* renamed from: r2 */
    public static final boolean m149935r2(@NotNull CharSequence charSequence, int i11, @NotNull CharSequence other, int i12, int i13, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(other, "other");
        return ((charSequence instanceof String) && (other instanceof String)) ? m149936s2((String) charSequence, i11, (String) other, i12, i13, z11) : C36680l0.m150240v4(charSequence, i11, other, i12, i13, z11);
    }

    /* renamed from: s2 */
    public static boolean m149936s2(@NotNull String str, int i11, @NotNull String other, int i12, int i13, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(other, "other");
        return !z11 ? str.regionMatches(i11, other, i12, i13) : str.regionMatches(z11, i11, other, i12, i13);
    }

    @InterfaceC35063f
    /* renamed from: v1 */
    public static final String m149939v1(StringBuffer stringBuffer) {
        C35645f0.m144276p(stringBuffer, "stringBuffer");
        return new String(stringBuffer);
    }

    @NotNull
    /* renamed from: v2 */
    public static String m149940v2(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i11 + '.').toString());
        }
        if (i11 == 0) {
            return "";
        }
        int i12 = 1;
        if (i11 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                cArr[i13] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i11);
        if (1 <= i11) {
            while (true) {
                sb2.append(charSequence);
                if (i12 == i11) {
                    break;
                }
                i12++;
            }
        }
        String string = sb2.toString();
        C35645f0.m144273m(string);
        return string;
    }

    @InterfaceC35063f
    /* renamed from: w1 */
    public static final String m149941w1(StringBuilder stringBuilder) {
        C35645f0.m144276p(stringBuilder, "stringBuilder");
        return new String(stringBuilder);
    }

    @NotNull
    /* renamed from: w2 */
    public static final String m149942w2(@NotNull String str, char c11, char c12, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        if (!z11) {
            String strReplace = str.replace(c11, c12);
            C35645f0.m144275o(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (C36663d.m149784J(cCharAt, c11, z11)) {
                cCharAt = c12;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    @InterfaceC35063f
    /* renamed from: x1 */
    public static final String m149943x1(byte[] bytes) {
        C35645f0.m144276p(bytes, "bytes");
        return new String(bytes, C36665e.f136435b);
    }

    @NotNull
    /* renamed from: x2 */
    public static final String m149944x2(@NotNull String str, @NotNull String oldValue, @NotNull String newValue, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(oldValue, "oldValue");
        C35645f0.m144276p(newValue, "newValue");
        int i11 = 0;
        int iM150095F3 = C36680l0.m150095F3(str, oldValue, 0, z11);
        if (iM150095F3 < 0) {
            return str;
        }
        int length = oldValue.length();
        int iM168385u = C41577u.m168385u(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i11, iM150095F3);
            sb2.append(newValue);
            i11 = iM150095F3 + length;
            if (iM150095F3 >= str.length()) {
                break;
            }
            iM150095F3 = C36680l0.m150095F3(str, oldValue, iM150095F3 + iM168385u, z11);
        } while (iM150095F3 > 0);
        sb2.append((CharSequence) str, i11, str.length());
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35063f
    /* renamed from: y1 */
    public static final String m149945y1(byte[] bytes, int i11, int i12) {
        C35645f0.m144276p(bytes, "bytes");
        return new String(bytes, i11, i12, C36665e.f136435b);
    }

    /* renamed from: y2 */
    public static /* synthetic */ String m149946y2(String str, char c11, char c12, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return m149942w2(str, c11, c12, z11);
    }

    @InterfaceC35063f
    /* renamed from: z1 */
    public static final String m149947z1(byte[] bytes, int i11, int i12, Charset charset) {
        C35645f0.m144276p(bytes, "bytes");
        C35645f0.m144276p(charset, "charset");
        return new String(bytes, i11, i12, charset);
    }

    /* renamed from: z2 */
    public static /* synthetic */ String m149948z2(String str, String str2, String str3, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return m149944x2(str, str2, str3, z11);
    }
}
