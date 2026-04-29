package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_Sets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n865#2,2:141\n855#2,2:143\n1#3:145\n*S KotlinDebug\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n*L\n29#1:141,2\n53#1:143,2\n*E\n"})
/* renamed from: kotlin.collections.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35427w1 extends C35424v1 {
    @NotNull
    /* renamed from: A */
    public static final <T> Set<T> m143449A(@NotNull Set<? extends T> set, @NotNull T[] elements) {
        C35645f0.m144276p(set, "<this>");
        C35645f0.m144276p(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        C35396m0.m142716M0(linkedHashSet, elements);
        return linkedHashSet;
    }

    @InterfaceC35063f
    /* renamed from: B */
    public static final <T> Set<T> m143450B(Set<? extends T> set, T t11) {
        C35645f0.m144276p(set, "<this>");
        return m143457y(set, t11);
    }

    @NotNull
    /* renamed from: C */
    public static <T> Set<T> m143451C(@NotNull Set<? extends T> set, @NotNull Iterable<? extends T> elements) {
        int size;
        C35645f0.m144276p(set, "<this>");
        C35645f0.m144276p(elements, "elements");
        Integer numM142571e0 = C35384i0.m142571e0(elements);
        if (numM142571e0 != null) {
            size = set.size() + numM142571e0.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(C35388j1.m142584j(size));
        linkedHashSet.addAll(set);
        C35396m0.m142729s0(linkedHashSet, elements);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: D */
    public static <T> Set<T> m143452D(@NotNull Set<? extends T> set, T t11) {
        C35645f0.m144276p(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C35388j1.m142584j(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t11);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: E */
    public static final <T> Set<T> m143453E(@NotNull Set<? extends T> set, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(set, "<this>");
        C35645f0.m144276p(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C35388j1.m142584j(set.size() * 2));
        linkedHashSet.addAll(set);
        C35396m0.m142730t0(linkedHashSet, elements);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: F */
    public static final <T> Set<T> m143454F(@NotNull Set<? extends T> set, @NotNull T[] elements) {
        C35645f0.m144276p(set, "<this>");
        C35645f0.m144276p(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C35388j1.m142584j(set.size() + elements.length));
        linkedHashSet.addAll(set);
        C35396m0.m142731u0(linkedHashSet, elements);
        return linkedHashSet;
    }

    @InterfaceC35063f
    /* renamed from: G */
    public static final <T> Set<T> m143455G(Set<? extends T> set, T t11) {
        C35645f0.m144276p(set, "<this>");
        return m143452D(set, t11);
    }

    @NotNull
    /* renamed from: x */
    public static <T> Set<T> m143456x(@NotNull Set<? extends T> set, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(set, "<this>");
        C35645f0.m144276p(elements, "elements");
        Collection<?> collectionM142732v0 = C35396m0.m142732v0(elements);
        if (collectionM142732v0.isEmpty()) {
            return C35411r0.m143313f6(set);
        }
        if (!(collectionM142732v0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM142732v0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (T t11 : set) {
            if (!((Set) collectionM142732v0).contains(t11)) {
                linkedHashSet2.add(t11);
            }
        }
        return linkedHashSet2;
    }

    @NotNull
    /* renamed from: y */
    public static <T> Set<T> m143457y(@NotNull Set<? extends T> set, T t11) {
        C35645f0.m144276p(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C35388j1.m142584j(set.size()));
        boolean z11 = false;
        for (T t12 : set) {
            boolean z12 = true;
            if (!z11 && C35645f0.m144267g(t12, t11)) {
                z11 = true;
                z12 = false;
            }
            if (z12) {
                linkedHashSet.add(t12);
            }
        }
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: z */
    public static final <T> Set<T> m143458z(@NotNull Set<? extends T> set, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(set, "<this>");
        C35645f0.m144276p(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        C35396m0.m142715L0(linkedHashSet, elements);
        return linkedHashSet;
    }
}
