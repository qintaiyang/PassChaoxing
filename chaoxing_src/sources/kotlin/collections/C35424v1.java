package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35424v1 extends C35421u1 {
    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: i */
    public static final <E> Set<E> m143434i(int i11, @InterfaceC35330b InterfaceC39210l<? super Set<E>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        Set setM143430e = C35421u1.m143430e(i11);
        builderAction.invoke(setM143430e);
        return C35421u1.m143426a(setM143430e);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: j */
    public static final <E> Set<E> m143435j(@InterfaceC35330b InterfaceC39210l<? super Set<E>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        Set setM143429d = C35421u1.m143429d();
        builderAction.invoke(setM143429d);
        return C35421u1.m143426a(setM143429d);
    }

    @NotNull
    /* renamed from: k */
    public static <T> Set<T> m143436k() {
        return EmptySet.INSTANCE;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: l */
    public static final <T> HashSet<T> m143437l() {
        return new HashSet<>();
    }

    @NotNull
    /* renamed from: m */
    public static final <T> HashSet<T> m143438m(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return (HashSet) C35340a0.m142408zy(elements, new HashSet(C35388j1.m142584j(elements.length)));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: n */
    public static final <T> LinkedHashSet<T> m143439n() {
        return new LinkedHashSet<>();
    }

    @NotNull
    /* renamed from: o */
    public static <T> LinkedHashSet<T> m143440o(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return (LinkedHashSet) C35340a0.m142408zy(elements, new LinkedHashSet(C35388j1.m142584j(elements.length)));
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: p */
    public static final <T> Set<T> m143441p() {
        return new LinkedHashSet();
    }

    @NotNull
    /* renamed from: q */
    public static final <T> Set<T> m143442q(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return (Set) C35340a0.m142408zy(elements, new LinkedHashSet(C35388j1.m142584j(elements.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: r */
    public static final <T> Set<T> m143443r(@NotNull Set<? extends T> set) {
        C35645f0.m144276p(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : C35421u1.m143431f(set.iterator().next()) : m143436k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: s */
    public static final <T> Set<T> m143444s(Set<? extends T> set) {
        return set == 0 ? m143436k() : set;
    }

    @NotNull
    /* renamed from: u */
    public static <T> Set<T> m143446u(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return C35340a0.m142313wz(elements);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: v */
    public static final <T> Set<T> m143447v(@Nullable T t11) {
        return t11 != null ? C35421u1.m143431f(t11) : m143436k();
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: w */
    public static final <T> Set<T> m143448w(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return (Set) C35340a0.m141684db(elements, new LinkedHashSet());
    }

    @InterfaceC35063f
    /* renamed from: t */
    public static final <T> Set<T> m143445t() {
        return m143436k();
    }
}
