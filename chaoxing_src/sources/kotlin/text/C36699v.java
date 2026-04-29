package kotlin.text;

import j50.InterfaceC35063f;
import java.io.IOException;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36699v {
    @NotNull
    /* renamed from: a */
    public static final <T extends Appendable> T m150492a(@NotNull T t11, @NotNull CharSequence... value) throws IOException {
        C35645f0.m144276p(t11, "<this>");
        C35645f0.m144276p(value, "value");
        for (CharSequence charSequence : value) {
            t11.append(charSequence);
        }
        return t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> void m150493b(@NotNull Appendable appendable, T t11, @Nullable InterfaceC39210l<? super T, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(appendable, "<this>");
        if (interfaceC39210l != null) {
            appendable.append(interfaceC39210l.invoke(t11));
            return;
        }
        if (t11 == 0 ? true : t11 instanceof CharSequence) {
            appendable.append((CharSequence) t11);
        } else if (t11 instanceof Character) {
            appendable.append(((Character) t11).charValue());
        } else {
            appendable.append(t11.toString());
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: c */
    public static final Appendable m150494c(Appendable appendable) {
        C35645f0.m144276p(appendable, "<this>");
        return appendable.append('\n');
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: d */
    public static final Appendable m150495d(Appendable appendable, char c11) {
        C35645f0.m144276p(appendable, "<this>");
        return appendable.append(c11).append('\n');
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: e */
    public static final Appendable m150496e(Appendable appendable, CharSequence charSequence) {
        C35645f0.m144276p(appendable, "<this>");
        return appendable.append(charSequence).append('\n');
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: f */
    public static final <T extends Appendable> T m150497f(@NotNull T t11, @NotNull CharSequence value, int i11, int i12) {
        C35645f0.m144276p(t11, "<this>");
        C35645f0.m144276p(value, "value");
        T t12 = (T) t11.append(value, i11, i12);
        C35645f0.m144274n(t12, "null cannot be cast to non-null type T of kotlin.text.StringsKt__AppendableKt.appendRange");
        return t12;
    }
}
