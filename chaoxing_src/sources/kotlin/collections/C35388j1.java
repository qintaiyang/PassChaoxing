package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMapsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
/* renamed from: kotlin.collections.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35388j1 extends C35385i1 {

    /* renamed from: a */
    public static final int f133434a = 1073741824;

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: d */
    public static <K, V> Map<K, V> m142578d(@NotNull Map<K, V> builder) {
        C35645f0.m144276p(builder, "builder");
        return ((MapBuilder) builder).build();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: e */
    public static final <K, V> Map<K, V> m142579e(int i11, InterfaceC39210l<? super Map<K, V>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        Map mapM142582h = m142582h(i11);
        builderAction.invoke(mapM142582h);
        return m142578d(mapM142582h);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: f */
    public static final <K, V> Map<K, V> m142580f(InterfaceC39210l<? super Map<K, V>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        Map mapM142581g = m142581g();
        builderAction.invoke(mapM142581g);
        return m142578d(mapM142581g);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: g */
    public static <K, V> Map<K, V> m142581g() {
        return new MapBuilder();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: h */
    public static <K, V> Map<K, V> m142582h(int i11) {
        return new MapBuilder(i11);
    }

    /* renamed from: i */
    public static final <K, V> V m142583i(@NotNull ConcurrentMap<K, V> concurrentMap, K k11, @NotNull InterfaceC39199a<? extends V> defaultValue) {
        C35645f0.m144276p(concurrentMap, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        V v11 = concurrentMap.get(k11);
        if (v11 != null) {
            return v11;
        }
        V vInvoke = defaultValue.invoke();
        V vPutIfAbsent = concurrentMap.putIfAbsent(k11, vInvoke);
        return vPutIfAbsent == null ? vInvoke : vPutIfAbsent;
    }

    @InterfaceC36762y0
    /* renamed from: j */
    public static int m142584j(int i11) {
        if (i11 < 0) {
            return i11;
        }
        if (i11 < 3) {
            return i11 + 1;
        }
        if (i11 < 1073741824) {
            return (int) ((i11 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    @NotNull
    /* renamed from: k */
    public static <K, V> Map<K, V> m142585k(@NotNull Pair<? extends K, ? extends V> pair) {
        C35645f0.m144276p(pair, "pair");
        Map<K, V> mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        C35645f0.m144275o(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: l */
    public static final <K, V> SortedMap<K, V> m142586l(@NotNull Comparator<? super K> comparator, @NotNull Pair<? extends K, ? extends V>... pairs) {
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(pairs, "pairs");
        TreeMap treeMap = new TreeMap(comparator);
        C35391k1.m142666y0(treeMap, pairs);
        return treeMap;
    }

    @NotNull
    /* renamed from: m */
    public static final <K extends Comparable<? super K>, V> SortedMap<K, V> m142587m(@NotNull Pair<? extends K, ? extends V>... pairs) {
        C35645f0.m144276p(pairs, "pairs");
        TreeMap treeMap = new TreeMap();
        C35391k1.m142666y0(treeMap, pairs);
        return treeMap;
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final Properties m142588n(Map<String, String> map) {
        C35645f0.m144276p(map, "<this>");
        Properties properties = new Properties();
        properties.putAll(map);
        return properties;
    }

    @NotNull
    /* renamed from: o */
    public static final <K, V> Map<K, V> m142589o(@NotNull Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> mapSingletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        C35645f0.m144275o(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final <K, V> Map<K, V> m142590p(Map<K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return m142589o(map);
    }

    @NotNull
    /* renamed from: q */
    public static final <K extends Comparable<? super K>, V> SortedMap<K, V> m142591q(@NotNull Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return new TreeMap(map);
    }

    @NotNull
    /* renamed from: r */
    public static <K, V> SortedMap<K, V> m142592r(@NotNull Map<? extends K, ? extends V> map, @NotNull Comparator<? super K> comparator) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        return treeMap;
    }
}
