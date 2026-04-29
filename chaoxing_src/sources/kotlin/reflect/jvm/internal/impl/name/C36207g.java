package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.name.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36207g {

    /* renamed from: a */
    @NotNull
    public static final C36207g f135304a = new C36207g();

    /* renamed from: b */
    @NotNull
    public static final Regex f135305b = new Regex("[^\\p{L}\\p{Digit}]");

    @InterfaceC38930o
    @NotNull
    /* renamed from: a */
    public static final C36206f m147342a(int i11) {
        C36206f c36206fM147335h = C36206f.m147335h("_context_receiver_" + i11);
        C35645f0.m144275o(c36206fM147335h, "identifier(\"_context_receiver_$index\")");
        return c36206fM147335h;
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: b */
    public static final String m147343b(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        return f135305b.replace(name, "_");
    }
}
