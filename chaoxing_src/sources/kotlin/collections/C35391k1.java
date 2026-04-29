package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC35332b1;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMaps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,814:1\n413#1:824\n424#1:829\n521#1,6:834\n546#1,6:840\n1#2:815\n1252#3,4:816\n1252#3,4:820\n1252#3,4:825\n1252#3,4:830\n*S KotlinDebug\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n463#1:824\n478#1:829\n536#1:834,6\n561#1:840,6\n413#1:816,4\n424#1:820,4\n463#1:825,4\n478#1:830,4\n*E\n"})
/* renamed from: kotlin.collections.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35391k1 extends C35388j1 {
    @NotNull
    /* renamed from: A */
    public static final <K, V> Map<K, V> m142598A(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: A0 */
    public static final <K, V> void m142599A0(Map<K, V> map, K k11, V v11) {
        C35645f0.m144276p(map, "<this>");
        map.put(k11, v11);
    }

    @NotNull
    /* renamed from: B */
    public static final <K, V> Map<K, V> m142600B(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super K, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (predicate.invoke(entry.getKey()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: B0 */
    public static <K, V> Map<K, V> m142601B0(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m142645k0(m142603C0(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return m142667z();
        }
        if (size != 1) {
            return m142603C0(iterable, new LinkedHashMap(C35388j1.m142584j(collection.size())));
        }
        return C35388j1.m142585k((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    @NotNull
    /* renamed from: C */
    public static final <K, V> Map<K, V> m142602C(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (!predicate.invoke(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: C0 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m142603C0(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> iterable, @NotNull M destination) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        m142662w0(destination, iterable);
        return destination;
    }

    @NotNull
    /* renamed from: D */
    public static final <K, V, M extends Map<? super K, ? super V>> M m142604D(@NotNull Map<? extends K, ? extends V> map, @NotNull M destination, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (!predicate.invoke(entry).booleanValue()) {
                destination.put(entry.getKey(), entry.getValue());
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: D0 */
    public static <K, V> Map<K, V> m142605D0(@NotNull Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? m142617J0(map) : C35388j1.m142589o(map) : m142667z();
    }

    @NotNull
    /* renamed from: E */
    public static final <K, V, M extends Map<? super K, ? super V>> M m142606E(@NotNull Map<? extends K, ? extends V> map, @NotNull M destination, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                destination.put(entry.getKey(), entry.getValue());
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: E0 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m142607E0(@NotNull Map<? extends K, ? extends V> map, @NotNull M destination) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        destination.putAll(map);
        return destination;
    }

    @NotNull
    /* renamed from: F */
    public static final <K, V> Map<K, V> m142608F(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super V, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (predicate.invoke(entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: F0 */
    public static final <K, V> Map<K, V> m142609F0(@NotNull InterfaceC36625m<? extends Pair<? extends K, ? extends V>> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m142645k0(m142611G0(interfaceC36625m, new LinkedHashMap()));
    }

    @InterfaceC35063f
    /* renamed from: G */
    public static final <K, V> V m142610G(Map<? extends K, ? extends V> map, K k11) {
        C35645f0.m144276p(map, "<this>");
        return map.get(k11);
    }

    @NotNull
    /* renamed from: G0 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m142611G0(@NotNull InterfaceC36625m<? extends Pair<? extends K, ? extends V>> interfaceC36625m, @NotNull M destination) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        m142664x0(destination, interfaceC36625m);
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: H */
    public static final <K, V> V m142612H(Map<K, ? extends V> map, K k11, InterfaceC39199a<? extends V> defaultValue) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        V v11 = map.get(k11);
        return v11 == null ? defaultValue.invoke() : v11;
    }

    @NotNull
    /* renamed from: H0 */
    public static final <K, V> Map<K, V> m142613H0(@NotNull Pair<? extends K, ? extends V>[] pairArr) {
        C35645f0.m144276p(pairArr, "<this>");
        int length = pairArr.length;
        return length != 0 ? length != 1 ? m142615I0(pairArr, new LinkedHashMap(C35388j1.m142584j(pairArr.length))) : C35388j1.m142585k(pairArr[0]) : m142667z();
    }

    /* renamed from: I */
    public static final <K, V> V m142614I(@NotNull Map<K, ? extends V> map, K k11, @NotNull InterfaceC39199a<? extends V> defaultValue) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        V v11 = map.get(k11);
        return (v11 != null || map.containsKey(k11)) ? v11 : defaultValue.invoke();
    }

    @NotNull
    /* renamed from: I0 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m142615I0(@NotNull Pair<? extends K, ? extends V>[] pairArr, @NotNull M destination) {
        C35645f0.m144276p(pairArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        m142666y0(destination, pairArr);
        return destination;
    }

    /* renamed from: J */
    public static final <K, V> V m142616J(@NotNull Map<K, V> map, K k11, @NotNull InterfaceC39199a<? extends V> defaultValue) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        V v11 = map.get(k11);
        if (v11 != null) {
            return v11;
        }
        V vInvoke = defaultValue.invoke();
        map.put(k11, vInvoke);
        return vInvoke;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: J0 */
    public static <K, V> Map<K, V> m142617J0(@NotNull Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return new LinkedHashMap(map);
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: K */
    public static <K, V> V m142618K(@NotNull Map<K, ? extends V> map, K k11) {
        C35645f0.m144276p(map, "<this>");
        return (V) C35385i1.m142574a(map, k11);
    }

    @InterfaceC35063f
    /* renamed from: K0 */
    public static final <K, V> Pair<K, V> m142619K0(Map.Entry<? extends K, ? extends V> entry) {
        C35645f0.m144276p(entry, "<this>");
        return new Pair<>(entry.getKey(), entry.getValue());
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: L */
    public static final <K, V> HashMap<K, V> m142620L() {
        return new HashMap<>();
    }

    @NotNull
    /* renamed from: M */
    public static <K, V> HashMap<K, V> m142621M(@NotNull Pair<? extends K, ? extends V>... pairs) {
        C35645f0.m144276p(pairs, "pairs");
        HashMap<K, V> map = new HashMap<>(C35388j1.m142584j(pairs.length));
        m142666y0(map, pairs);
        return map;
    }

    /* JADX WARN: Incorrect types in method signature: <M::Ljava/util/Map<**>;:TR;R:Ljava/lang/Object;>(TM;Lq50/a<+TR;>;)TR; */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: N */
    public static final Object m142622N(Map map, InterfaceC39199a defaultValue) {
        C35645f0.m144276p(defaultValue, "defaultValue");
        return map.isEmpty() ? defaultValue.invoke() : map;
    }

    @InterfaceC35063f
    /* renamed from: O */
    public static final <K, V> boolean m142623O(Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return !map.isEmpty();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: P */
    public static final <K, V> boolean m142624P(Map<? extends K, ? extends V> map) {
        return map == null || map.isEmpty();
    }

    @InterfaceC35063f
    /* renamed from: Q */
    public static final <K, V> Iterator<Map.Entry<K, V>> m142625Q(Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return map.entrySet().iterator();
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: R */
    public static final <K, V> LinkedHashMap<K, V> m142626R() {
        return new LinkedHashMap<>();
    }

    @NotNull
    /* renamed from: S */
    public static final <K, V> LinkedHashMap<K, V> m142627S(@NotNull Pair<? extends K, ? extends V>... pairs) {
        C35645f0.m144276p(pairs, "pairs");
        return (LinkedHashMap) m142615I0(pairs, new LinkedHashMap(C35388j1.m142584j(pairs.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: T */
    public static final <K, V, R> Map<R, V> m142628T(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C35388j1.m142584j(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            linkedHashMap.put(transform.invoke(entry), entry.getValue());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: U */
    public static final <K, V, R, M extends Map<? super R, ? super V>> M m142629U(@NotNull Map<? extends K, ? extends V> map, @NotNull M destination, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            destination.put(transform.invoke(entry), entry.getValue());
        }
        return destination;
    }

    @NotNull
    /* renamed from: W */
    public static <K, V> Map<K, V> m142631W(@NotNull Pair<? extends K, ? extends V>... pairs) {
        C35645f0.m144276p(pairs, "pairs");
        return pairs.length > 0 ? m142615I0(pairs, new LinkedHashMap(C35388j1.m142584j(pairs.length))) : m142667z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: X */
    public static final <K, V, R> Map<K, R> m142632X(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C35388j1.m142584j(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            linkedHashMap.put(entry.getKey(), transform.invoke(entry));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: Y */
    public static final <K, V, R, M extends Map<? super K, ? super R>> M m142633Y(@NotNull Map<? extends K, ? extends V> map, @NotNull M destination, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            destination.put(entry.getKey(), transform.invoke(entry));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: Z */
    public static final <K, V> Map<K, V> m142634Z(@NotNull Map<? extends K, ? extends V> map, @NotNull Iterable<? extends K> keys) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(keys, "keys");
        Map mapM142617J0 = m142617J0(map);
        C35396m0.m142713J0(mapM142617J0.keySet(), keys);
        return m142645k0(mapM142617J0);
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: a0 */
    public static final <K, V> Map<K, V> m142635a0(@NotNull Map<? extends K, ? extends V> map, K k11) {
        C35645f0.m144276p(map, "<this>");
        Map mapM142617J0 = m142617J0(map);
        mapM142617J0.remove(k11);
        return m142645k0(mapM142617J0);
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: b0 */
    public static final <K, V> Map<K, V> m142636b0(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC36625m<? extends K> keys) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(keys, "keys");
        Map mapM142617J0 = m142617J0(map);
        C35396m0.m142715L0(mapM142617J0.keySet(), keys);
        return m142645k0(mapM142617J0);
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: c0 */
    public static final <K, V> Map<K, V> m142637c0(@NotNull Map<? extends K, ? extends V> map, @NotNull K[] keys) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(keys, "keys");
        Map mapM142617J0 = m142617J0(map);
        C35396m0.m142716M0(mapM142617J0.keySet(), keys);
        return m142645k0(mapM142617J0);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: d0 */
    public static final <K, V> void m142638d0(Map<K, V> map, Iterable<? extends K> keys) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(keys, "keys");
        C35396m0.m142713J0(map.keySet(), keys);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: e0 */
    public static final <K, V> void m142639e0(Map<K, V> map, K k11) {
        C35645f0.m144276p(map, "<this>");
        map.remove(k11);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: f0 */
    public static final <K, V> void m142640f0(Map<K, V> map, InterfaceC36625m<? extends K> keys) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(keys, "keys");
        C35396m0.m142715L0(map.keySet(), keys);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: g0 */
    public static final <K, V> void m142641g0(Map<K, V> map, K[] keys) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(keys, "keys");
        C35396m0.m142716M0(map.keySet(), keys);
    }

    @InterfaceC38925j(name = "mutableIterator")
    @InterfaceC35063f
    /* renamed from: h0 */
    public static final <K, V> Iterator<Map.Entry<K, V>> m142642h0(Map<K, V> map) {
        C35645f0.m144276p(map, "<this>");
        return map.entrySet().iterator();
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: i0 */
    public static final <K, V> Map<K, V> m142643i0() {
        return new LinkedHashMap();
    }

    @NotNull
    /* renamed from: j0 */
    public static <K, V> Map<K, V> m142644j0(@NotNull Pair<? extends K, ? extends V>... pairs) {
        C35645f0.m144276p(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C35388j1.m142584j(pairs.length));
        m142666y0(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: k0 */
    public static final <K, V> Map<K, V> m142645k0(@NotNull Map<K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : C35388j1.m142589o(map) : m142667z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: l0 */
    public static final <K, V> Map<K, V> m142646l0(Map<K, ? extends V> map) {
        return map == 0 ? m142667z() : map;
    }

    @NotNull
    /* renamed from: m0 */
    public static final <K, V> Map<K, V> m142647m0(@NotNull Map<? extends K, ? extends V> map, @NotNull Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        if (map.isEmpty()) {
            return m142601B0(pairs);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        m142662w0(linkedHashMap, pairs);
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: n0 */
    public static <K, V> Map<K, V> m142648n0(@NotNull Map<? extends K, ? extends V> map, @NotNull Map<? extends K, ? extends V> map2) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: o0 */
    public static <K, V> Map<K, V> m142649o0(@NotNull Map<? extends K, ? extends V> map, @NotNull Pair<? extends K, ? extends V> pair) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pair, "pair");
        if (map.isEmpty()) {
            return C35388j1.m142585k(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: p0 */
    public static final <K, V> Map<K, V> m142650p0(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC36625m<? extends Pair<? extends K, ? extends V>> pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        m142664x0(linkedHashMap, pairs);
        return m142645k0(linkedHashMap);
    }

    @NotNull
    /* renamed from: q0 */
    public static final <K, V> Map<K, V> m142651q0(@NotNull Map<? extends K, ? extends V> map, @NotNull Pair<? extends K, ? extends V>[] pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        if (map.isEmpty()) {
            return m142613H0(pairs);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        m142666y0(linkedHashMap, pairs);
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: r0 */
    public static final <K, V> void m142652r0(Map<? super K, ? super V> map, Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        m142662w0(map, pairs);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: s */
    public static final <K, V> Map<K, V> m142653s(int i11, @InterfaceC35330b InterfaceC39210l<? super Map<K, V>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        Map mapM142582h = C35388j1.m142582h(i11);
        builderAction.invoke(mapM142582h);
        return C35388j1.m142578d(mapM142582h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: s0 */
    public static final <K, V> void m142654s0(Map<? super K, ? super V> map, Map<K, ? extends V> map2) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(map2, "map");
        map.putAll(map2);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: t */
    public static final <K, V> Map<K, V> m142655t(@InterfaceC35330b InterfaceC39210l<? super Map<K, V>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        Map mapM142581g = C35388j1.m142581g();
        builderAction.invoke(mapM142581g);
        return C35388j1.m142578d(mapM142581g);
    }

    @InterfaceC35063f
    /* renamed from: t0 */
    public static final <K, V> void m142656t0(Map<? super K, ? super V> map, Pair<? extends K, ? extends V> pair) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pair, "pair");
        map.put(pair.getFirst(), pair.getSecond());
    }

    @InterfaceC35063f
    /* renamed from: u */
    public static final <K, V> K m142657u(Map.Entry<? extends K, ? extends V> entry) {
        C35645f0.m144276p(entry, "<this>");
        return entry.getKey();
    }

    @InterfaceC35063f
    /* renamed from: u0 */
    public static final <K, V> void m142658u0(Map<? super K, ? super V> map, InterfaceC36625m<? extends Pair<? extends K, ? extends V>> pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        m142664x0(map, pairs);
    }

    @InterfaceC35063f
    /* renamed from: v */
    public static final <K, V> V m142659v(Map.Entry<? extends K, ? extends V> entry) {
        C35645f0.m144276p(entry, "<this>");
        return entry.getValue();
    }

    @InterfaceC35063f
    /* renamed from: v0 */
    public static final <K, V> void m142660v0(Map<? super K, ? super V> map, Pair<? extends K, ? extends V>[] pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        m142666y0(map, pairs);
    }

    @InterfaceC35063f
    /* renamed from: w */
    public static final <K, V> boolean m142661w(Map<? extends K, ? extends V> map, K k11) {
        C35645f0.m144276p(map, "<this>");
        return map.containsKey(k11);
    }

    /* renamed from: w0 */
    public static final <K, V> void m142662w0(@NotNull Map<? super K, ? super V> map, @NotNull Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            map.put(pair.component1(), pair.component2());
        }
    }

    @InterfaceC35063f
    /* renamed from: x */
    public static final <K> boolean m142663x(Map<? extends K, ?> map, K k11) {
        C35645f0.m144276p(map, "<this>");
        return map.containsKey(k11);
    }

    /* renamed from: x0 */
    public static final <K, V> void m142664x0(@NotNull Map<? super K, ? super V> map, @NotNull InterfaceC36625m<? extends Pair<? extends K, ? extends V>> pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            map.put(pair.component1(), pair.component2());
        }
    }

    @InterfaceC35063f
    /* renamed from: y */
    public static final <K, V> boolean m142665y(Map<K, ? extends V> map, V v11) {
        C35645f0.m144276p(map, "<this>");
        return map.containsValue(v11);
    }

    /* renamed from: y0 */
    public static final <K, V> void m142666y0(@NotNull Map<? super K, ? super V> map, @NotNull Pair<? extends K, ? extends V>[] pairs) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            map.put(pair.component1(), pair.component2());
        }
    }

    @NotNull
    /* renamed from: z */
    public static <K, V> Map<K, V> m142667z() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        C35645f0.m144274n(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    @InterfaceC35063f
    /* renamed from: z0 */
    public static final <K, V> V m142668z0(Map<? extends K, V> map, K k11) {
        C35645f0.m144276p(map, "<this>");
        return (V) C35679w0.m144480k(map).remove(k11);
    }

    @InterfaceC35063f
    /* renamed from: V */
    public static final <K, V> Map<K, V> m142630V() {
        return m142667z();
    }
}
