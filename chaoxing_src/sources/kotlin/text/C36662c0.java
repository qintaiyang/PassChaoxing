package kotlin.text;

import j50.InterfaceC35063f;
import java.io.IOException;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStringBuilderJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringBuilderJVM.kt\nkotlin/text/StringsKt__StringBuilderJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n1#2:418\n*E\n"})
/* renamed from: kotlin.text.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36662c0 extends C36660b0 {
    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35063f
    /* renamed from: C */
    public static final StringBuilder m149737C(StringBuilder sb2, byte b11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append((int) b11);
        C35645f0.m144275o(sb2, "append(...)");
        return sb2;
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35063f
    /* renamed from: D */
    public static final StringBuilder m149738D(StringBuilder sb2, short s11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append((int) s11);
        C35645f0.m144275o(sb2, "append(...)");
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: E */
    public static final StringBuilder m149739E(StringBuilder sb2, byte b11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append((int) b11);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: F */
    public static final StringBuilder m149740F(StringBuilder sb2, double d11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(d11);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: G */
    public static final StringBuilder m149741G(StringBuilder sb2, float f11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(f11);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: H */
    public static final StringBuilder m149742H(StringBuilder sb2, int i11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(i11);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: I */
    public static final StringBuilder m149743I(StringBuilder sb2, long j11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(j11);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: J */
    public static final StringBuilder m149744J(StringBuilder sb2, StringBuffer stringBuffer) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(stringBuffer);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: K */
    public static final StringBuilder m149745K(StringBuilder sb2, StringBuilder sb3) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append((CharSequence) sb3);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: L */
    public static final StringBuilder m149746L(StringBuilder sb2, short s11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append((int) s11);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: M */
    public static final StringBuilder m149747M(StringBuilder sb2, CharSequence value, int i11, int i12) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        sb2.append(value, i11, i12);
        C35645f0.m144275o(sb2, "append(...)");
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: N */
    public static final StringBuilder m149748N(StringBuilder sb2, char[] value, int i11, int i12) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        sb2.append(value, i11, i12 - i11);
        C35645f0.m144275o(sb2, "append(...)");
        return sb2;
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine()", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @NotNull
    /* renamed from: O */
    public static final Appendable m149749O(@NotNull Appendable appendable) throws IOException {
        C35645f0.m144276p(appendable, "<this>");
        Appendable appendableAppend = appendable.append(C36696t0.f136540b);
        C35645f0.m144275o(appendableAppend, "append(...)");
        return appendableAppend;
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: P */
    public static final Appendable m149750P(Appendable appendable, char c11) throws IOException {
        C35645f0.m144276p(appendable, "<this>");
        Appendable appendableAppend = appendable.append(c11);
        C35645f0.m144275o(appendableAppend, "append(...)");
        return m149749O(appendableAppend);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: Q */
    public static final Appendable m149751Q(Appendable appendable, CharSequence charSequence) throws IOException {
        C35645f0.m144276p(appendable, "<this>");
        Appendable appendableAppend = appendable.append(charSequence);
        C35645f0.m144275o(appendableAppend, "append(...)");
        return m149749O(appendableAppend);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine()", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @NotNull
    /* renamed from: R */
    public static final StringBuilder m149752R(@NotNull StringBuilder sb2) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(C36696t0.f136540b);
        C35645f0.m144275o(sb2, "append(...)");
        return sb2;
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: S */
    public static final StringBuilder m149753S(StringBuilder sb2, byte b11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append((int) b11);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: T */
    public static final StringBuilder m149754T(StringBuilder sb2, char c11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(c11);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: U */
    public static final StringBuilder m149755U(StringBuilder sb2, double d11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(d11);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: V */
    public static final StringBuilder m149756V(StringBuilder sb2, float f11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(f11);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: W */
    public static final StringBuilder m149757W(StringBuilder sb2, int i11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(i11);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: X */
    public static final StringBuilder m149758X(StringBuilder sb2, long j11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(j11);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: Y */
    public static final StringBuilder m149759Y(StringBuilder sb2, CharSequence charSequence) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(charSequence);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: Z */
    public static final StringBuilder m149760Z(StringBuilder sb2, Object obj) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(obj);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: a0 */
    public static final StringBuilder m149761a0(StringBuilder sb2, String str) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(str);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: b0 */
    public static final StringBuilder m149762b0(StringBuilder sb2, StringBuffer stringBuffer) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(stringBuffer);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: c0 */
    public static final StringBuilder m149763c0(StringBuilder sb2, StringBuilder sb3) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append((CharSequence) sb3);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: d0 */
    public static final StringBuilder m149764d0(StringBuilder sb2, short s11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append((int) s11);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: e0 */
    public static final StringBuilder m149765e0(StringBuilder sb2, boolean z11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(z11);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35700o(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @InterfaceC36765z0(expression = "appendLine(value)", imports = {}))
    @InterfaceC35703p(errorSince = "2.1", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: f0 */
    public static final StringBuilder m149766f0(StringBuilder sb2, char[] value) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        sb2.append(value);
        C35645f0.m144275o(sb2, "append(...)");
        return m149752R(sb2);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: g0 */
    public static final StringBuilder m149767g0(@NotNull StringBuilder sb2) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.setLength(0);
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: h0 */
    public static final StringBuilder m149768h0(StringBuilder sb2, int i11) {
        C35645f0.m144276p(sb2, "<this>");
        StringBuilder sbDeleteCharAt = sb2.deleteCharAt(i11);
        C35645f0.m144275o(sbDeleteCharAt, "deleteCharAt(...)");
        return sbDeleteCharAt;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: i0 */
    public static final StringBuilder m149769i0(StringBuilder sb2, int i11, int i12) {
        C35645f0.m144276p(sb2, "<this>");
        StringBuilder sbDelete = sb2.delete(i11, i12);
        C35645f0.m144275o(sbDelete, "delete(...)");
        return sbDelete;
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35063f
    /* renamed from: j0 */
    public static final StringBuilder m149770j0(StringBuilder sb2, int i11, byte b11) {
        C35645f0.m144276p(sb2, "<this>");
        StringBuilder sbInsert = sb2.insert(i11, (int) b11);
        C35645f0.m144275o(sbInsert, "insert(...)");
        return sbInsert;
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35063f
    /* renamed from: k0 */
    public static final StringBuilder m149771k0(StringBuilder sb2, int i11, short s11) {
        C35645f0.m144276p(sb2, "<this>");
        StringBuilder sbInsert = sb2.insert(i11, (int) s11);
        C35645f0.m144275o(sbInsert, "insert(...)");
        return sbInsert;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: l0 */
    public static final StringBuilder m149772l0(StringBuilder sb2, int i11, CharSequence value, int i12, int i13) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        StringBuilder sbInsert = sb2.insert(i11, value, i12, i13);
        C35645f0.m144275o(sbInsert, "insert(...)");
        return sbInsert;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: m0 */
    public static final StringBuilder m149773m0(StringBuilder sb2, int i11, char[] value, int i12, int i13) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        StringBuilder sbInsert = sb2.insert(i11, value, i12, i13 - i12);
        C35645f0.m144275o(sbInsert, "insert(...)");
        return sbInsert;
    }

    @InterfaceC35063f
    /* renamed from: n0 */
    public static final void m149774n0(StringBuilder sb2, int i11, char c11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.setCharAt(i11, c11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: o0 */
    public static final StringBuilder m149775o0(StringBuilder sb2, int i11, int i12, String value) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        StringBuilder sbReplace = sb2.replace(i11, i12, value);
        C35645f0.m144275o(sbReplace, "replace(...)");
        return sbReplace;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: p0 */
    public static final void m149776p0(StringBuilder sb2, char[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(destination, "destination");
        sb2.getChars(i12, i13, destination, i11);
    }

    /* renamed from: q0 */
    public static /* synthetic */ void m149777q0(StringBuilder sb2, char[] destination, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = sb2.length();
        }
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(destination, "destination");
        sb2.getChars(i12, i13, destination, i11);
    }
}
