package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ncollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1208#2,2:96\n1238#2,4:98\n1#3:102\n*S KotlinDebug\n*F\n+ 1 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n*L\n22#1:96,2\n22#1:98,4\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36551a {
    /* renamed from: b */
    public static final int m149113b(int i11) {
        if (i11 < 3) {
            return 3;
        }
        return i11 + (i11 / 3) + 1;
    }

    /* renamed from: a */
    public static final <T> void m149112a(@NotNull Collection<T> collection, @Nullable T t11) {
        C35645f0.m144276p(collection, "<this>");
        if (t11 != null) {
            collection.add(t11);
        }
    }

    @NotNull
    /* renamed from: c */
    public static final <T> List<T> m149114c(@NotNull ArrayList<T> arrayList) {
        C35645f0.m144276p(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return C35381h0.m142535J();
        }
        if (size == 1) {
            return C35378g0.m142517l(C35411r0.m143185G2(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public static final <K> Map<K, Integer> m149115d(@NotNull Iterable<? extends K> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends K> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i11));
            i11++;
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: e */
    public static final <K, V> HashMap<K, V> m149116e(int i11) {
        return new HashMap<>(m149113b(i11));
    }

    @NotNull
    /* renamed from: f */
    public static final <E> HashSet<E> m149117f(int i11) {
        return new HashSet<>(m149113b(i11));
    }

    @NotNull
    /* renamed from: g */
    public static final <E> LinkedHashSet<E> m149118g(int i11) {
        return new LinkedHashSet<>(m149113b(i11));
    }
}
