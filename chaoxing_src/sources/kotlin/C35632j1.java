package kotlin;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "TuplesKt")
/* renamed from: kotlin.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35632j1 {
    @NotNull
    /* renamed from: a */
    public static final <A, B> Pair<A, B> m144207a(A a11, B b11) {
        return new Pair<>(a11, b11);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> List<T> m144208b(@NotNull Pair<? extends T, ? extends T> pair) {
        C35645f0.m144276p(pair, "<this>");
        return C35381h0.m142542Q(pair.getFirst(), pair.getSecond());
    }

    @NotNull
    /* renamed from: c */
    public static final <T> List<T> m144209c(@NotNull Triple<? extends T, ? extends T, ? extends T> triple) {
        C35645f0.m144276p(triple, "<this>");
        return C35381h0.m142542Q(triple.getFirst(), triple.getSecond(), triple.getThird());
    }
}
