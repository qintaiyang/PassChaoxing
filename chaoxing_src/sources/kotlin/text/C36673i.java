package kotlin.text;

import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;
import kotlin.C35467d2;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.KotlinNothingValueException;
import kotlin.collections.AbstractC35368d;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36675j;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nHexExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,1237:1\n1186#1,7:1239\n1186#1,7:1246\n1186#1,7:1253\n1186#1,7:1260\n1186#1,7:1267\n1186#1,7:1274\n1186#1,7:1281\n1186#1,7:1288\n1197#1,5:1295\n1197#1,5:1300\n1186#1,7:1305\n1186#1,7:1312\n1197#1,5:1319\n1206#1,5:1324\n1#2:1238\n1188#3,3:1329\n1188#3,3:1332\n1188#3,3:1335\n1188#3,3:1338\n*S KotlinDebug\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n450#1:1239,7\n482#1:1246,7\n486#1:1253,7\n489#1:1260,7\n529#1:1267,7\n532#1:1274,7\n537#1:1281,7\n542#1:1288,7\n549#1:1295,5\n550#1:1300,5\n1141#1:1305,7\n1143#1:1312,7\n1171#1:1319,5\n1179#1:1324,5\n42#1:1329,3\n43#1:1332,3\n54#1:1335,3\n55#1:1338,3\n*E\n"})
/* renamed from: kotlin.text.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36673i {

    /* renamed from: a */
    @NotNull
    public static final String f136455a = "0123456789abcdef";

    /* renamed from: b */
    @NotNull
    public static final String f136456b = "0123456789ABCDEF";

    /* renamed from: c */
    @NotNull
    public static final int[] f136457c;

    /* renamed from: d */
    @NotNull
    public static final int[] f136458d;

    /* renamed from: e */
    @NotNull
    public static final int[] f136459e;

    /* renamed from: f */
    @NotNull
    public static final long[] f136460f;

    /* renamed from: J */
    public static final short m149958J(String str, int i11, int i12, C36675j c36675j) {
        return (short) m149952D(str, i11, i12, c36675j, 4);
    }

    /* renamed from: P */
    public static final int m149964P(String str, int i11, int i12) {
        int i13;
        int i14 = 0;
        while (i11 < i12) {
            int i15 = i14 << 4;
            char cCharAt = str.charAt(i11);
            if ((cCharAt >>> '\b') != 0 || (i13 = f136459e[cCharAt]) < 0) {
                m149967S(str, i11);
                throw new KotlinNothingValueException();
            }
            i14 = i15 | i13;
            i11++;
        }
        return i14;
    }

    /* renamed from: n */
    public static final byte m150001n(String str, int i11, int i12, C36675j c36675j) {
        return (byte) m149952D(str, i11, i12, c36675j, 2);
    }

    static {
        int[] iArr = new int[256];
        int i11 = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            iArr[i12] = f136455a.charAt(i12 & 15) | (f136455a.charAt(i12 >> 4) << '\b');
        }
        f136457c = iArr;
        int[] iArr2 = new int[256];
        for (int i13 = 0; i13 < 256; i13++) {
            iArr2[i13] = "0123456789ABCDEF".charAt(i13 & 15) | ("0123456789ABCDEF".charAt(i13 >> 4) << '\b');
        }
        f136458d = iArr2;
        int[] iArr3 = new int[256];
        for (int i14 = 0; i14 < 256; i14++) {
            iArr3[i14] = -1;
        }
        int i15 = 0;
        int i16 = 0;
        while (i15 < f136455a.length()) {
            iArr3[f136455a.charAt(i15)] = i16;
            i15++;
            i16++;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i17)] = i18;
            i17++;
            i18++;
        }
        f136459e = iArr3;
        long[] jArr = new long[256];
        for (int i19 = 0; i19 < 256; i19++) {
            jArr[i19] = -1;
        }
        int i21 = 0;
        int i22 = 0;
        while (i21 < f136455a.length()) {
            jArr[f136455a.charAt(i21)] = i22;
            i21++;
            i22++;
        }
        int i23 = 0;
        while (i11 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i11)] = i23;
            i11++;
            i23++;
        }
        f136460f = jArr;
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: A */
    public static final int m149949A(@NotNull String str, @NotNull C36675j format) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(format, "format");
        return m150015z(str, 0, str.length(), format);
    }

    /* renamed from: B */
    public static /* synthetic */ int m149950B(String str, int i11, int i12, C36675j c36675j, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        if ((i13 & 4) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m150015z(str, i11, i12, c36675j);
    }

    /* renamed from: C */
    public static /* synthetic */ int m149951C(String str, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149949A(str, c36675j);
    }

    /* renamed from: D */
    public static final int m149952D(String str, int i11, int i12, C36675j c36675j, int i13) {
        AbstractC35368d.Companion.m142475a(i11, i12, str.length());
        C36675j.d dVarM150019d = c36675j.m150019d();
        if (dVarM150019d.m150063i()) {
            m149983e(str, i11, i12, i13);
            return m149964P(str, i11, i12);
        }
        String strM150060f = dVarM150019d.m150060f();
        String strM150062h = dVarM150019d.m150062h();
        m149985f(str, i11, i12, strM150060f, strM150062h, dVarM150019d.m150058c(), i13);
        return m149964P(str, i11 + strM150060f.length(), i12 - strM150062h.length());
    }

    /* renamed from: E */
    public static final long m149953E(@NotNull String str, int i11, int i12, @NotNull C36675j format) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(format, "format");
        return m149957I(str, i11, i12, format, 16);
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: F */
    public static final long m149954F(@NotNull String str, @NotNull C36675j format) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(format, "format");
        return m149953E(str, 0, str.length(), format);
    }

    /* renamed from: G */
    public static /* synthetic */ long m149955G(String str, int i11, int i12, C36675j c36675j, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        if ((i13 & 4) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149953E(str, i11, i12, c36675j);
    }

    /* renamed from: H */
    public static /* synthetic */ long m149956H(String str, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149954F(str, c36675j);
    }

    /* renamed from: I */
    public static final long m149957I(String str, int i11, int i12, C36675j c36675j, int i13) {
        AbstractC35368d.Companion.m142475a(i11, i12, str.length());
        C36675j.d dVarM150019d = c36675j.m150019d();
        if (dVarM150019d.m150063i()) {
            m149983e(str, i11, i12, i13);
            return m149965Q(str, i11, i12);
        }
        String strM150060f = dVarM150019d.m150060f();
        String strM150062h = dVarM150019d.m150062h();
        m149985f(str, i11, i12, strM150060f, strM150062h, dVarM150019d.m150058c(), i13);
        return m149965Q(str, i11 + strM150060f.length(), i12 - strM150062h.length());
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: K */
    public static final short m149959K(@NotNull String str, @NotNull C36675j format) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(format, "format");
        return m149958J(str, 0, str.length(), format);
    }

    /* renamed from: L */
    public static /* synthetic */ short m149960L(String str, int i11, int i12, C36675j c36675j, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        if ((i13 & 4) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149958J(str, i11, i12, c36675j);
    }

    /* renamed from: M */
    public static /* synthetic */ short m149961M(String str, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149959K(str, c36675j);
    }

    /* renamed from: Q */
    public static final long m149965Q(String str, int i11, int i12) {
        long j11 = 0;
        while (i11 < i12) {
            long j12 = j11 << 4;
            char cCharAt = str.charAt(i11);
            if ((cCharAt >>> '\b') == 0) {
                long j13 = f136460f[cCharAt];
                if (j13 >= 0) {
                    j11 = j12 | j13;
                    i11++;
                }
            }
            m149967S(str, i11);
            throw new KotlinNothingValueException();
        }
        return j11;
    }

    /* renamed from: R */
    public static final int m149966R(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        long jM149975a;
        if (i11 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j11 = i16 + 2 + i17;
        long jM149975a2 = m149975a(j11, i13, i15);
        if (i12 <= i13) {
            jM149975a = m149975a(j11, i12, i15);
        } else {
            jM149975a = m149975a(jM149975a2, i12 / i13, i14);
            int i18 = i12 % i13;
            if (i18 != 0) {
                jM149975a = jM149975a + i14 + m149975a(j11, i18, i15);
            }
        }
        long j12 = i11;
        long jM150004o0 = m150004o0(j12, jM149975a, 1);
        long j13 = j12 - ((jM149975a + 1) * jM150004o0);
        long jM150004o02 = m150004o0(j13, jM149975a2, i14);
        long j14 = j13 - ((jM149975a2 + i14) * jM150004o02);
        long jM150004o03 = m150004o0(j14, j11, i15);
        return (int) ((jM150004o0 * i12) + (jM150004o02 * i13) + jM150004o03 + (j14 - ((j11 + ((long) i15)) * jM150004o03) > 0 ? 1 : 0));
    }

    /* renamed from: S */
    public static final Void m149967S(String str, int i11) {
        throw new NumberFormatException("Expected a hexadecimal digit at index " + i11 + ", but was " + str.charAt(i11));
    }

    /* renamed from: T */
    public static final void m149968T(String str, int i11, int i12, String str2, int i13) {
        C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i11, i12);
        C35645f0.m144275o(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str2 + C34207e.f129636e + i13 + " hexadecimal digits at index " + i11 + ", but was \"" + strSubstring + "\" of length " + (i12 - i11));
    }

    /* renamed from: U */
    public static final void m149969U(String str, int i11, int i12, String str2, String str3) {
        C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i11, i12);
        C35645f0.m144275o(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"" + str2 + "\" and suffix \"" + str3 + "\", but was " + strSubstring);
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: X */
    public static final String m149972X(byte b11, @NotNull C36675j format) {
        C35645f0.m144276p(format, "format");
        String str = format.m150020e() ? "0123456789ABCDEF" : f136455a;
        C36675j.d dVarM150019d = format.m150019d();
        if (!dVarM150019d.m150064j()) {
            return m149994j0(b11, dVarM150019d, str, 8);
        }
        char[] cArr = {str.charAt((b11 >> 4) & 15), str.charAt(b11 & 15)};
        return dVarM150019d.m150061g() ? C36670g0.m149891N1(cArr, C41577u.m168251B((Integer.numberOfLeadingZeros(b11 & 255) - 24) >> 2, 1), 0, 2, null) : C36670g0.m149887L1(cArr);
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: Y */
    public static final String m149973Y(int i11, @NotNull C36675j format) {
        C35645f0.m144276p(format, "format");
        String str = format.m150020e() ? "0123456789ABCDEF" : f136455a;
        C36675j.d dVarM150019d = format.m150019d();
        if (!dVarM150019d.m150064j()) {
            return m149994j0(i11, dVarM150019d, str, 32);
        }
        char[] cArr = {str.charAt((i11 >> 28) & 15), str.charAt((i11 >> 24) & 15), str.charAt((i11 >> 20) & 15), str.charAt((i11 >> 16) & 15), str.charAt((i11 >> 12) & 15), str.charAt((i11 >> 8) & 15), str.charAt((i11 >> 4) & 15), str.charAt(i11 & 15)};
        return dVarM150019d.m150061g() ? C36670g0.m149891N1(cArr, C41577u.m168251B(Integer.numberOfLeadingZeros(i11) >> 2, 7), 0, 2, null) : C36670g0.m149887L1(cArr);
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: Z */
    public static final String m149974Z(long j11, @NotNull C36675j format) {
        C35645f0.m144276p(format, "format");
        String str = format.m150020e() ? "0123456789ABCDEF" : f136455a;
        C36675j.d dVarM150019d = format.m150019d();
        if (!dVarM150019d.m150064j()) {
            return m149994j0(j11, dVarM150019d, str, 64);
        }
        char[] cArr = {str.charAt((int) ((j11 >> 60) & 15)), str.charAt((int) ((j11 >> 56) & 15)), str.charAt((int) ((j11 >> 52) & 15)), str.charAt((int) ((j11 >> 48) & 15)), str.charAt((int) ((j11 >> 44) & 15)), str.charAt((int) ((j11 >> 40) & 15)), str.charAt((int) ((j11 >> 36) & 15)), str.charAt((int) ((j11 >> 32) & 15)), str.charAt((int) ((j11 >> 28) & 15)), str.charAt((int) ((j11 >> 24) & 15)), str.charAt((int) ((j11 >> 20) & 15)), str.charAt((int) ((j11 >> 16) & 15)), str.charAt((int) ((j11 >> 12) & 15)), str.charAt((int) ((j11 >> 8) & 15)), str.charAt((int) ((j11 >> 4) & 15)), str.charAt((int) (j11 & 15))};
        return dVarM150019d.m150061g() ? C36670g0.m149891N1(cArr, C41577u.m168251B(Long.numberOfLeadingZeros(j11) >> 2, 15), 0, 2, null) : C36670g0.m149887L1(cArr);
    }

    /* renamed from: a */
    public static final long m149975a(long j11, int i11, int i12) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j12 = i11;
        return (j11 * j12) + (i12 * (j12 - 1));
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: a0 */
    public static final String m149976a0(short s11, @NotNull C36675j format) {
        C35645f0.m144276p(format, "format");
        String str = format.m150020e() ? "0123456789ABCDEF" : f136455a;
        C36675j.d dVarM150019d = format.m150019d();
        if (!dVarM150019d.m150064j()) {
            return m149994j0(s11, dVarM150019d, str, 16);
        }
        char[] cArr = {str.charAt((s11 >> 12) & 15), str.charAt((s11 >> 8) & 15), str.charAt((s11 >> 4) & 15), str.charAt(s11 & 15)};
        return dVarM150019d.m150061g() ? C36670g0.m149891N1(cArr, C41577u.m168251B((Integer.numberOfLeadingZeros(s11 & C35467d2.f133506d) - 16) >> 2, 3), 0, 2, null) : C36670g0.m149887L1(cArr);
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: b0 */
    public static final String m149978b0(@NotNull byte[] bArr, int i11, int i12, @NotNull C36675j format) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(format, "format");
        AbstractC35368d.Companion.m142475a(i11, i12, bArr.length);
        if (i11 == i12) {
            return "";
        }
        int[] iArr = format.m150020e() ? f136458d : f136457c;
        C36675j.b bVarM150018c = format.m150018c();
        return bVarM150018c.m150037j() ? m149996k0(bArr, i11, i12, bVarM150018c, iArr) : m150002n0(bArr, i11, i12, bVarM150018c, iArr);
    }

    /* renamed from: c */
    public static final int m149979c(long j11) {
        if (0 <= j11 && j11 <= 2147483647L) {
            return (int) j11;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) C36760x1.m150959l0(C36760x1.m150955j(j11))));
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: c0 */
    public static final String m149980c0(@NotNull byte[] bArr, @NotNull C36675j format) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(format, "format");
        return m149978b0(bArr, 0, bArr.length, format);
    }

    /* renamed from: d0 */
    public static /* synthetic */ String m149982d0(byte b11, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149972X(b11, c36675j);
    }

    /* renamed from: e */
    public static final void m149983e(String str, int i11, int i12, int i13) {
        int i14 = i12 - i11;
        if (i14 < 1) {
            m149968T(str, i11, i12, "at least", 1);
        } else if (i14 > i13) {
            m149987g(str, i11, (i14 + i11) - i13);
        }
    }

    /* renamed from: e0 */
    public static /* synthetic */ String m149984e0(int i11, C36675j c36675j, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149973Y(i11, c36675j);
    }

    /* renamed from: f */
    public static final void m149985f(String str, int i11, int i12, String str2, String str3, boolean z11, int i13) {
        if ((i12 - i11) - str2.length() <= str3.length()) {
            m149969U(str, i11, i12, str2, str3);
        }
        if (str2.length() != 0) {
            int length = str2.length();
            for (int i14 = 0; i14 < length; i14++) {
                if (!C36663d.m149784J(str2.charAt(i14), str.charAt(i11 + i14), z11)) {
                    m149970V(str, i11, i12, str2, "prefix");
                }
            }
            i11 += str2.length();
        }
        int length2 = i12 - str3.length();
        if (str3.length() != 0) {
            int length3 = str3.length();
            for (int i15 = 0; i15 < length3; i15++) {
                if (!C36663d.m149784J(str3.charAt(i15), str.charAt(length2 + i15), z11)) {
                    m149970V(str, length2, i12, str3, "suffix");
                }
            }
        }
        m149983e(str, i11, length2, i13);
    }

    /* renamed from: f0 */
    public static /* synthetic */ String m149986f0(long j11, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149974Z(j11, c36675j);
    }

    /* renamed from: g */
    public static final void m149987g(String str, int i11, int i12) {
        while (i11 < i12) {
            if (str.charAt(i11) != '0') {
                throw new NumberFormatException("Expected the hexadecimal digit '0' at index " + i11 + ", but was '" + str.charAt(i11) + "'.\nThe result won't fit the type being parsed.");
            }
            i11++;
        }
    }

    /* renamed from: g0 */
    public static /* synthetic */ String m149988g0(short s11, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149976a0(s11, c36675j);
    }

    /* renamed from: h0 */
    public static /* synthetic */ String m149990h0(byte[] bArr, int i11, int i12, C36675j c36675j, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = bArr.length;
        }
        if ((i13 & 4) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149978b0(bArr, i11, i12, c36675j);
    }

    /* renamed from: i0 */
    public static /* synthetic */ String m149992i0(byte[] bArr, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m149980c0(bArr, c36675j);
    }

    /* renamed from: j */
    public static final int m149993j(byte[] bArr, int i11, int[] iArr, char[] cArr, int i12) {
        int i13 = iArr[bArr[i11] & 255];
        cArr[i12] = (char) (i13 >> 8);
        cArr[i12 + 1] = (char) (i13 & 255);
        return i12 + 2;
    }

    /* renamed from: j0 */
    public static final String m149994j0(long j11, C36675j.d dVar, String str, int i11) {
        if ((i11 & 3) != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 >> 2;
        int iM150059d = dVar.m150059d();
        int iM168385u = C41577u.m168385u(iM150059d - i12, 0);
        String strM150060f = dVar.m150060f();
        String strM150062h = dVar.m150062h();
        boolean zM150061g = dVar.m150061g();
        int iM149979c = m149979c(strM150060f.length() + iM168385u + i12 + strM150062h.length());
        char[] cArr = new char[iM149979c];
        int iM149971W = m149971W(strM150060f, cArr, 0);
        if (iM168385u > 0) {
            int i13 = iM168385u + iM149971W;
            C35407q.m142871H1(cArr, str.charAt(0), iM149971W, i13);
            iM149971W = i13;
        }
        int i14 = i11;
        for (int i15 = 0; i15 < i12; i15++) {
            i14 -= 4;
            int i16 = (int) ((j11 >> i14) & 15);
            zM150061g = zM150061g && i16 == 0 && (i14 >> 2) >= iM150059d;
            if (!zM150061g) {
                cArr[iM149971W] = str.charAt(i16);
                iM149971W++;
            }
        }
        int iM149971W2 = m149971W(strM150062h, cArr, iM149971W);
        return iM149971W2 == iM149979c ? C36670g0.m149887L1(cArr) : C36670g0.m149891N1(cArr, 0, iM149971W2, 1, null);
    }

    /* renamed from: k */
    public static final int m149995k(int i11, int i12, int i13, int i14) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j11 = i12;
        return m149979c((i11 * (((i13 + 2) + i14) + j11)) - j11);
    }

    /* renamed from: l */
    public static final int m149997l(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i18 = (i11 - 1) / i12;
        int i19 = (i12 - 1) / i13;
        int i21 = i11 % i12;
        if (i21 != 0) {
            i12 = i21;
        }
        return m149979c(i18 + (((i19 * i18) + ((i12 - 1) / i13)) * i14) + (((r0 - i18) - r2) * i15) + (i11 * (i16 + 2 + i17)));
    }

    @NotNull
    /* renamed from: m */
    public static final int[] m149999m() {
        return f136457c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[SYNTHETIC] */
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m150002n0(byte[] bArr, int i11, int i12, C36675j.b bVar, int[] iArr) {
        int i13;
        int i14;
        int iM150034g = bVar.m150034g();
        int iM150033f = bVar.m150033f();
        String strM150030c = bVar.m150030c();
        String strM150032e = bVar.m150032e();
        String strM150031d = bVar.m150031d();
        String strM150035h = bVar.m150035h();
        int iM149997l = m149997l(i12 - i11, iM150034g, iM150033f, strM150035h.length(), strM150031d.length(), strM150030c.length(), strM150032e.length());
        char[] cArr = new char[iM149997l];
        int i15 = i11;
        int iM149971W = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < i12) {
            if (i16 == iM150034g) {
                cArr[iM149971W] = '\n';
                iM149971W++;
                i13 = 0;
            } else if (i17 == iM150033f) {
                iM149971W = m149971W(strM150035h, cArr, iM149971W);
                i13 = i16;
            } else {
                i13 = i16;
                i14 = i17;
                if (i14 == 0) {
                    iM149971W = m149971W(strM150031d, cArr, iM149971W);
                }
                String str = strM150030c;
                int iM149991i = m149991i(bArr, i15, str, strM150032e, iArr, cArr, iM149971W);
                i15++;
                i17 = i14 + 1;
                iM149971W = iM149991i;
                strM150030c = str;
                i16 = i13 + 1;
            }
            i14 = 0;
            if (i14 == 0) {
            }
            String str2 = strM150030c;
            int iM149991i2 = m149991i(bArr, i15, str2, strM150032e, iArr, cArr, iM149971W);
            i15++;
            i17 = i14 + 1;
            iM149971W = iM149991i2;
            strM150030c = str2;
            i16 = i13 + 1;
        }
        if (iM149971W == iM149997l) {
            return C36670g0.m149887L1(cArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: o */
    public static final byte m150003o(@NotNull String str, @NotNull C36675j format) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(format, "format");
        return m150001n(str, 0, str.length(), format);
    }

    /* renamed from: o0 */
    public static final long m150004o0(long j11, long j12, int i11) {
        if (j11 <= 0 || j12 <= 0) {
            return 0L;
        }
        long j13 = i11;
        return (j11 + j13) / (j12 + j13);
    }

    /* renamed from: p */
    public static /* synthetic */ byte m150005p(String str, int i11, int i12, C36675j c36675j, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        if ((i13 & 4) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m150001n(str, i11, i12, c36675j);
    }

    /* renamed from: q */
    public static /* synthetic */ byte m150006q(String str, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m150003o(str, c36675j);
    }

    /* renamed from: r */
    public static final byte[] m150007r(String str, int i11, int i12, C36675j c36675j) {
        byte[] bArrM150011v;
        AbstractC35368d.Companion.m142475a(i11, i12, str.length());
        if (i11 == i12) {
            return new byte[0];
        }
        C36675j.b bVarM150018c = c36675j.m150018c();
        return (!bVarM150018c.m150037j() || (bArrM150011v = m150011v(str, i11, i12, bVarM150018c)) == null) ? m150014y(str, i11, i12, bVarM150018c) : bArrM150011v;
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: s */
    public static final byte[] m150008s(@NotNull String str, @NotNull C36675j format) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(format, "format");
        return m150007r(str, 0, str.length(), format);
    }

    /* renamed from: t */
    public static /* synthetic */ byte[] m150009t(String str, int i11, int i12, C36675j c36675j, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        if ((i13 & 4) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m150007r(str, i11, i12, c36675j);
    }

    /* renamed from: u */
    public static /* synthetic */ byte[] m150010u(String str, C36675j c36675j, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36675j = C36675j.f136463d.m150053a();
        }
        return m150008s(str, c36675j);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final byte[] m150014y(String str, int i11, int i12, C36675j.b bVar) {
        int i13;
        int i14;
        int i15;
        int iM150034g = bVar.m150034g();
        int iM150033f = bVar.m150033f();
        String strM150030c = bVar.m150030c();
        String strM150032e = bVar.m150032e();
        String strM150031d = bVar.m150031d();
        String strM150035h = bVar.m150035h();
        boolean zM150036i = bVar.m150036i();
        int iM149966R = m149966R(i12 - i11, iM150034g, iM150033f, strM150035h.length(), strM150031d.length(), strM150030c.length(), strM150032e.length());
        byte[] bArr = new byte[iM149966R];
        int length = i11;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (length < i12) {
            if (i17 == iM150034g) {
                length = m149981d(str, length, i12);
                i13 = iM150034g;
                i14 = iM150033f;
                i17 = 0;
            } else if (i18 != iM150033f) {
                i13 = iM150034g;
                i14 = iM150033f;
                if (i18 != 0 && strM150031d.length() != 0) {
                    int length2 = strM150031d.length();
                    int i19 = 0;
                    while (i19 < length2) {
                        int i21 = length2;
                        if (!C36663d.m149784J(strM150031d.charAt(i19), str.charAt(length + i19), zM150036i)) {
                            m149970V(str, length, i12, strM150031d, "byte separator");
                        }
                        i19++;
                        length2 = i21;
                    }
                    length += strM150031d.length();
                }
                i17++;
                i18++;
                if (strM150030c.length() != 0) {
                    int length3 = strM150030c.length();
                    int i22 = 0;
                    while (i22 < length3) {
                        int i23 = length3;
                        if (!C36663d.m149784J(strM150030c.charAt(i22), str.charAt(length + i22), zM150036i)) {
                            m149970V(str, length, i12, strM150030c, "byte prefix");
                        }
                        i22++;
                        length3 = i23;
                    }
                    length += strM150030c.length();
                }
                if (i12 - 2 < length) {
                    m149968T(str, length, i12, "exactly", 2);
                }
                int i24 = i16 + 1;
                bArr[i16] = m149963O(str, length);
                length += 2;
                if (strM150032e.length() != 0) {
                    i15 = i24;
                } else {
                    int length4 = strM150032e.length();
                    int i25 = 0;
                    while (i25 < length4) {
                        int i26 = i24;
                        if (!C36663d.m149784J(strM150032e.charAt(i25), str.charAt(length + i25), zM150036i)) {
                            m149970V(str, length, i12, strM150032e, "byte suffix");
                        }
                        i25++;
                        i24 = i26;
                    }
                    i15 = i24;
                    length += strM150032e.length();
                }
                i16 = i15;
                iM150034g = i13;
                iM150033f = i14;
            } else if (strM150035h.length() == 0) {
                i13 = iM150034g;
                i14 = iM150033f;
            } else {
                int length5 = strM150035h.length();
                int i27 = 0;
                while (i27 < length5) {
                    int i28 = iM150034g;
                    int i29 = iM150033f;
                    if (!C36663d.m149784J(strM150035h.charAt(i27), str.charAt(length + i27), zM150036i)) {
                        m149970V(str, length, i12, strM150035h, "group separator");
                    }
                    i27++;
                    iM150034g = i28;
                    iM150033f = i29;
                }
                i13 = iM150034g;
                i14 = iM150033f;
                length += strM150035h.length();
            }
            i18 = 0;
            i17++;
            i18++;
            if (strM150030c.length() != 0) {
            }
            if (i12 - 2 < length) {
            }
            int i242 = i16 + 1;
            bArr[i16] = m149963O(str, length);
            length += 2;
            if (strM150032e.length() != 0) {
            }
            i16 = i15;
            iM150034g = i13;
            iM150033f = i14;
        }
        if (i16 == iM149966R) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i16);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* renamed from: z */
    public static final int m150015z(@NotNull String str, int i11, int i12, @NotNull C36675j format) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(format, "format");
        return m149952D(str, i11, i12, format, 8);
    }

    /* renamed from: N */
    public static final long m149962N(String str, int i11) {
        char cCharAt = str.charAt(i11);
        if ((cCharAt >>> '\b') == 0) {
            long j11 = f136460f[cCharAt];
            if (j11 >= 0) {
                return j11;
            }
        }
        m149967S(str, i11);
        throw new KotlinNothingValueException();
    }

    /* renamed from: O */
    public static final byte m149963O(String str, int i11) {
        int[] iArr;
        int i12;
        int i13;
        char cCharAt = str.charAt(i11);
        if ((cCharAt >>> '\b') == 0 && (i12 = (iArr = f136459e)[cCharAt]) >= 0) {
            int i14 = i11 + 1;
            char cCharAt2 = str.charAt(i14);
            if ((cCharAt2 >>> '\b') == 0 && (i13 = iArr[cCharAt2]) >= 0) {
                return (byte) ((i12 << 4) | i13);
            }
            m149967S(str, i14);
            throw new KotlinNothingValueException();
        }
        m149967S(str, i11);
        throw new KotlinNothingValueException();
    }

    /* renamed from: V */
    public static final void m149970V(String str, int i11, int i12, String str2, String str3) {
        int iM168251B = C41577u.m168251B(str2.length() + i11, i12);
        C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i11, iM168251B);
        C35645f0.m144275o(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str3 + " \"" + str2 + "\" at index " + i11 + ", but was " + strSubstring);
    }

    /* renamed from: W */
    public static final int m149971W(String str, char[] cArr, int i11) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                int length2 = str.length();
                C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
                str.getChars(0, length2, cArr, i11);
            } else {
                cArr[i11] = str.charAt(0);
            }
        }
        return i11 + str.length();
    }

    /* renamed from: b */
    public static final int m149977b(String str, int i11, int i12, String str2, boolean z11, String str3) {
        if (str2.length() == 0) {
            return i11;
        }
        int length = str2.length();
        for (int i13 = 0; i13 < length; i13++) {
            if (!C36663d.m149784J(str2.charAt(i13), str.charAt(i11 + i13), z11)) {
                m149970V(str, i11, i12, str2, str3);
            }
        }
        return i11 + str2.length();
    }

    /* renamed from: d */
    public static final int m149981d(String str, int i11, int i12) {
        if (str.charAt(i11) == '\r') {
            int i13 = i11 + 1;
            if (i13 < i12 && str.charAt(i13) == '\n') {
                return i11 + 2;
            }
            return i13;
        }
        if (str.charAt(i11) == '\n') {
            return i11 + 1;
        }
        throw new NumberFormatException("Expected a new line at index " + i11 + ", but was " + str.charAt(i11));
    }

    /* renamed from: h */
    public static final int m149989h(String str, int i11) {
        int i12;
        char cCharAt = str.charAt(i11);
        if ((cCharAt >>> '\b') == 0 && (i12 = f136459e[cCharAt]) >= 0) {
            return i12;
        }
        m149967S(str, i11);
        throw new KotlinNothingValueException();
    }

    /* renamed from: i */
    public static final int m149991i(byte[] bArr, int i11, String str, String str2, int[] iArr, char[] cArr, int i12) {
        return m149971W(str2, cArr, m149993j(bArr, i11, iArr, cArr, m149971W(str, cArr, i12)));
    }

    /* renamed from: k0 */
    public static final String m149996k0(byte[] bArr, int i11, int i12, C36675j.b bVar, int[] iArr) {
        if (bVar.m150038k()) {
            return m150000m0(bArr, i11, i12, bVar, iArr);
        }
        return m149998l0(bArr, i11, i12, bVar, iArr);
    }

    /* renamed from: l0 */
    public static final String m149998l0(byte[] bArr, int i11, int i12, C36675j.b bVar, int[] iArr) {
        String strM150030c = bVar.m150030c();
        String strM150032e = bVar.m150032e();
        String strM150031d = bVar.m150031d();
        char[] cArr = new char[m149995k(i12 - i11, strM150031d.length(), strM150030c.length(), strM150032e.length())];
        int iM149991i = m149991i(bArr, i11, strM150030c, strM150032e, iArr, cArr, 0);
        for (int i13 = i11 + 1; i13 < i12; i13++) {
            iM149991i = m149991i(bArr, i13, strM150030c, strM150032e, iArr, cArr, m149971W(strM150031d, cArr, iM149991i));
        }
        return C36670g0.m149887L1(cArr);
    }

    /* renamed from: m0 */
    public static final String m150000m0(byte[] bArr, int i11, int i12, C36675j.b bVar, int[] iArr) {
        int length = bVar.m150031d().length();
        if (length <= 1) {
            int i13 = i12 - i11;
            int iM149993j = 0;
            if (length == 0) {
                char[] cArr = new char[m149979c(i13 * 2)];
                while (i11 < i12) {
                    iM149993j = m149993j(bArr, i11, iArr, cArr, iM149993j);
                    i11++;
                }
                return C36670g0.m149887L1(cArr);
            }
            char[] cArr2 = new char[m149979c((i13 * 3) - 1)];
            char cCharAt = bVar.m150031d().charAt(0);
            int iM149993j2 = m149993j(bArr, i11, iArr, cArr2, 0);
            for (int i14 = i11 + 1; i14 < i12; i14++) {
                cArr2[iM149993j2] = cCharAt;
                iM149993j2 = m149993j(bArr, i14, iArr, cArr2, iM149993j2 + 1);
            }
            return C36670g0.m149887L1(cArr2);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* renamed from: v */
    public static final byte[] m150011v(String str, int i11, int i12, C36675j.b bVar) {
        if (bVar.m150038k()) {
            return m150013x(str, i11, i12, bVar);
        }
        return m150012w(str, i11, i12, bVar);
    }

    /* renamed from: w */
    public static final byte[] m150012w(String str, int i11, int i12, C36675j.b bVar) {
        String strM150030c = bVar.m150030c();
        String strM150032e = bVar.m150032e();
        String strM150031d = bVar.m150031d();
        long length = strM150031d.length();
        long length2 = strM150030c.length() + 2 + strM150032e.length() + length;
        long j11 = i12 - i11;
        int i13 = (int) ((j11 + length) / length2);
        if ((i13 * length2) - length != j11) {
            return null;
        }
        boolean zM150036i = bVar.m150036i();
        byte[] bArr = new byte[i13];
        if (strM150030c.length() != 0) {
            int length3 = strM150030c.length();
            for (int i14 = 0; i14 < length3; i14++) {
                if (!C36663d.m149784J(strM150030c.charAt(i14), str.charAt(i11 + i14), zM150036i)) {
                    m149970V(str, i11, i12, strM150030c, "byte prefix");
                }
            }
            i11 += strM150030c.length();
        }
        String str2 = strM150032e + strM150031d + strM150030c;
        int i15 = i13 - 1;
        for (int i16 = 0; i16 < i15; i16++) {
            bArr[i16] = m149963O(str, i11);
            i11 += 2;
            if (str2.length() != 0) {
                int length4 = str2.length();
                for (int i17 = 0; i17 < length4; i17++) {
                    if (!C36663d.m149784J(str2.charAt(i17), str.charAt(i11 + i17), zM150036i)) {
                        m149970V(str, i11, i12, str2, "byte suffix + byte separator + byte prefix");
                    }
                }
                i11 += str2.length();
            }
        }
        bArr[i15] = m149963O(str, i11);
        int i18 = i11 + 2;
        if (strM150032e.length() == 0) {
            return bArr;
        }
        int length5 = strM150032e.length();
        for (int i19 = 0; i19 < length5; i19++) {
            if (!C36663d.m149784J(strM150032e.charAt(i19), str.charAt(i18 + i19), zM150036i)) {
                m149970V(str, i18, i12, strM150032e, "byte suffix");
            }
        }
        return bArr;
    }

    /* renamed from: x */
    public static final byte[] m150013x(String str, int i11, int i12, C36675j.b bVar) {
        int length = bVar.m150031d().length();
        if (length <= 1) {
            int i13 = i12 - i11;
            int i14 = 2;
            if (length == 0) {
                if ((i13 & 1) != 0) {
                    return null;
                }
                int i15 = i13 >> 1;
                byte[] bArr = new byte[i15];
                int i16 = 0;
                for (int i17 = 0; i17 < i15; i17++) {
                    bArr[i17] = m149963O(str, i16);
                    i16 += 2;
                }
                return bArr;
            }
            if (i13 % 3 != 2) {
                return null;
            }
            int i18 = (i13 / 3) + 1;
            byte[] bArr2 = new byte[i18];
            char cCharAt = bVar.m150031d().charAt(0);
            bArr2[0] = m149963O(str, 0);
            for (int i19 = 1; i19 < i18; i19++) {
                if (str.charAt(i14) != cCharAt) {
                    String strM150031d = bVar.m150031d();
                    boolean zM150036i = bVar.m150036i();
                    if (strM150031d.length() != 0) {
                        int length2 = strM150031d.length();
                        for (int i21 = 0; i21 < length2; i21++) {
                            if (!C36663d.m149784J(strM150031d.charAt(i21), str.charAt(i14 + i21), zM150036i)) {
                                m149970V(str, i14, i12, strM150031d, "byte separator");
                            }
                        }
                        strM150031d.length();
                    }
                }
                bArr2[i19] = m149963O(str, i14 + 1);
                i14 += 3;
            }
            return bArr2;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
