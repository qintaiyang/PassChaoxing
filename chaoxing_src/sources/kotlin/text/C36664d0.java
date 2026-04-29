package kotlin.text;

import j50.InterfaceC35063f;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36664d0 extends C36662c0 {
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: A0 */
    public static final StringBuilder m149789A0(StringBuilder sb2, boolean z11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(z11);
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: B0 */
    public static final StringBuilder m149790B0(StringBuilder sb2, char[] value) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        sb2.append(value);
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: C0 */
    public static final String m149791C0(int i11, InterfaceC39210l<? super StringBuilder, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        StringBuilder sb2 = new StringBuilder(i11);
        builderAction.invoke(sb2);
        return sb2.toString();
    }

    @InterfaceC35063f
    /* renamed from: D0 */
    public static final String m149792D0(InterfaceC39210l<? super StringBuilder, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        StringBuilder sb2 = new StringBuilder();
        builderAction.invoke(sb2);
        return sb2.toString();
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Use append(value: Any?) instead", replaceWith = @InterfaceC36765z0(expression = "append(value = obj)", imports = {}))
    @InterfaceC35063f
    /* renamed from: r0 */
    public static final StringBuilder m149793r0(StringBuilder sb2, Object obj) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(obj);
        return sb2;
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use appendRange instead.", replaceWith = @InterfaceC36765z0(expression = "this.appendRange(str, offset, offset + len)", imports = {}))
    @InterfaceC35063f
    /* renamed from: s0 */
    public static final StringBuilder m149794s0(StringBuilder sb2, char[] str, int i11, int i12) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(str, "str");
        throw new NotImplementedError(null, 1, null);
    }

    @NotNull
    /* renamed from: t0 */
    public static final StringBuilder m149795t0(@NotNull StringBuilder sb2, @NotNull Object... value) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        for (Object obj : value) {
            sb2.append(obj);
        }
        return sb2;
    }

    @NotNull
    /* renamed from: u0 */
    public static StringBuilder m149796u0(@NotNull StringBuilder sb2, @NotNull String... value) {
        C35645f0.m144276p(sb2, "<this>");
        C35645f0.m144276p(value, "value");
        for (String str : value) {
            sb2.append(str);
        }
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: v0 */
    public static final StringBuilder m149797v0(StringBuilder sb2) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: w0 */
    public static final StringBuilder m149798w0(StringBuilder sb2, char c11) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(c11);
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: x0 */
    public static final StringBuilder m149799x0(StringBuilder sb2, CharSequence charSequence) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(charSequence);
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: y0 */
    public static final StringBuilder m149800y0(StringBuilder sb2, Object obj) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(obj);
        sb2.append('\n');
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: z0 */
    public static final StringBuilder m149801z0(StringBuilder sb2, String str) {
        C35645f0.m144276p(sb2, "<this>");
        sb2.append(str);
        sb2.append('\n');
        return sb2;
    }
}
