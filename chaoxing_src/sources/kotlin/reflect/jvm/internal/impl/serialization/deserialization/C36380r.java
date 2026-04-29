package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36380r {
    @NotNull
    /* renamed from: a */
    public static final C36202b m148527a(@NotNull InterfaceC35272c interfaceC35272c, int i11) {
        C35645f0.m144276p(interfaceC35272c, "<this>");
        C36202b c36202bM147290f = C36202b.m147290f(interfaceC35272c.mo140394a(i11), interfaceC35272c.mo140395b(i11));
        C35645f0.m144275o(c36202bM147290f, "fromString(getQualifiedC… isLocalClassName(index))");
        return c36202bM147290f;
    }

    @NotNull
    /* renamed from: b */
    public static final C36206f m148528b(@NotNull InterfaceC35272c interfaceC35272c, int i11) {
        C35645f0.m144276p(interfaceC35272c, "<this>");
        C36206f c36206fM147334e = C36206f.m147334e(interfaceC35272c.getString(i11));
        C35645f0.m144275o(c36206fM147334e, "guessByFirstCharacter(getString(index))");
        return c36206fM147334e;
    }
}
