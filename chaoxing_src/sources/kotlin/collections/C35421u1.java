package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35421u1 {
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: a */
    public static <E> Set<E> m143426a(@NotNull Set<E> builder) {
        C35645f0.m144276p(builder, "builder");
        return ((SetBuilder) builder).build();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: b */
    public static final <E> Set<E> m143427b(int i11, InterfaceC39210l<? super Set<E>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        Set setM143430e = m143430e(i11);
        builderAction.invoke(setM143430e);
        return m143426a(setM143430e);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: c */
    public static final <E> Set<E> m143428c(InterfaceC39210l<? super Set<E>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        Set setM143429d = m143429d();
        builderAction.invoke(setM143429d);
        return m143426a(setM143429d);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: d */
    public static <E> Set<E> m143429d() {
        return new SetBuilder();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: e */
    public static <E> Set<E> m143430e(int i11) {
        return new SetBuilder(i11);
    }

    @NotNull
    /* renamed from: g */
    public static final <T> TreeSet<T> m143432g(@NotNull Comparator<? super T> comparator, @NotNull T... elements) {
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(elements, "elements");
        return (TreeSet) C35340a0.m142408zy(elements, new TreeSet(comparator));
    }

    @NotNull
    /* renamed from: h */
    public static final <T> TreeSet<T> m143433h(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return (TreeSet) C35340a0.m142408zy(elements, new TreeSet());
    }

    @NotNull
    /* renamed from: f */
    public static <T> Set<T> m143431f(T t11) {
        Set<T> setSingleton = Collections.singleton(t11);
        C35645f0.m144275o(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
