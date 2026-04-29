package u50;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u50.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40465b {
    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36625m<T> m164542a(@NotNull Optional<? extends T> optional) {
        C35645f0.m144276p(optional, "<this>");
        return optional.isPresent() ? SequencesKt__SequencesKt.m149272B(optional.get()) : SequencesKt__SequencesKt.m149285l();
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: b */
    public static final <T> T m164543b(@NotNull Optional<? extends T> optional, T t11) {
        C35645f0.m144276p(optional, "<this>");
        return optional.isPresent() ? (T) optional.get() : t11;
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: c */
    public static final <T> T m164544c(@NotNull Optional<? extends T> optional, @NotNull InterfaceC39199a<? extends T> defaultValue) {
        C35645f0.m144276p(optional, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return optional.isPresent() ? (T) optional.get() : defaultValue.invoke();
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @Nullable
    /* renamed from: d */
    public static final <T> T m164545d(@NotNull Optional<T> optional) {
        C35645f0.m144276p(optional, "<this>");
        return (T) optional.orElse(null);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: e */
    public static final <T, C extends Collection<? super T>> C m164546e(@NotNull Optional<T> optional, @NotNull C destination) {
        C35645f0.m144276p(optional, "<this>");
        C35645f0.m144276p(destination, "destination");
        if (optional.isPresent()) {
            Object obj = optional.get();
            C35645f0.m144275o(obj, "get(...)");
            destination.add(obj);
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: f */
    public static final <T> List<T> m164547f(@NotNull Optional<? extends T> optional) {
        C35645f0.m144276p(optional, "<this>");
        return optional.isPresent() ? C35378g0.m142517l(optional.get()) : C35381h0.m142535J();
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: g */
    public static final <T> Set<T> m164548g(@NotNull Optional<? extends T> optional) {
        C35645f0.m144276p(optional, "<this>");
        return optional.isPresent() ? C35421u1.m143431f(optional.get()) : C35424v1.m143436k();
    }
}
