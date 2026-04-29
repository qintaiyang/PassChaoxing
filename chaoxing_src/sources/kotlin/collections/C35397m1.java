package kotlin.collections;

import j50.InterfaceC35062e;
import j50.InterfaceC35063f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36586s0;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import p001a0.AbstractC0000a;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_Maps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,671:1\n97#1,5:672\n112#1,5:677\n153#1,3:682\n144#1:685\n216#1:686\n217#1:688\n145#1:689\n216#1:690\n217#1:692\n1#2:687\n1#2:691\n1969#3,14:693\n1999#3,14:707\n2393#3,14:721\n2423#3,14:735\n1878#3,3:749\n*S KotlinDebug\n*F\n+ 1 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n77#1:672,5\n90#1:677,5\n126#1:682,3\n136#1:685\n136#1:686\n136#1:688\n136#1:689\n144#1:690\n144#1:692\n136#1:687\n238#1:693,14\n256#1:707,14\n436#1:721,14\n454#1:735,14\n651#1:749,3\n*E\n"})
/* renamed from: kotlin.collections.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35397m1 extends C35394l1 {
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: A1 */
    public static final <K, V> Float m142737A1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Float> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = selector.invoke((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, selector.invoke((Object) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: B1 */
    public static final <K, V, R> R m142738B1(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke((Object) it.next());
        while (it.hasNext()) {
            Object obj2 = (R) selector.invoke((Object) it.next());
            if (comparator.compare(obj, obj2) > 0) {
                obj = (R) obj2;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: C1 */
    public static final <K, V, R> R m142739C1(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object obj = (R) selector.invoke((Object) it.next());
        while (it.hasNext()) {
            Object obj2 = (R) selector.invoke((Object) it.next());
            if (comparator.compare(obj, obj2) > 0) {
                obj = (R) obj2;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: D1 */
    public static final <K, V> Map.Entry<K, V> m142740D1(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (Map.Entry) C35411r0.m143376s4(map.entrySet(), comparator);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    @InterfaceC35063f
    /* renamed from: E1 */
    public static final <K, V> Map.Entry<K, V> m142741E1(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (Map.Entry) C35411r0.m143381t4(map.entrySet(), comparator);
    }

    /* renamed from: F1 */
    public static final <K, V> boolean m142742F1(@NotNull Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return map.isEmpty();
    }

    /* renamed from: G1 */
    public static final <K, V> boolean m142743G1(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: H1 */
    public static final <K, V, M extends Map<? extends K, ? extends V>> M m142744H1(@NotNull M m11, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, C35487h2> action) {
        C35645f0.m144276p(m11, "<this>");
        C35645f0.m144276p(action, "action");
        Iterator<Map.Entry<K, V>> it = m11.entrySet().iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
        return m11;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: I1 */
    public static final <K, V, M extends Map<? extends K, ? extends V>> M m142745I1(@NotNull M m11, @NotNull InterfaceC39214p<? super Integer, ? super Map.Entry<? extends K, ? extends V>, C35487h2> action) {
        C35645f0.m144276p(m11, "<this>");
        C35645f0.m144276p(action, "action");
        Iterator<T> it = m11.entrySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            AbstractC0000a.b bVar = (Object) it.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            action.invoke(Integer.valueOf(i11), bVar);
            i11 = i12;
        }
        return m11;
    }

    @NotNull
    /* renamed from: J1 */
    public static <K, V> List<Pair<K, V>> m142746J1(@NotNull Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        if (map.size() == 0) {
            return C35381h0.m142535J();
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return C35381h0.m142535J();
        }
        Map.Entry<? extends K, ? extends V> next = it.next();
        if (!it.hasNext()) {
            return C35378g0.m142517l(new Pair(next.getKey(), next.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new Pair(next.getKey(), next.getValue()));
        do {
            Map.Entry<? extends K, ? extends V> next2 = it.next();
            arrayList.add(new Pair(next2.getKey(), next2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    /* renamed from: P0 */
    public static final <K, V> boolean m142747P0(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Q0 */
    public static final <K, V> boolean m142748Q0(@NotNull Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return !map.isEmpty();
    }

    /* renamed from: R0 */
    public static final <K, V> boolean m142749R0(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        if (map.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC35063f
    /* renamed from: S0 */
    public static final <K, V> Iterable<Map.Entry<K, V>> m142750S0(Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return map.entrySet();
    }

    @NotNull
    /* renamed from: T0 */
    public static <K, V> InterfaceC36625m<Map.Entry<K, V>> m142751T0(@NotNull Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return C35411r0.m143174E1(map.entrySet());
    }

    @InterfaceC35063f
    /* renamed from: U0 */
    public static final <K, V> int m142752U0(Map<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        return map.size();
    }

    /* renamed from: V0 */
    public static final <K, V> int m142753V0(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        if (map.isEmpty()) {
            return 0;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: W0 */
    public static final <K, V, R> R m142754W0(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        R rInvoke;
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(transform, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                rInvoke = null;
                break;
            }
            rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                break;
            }
        }
        if (rInvoke != null) {
            return rInvoke;
        }
        throw new NoSuchElementException("No element of the map was transformed to a non-null value.");
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: X0 */
    public static final <K, V, R> R m142755X0(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(transform, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: Y0 */
    public static final <K, V, R> List<R> m142756Y0(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, transform.invoke(it.next()));
        }
        return arrayList;
    }

    @InterfaceC38925j(name = "flatMapSequence")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Z0 */
    public static final <K, V, R> List<R> m142757Z0(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C35396m0.m142730t0(arrayList, transform.invoke(it.next()));
        }
        return arrayList;
    }

    @InterfaceC38925j(name = "flatMapSequenceTo")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: a1 */
    public static final <K, V, R, C extends Collection<? super R>> C m142758a1(@NotNull Map<? extends K, ? extends V> map, @NotNull C destination, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C35396m0.m142730t0(destination, transform.invoke(it.next()));
        }
        return destination;
    }

    @NotNull
    /* renamed from: b1 */
    public static final <K, V, R, C extends Collection<? super R>> C m142759b1(@NotNull Map<? extends K, ? extends V> map, @NotNull C destination, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(destination, transform.invoke(it.next()));
        }
        return destination;
    }

    @InterfaceC35062e
    /* renamed from: c1 */
    public static final <K, V> void m142760c1(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, C35487h2> action) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(action, "action");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
    }

    @NotNull
    /* renamed from: d1 */
    public static final <K, V, R> List<R> m142761d1(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e1 */
    public static final <K, V, R> List<R> m142762e1(@NotNull Map<? extends K, ? extends V> map, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f1 */
    public static final <K, V, R, C extends Collection<? super R>> C m142763f1(@NotNull Map<? extends K, ? extends V> map, @NotNull C destination, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                destination.add(rInvoke);
            }
        }
        return destination;
    }

    @NotNull
    /* renamed from: g1 */
    public static final <K, V, R, C extends Collection<? super R>> C m142764g1(@NotNull Map<? extends K, ? extends V> map, @NotNull C destination, @NotNull InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            destination.add(transform.invoke(it.next()));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: h1 */
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> m142765h1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        Map.Entry<K, V> entry;
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> entry2 = (Object) it.next();
            if (it.hasNext()) {
                R rInvoke = selector.invoke(entry2);
                do {
                    Map.Entry<K, V> entry3 = (Object) it.next();
                    R rInvoke2 = selector.invoke(entry3);
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        entry2 = entry3;
                        rInvoke = rInvoke2;
                    }
                } while (it.hasNext());
            }
            entry = entry2;
        } else {
            entry = null;
        }
        return entry;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    @InterfaceC35063f
    /* renamed from: i1 */
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> m142766i1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Map.Entry<K, V> entry = (Object) it.next();
        if (it.hasNext()) {
            R rInvoke = selector.invoke(entry);
            do {
                Map.Entry<K, V> entry2 = (Object) it.next();
                R rInvoke2 = selector.invoke(entry2);
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    entry = entry2;
                    rInvoke = rInvoke2;
                }
            } while (it.hasNext());
        }
        return entry;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: j1 */
    public static final <K, V> double m142767j1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Double> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, selector.invoke((Object) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: k1 */
    public static final <K, V> float m142768k1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Float> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, selector.invoke((Object) it.next()).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: l1 */
    public static final <K, V, R extends Comparable<? super R>> R m142769l1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = selector.invoke((Object) it.next());
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: m1 */
    public static final <K, V, R extends Comparable<? super R>> R m142770m1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = selector.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = selector.invoke((Object) it.next());
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: n1 */
    public static final <K, V> Double m142771n1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Double> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = selector.invoke((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, selector.invoke((Object) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: o1 */
    public static final <K, V> Float m142772o1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Float> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = selector.invoke((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, selector.invoke((Object) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: p1 */
    public static final <K, V, R> R m142773p1(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke((Object) it.next());
        while (it.hasNext()) {
            Object obj2 = (R) selector.invoke((Object) it.next());
            if (comparator.compare(obj, obj2) < 0) {
                obj = (R) obj2;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: q1 */
    public static final <K, V, R> R m142774q1(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object obj = (R) selector.invoke((Object) it.next());
        while (it.hasNext()) {
            Object obj2 = (R) selector.invoke((Object) it.next());
            if (comparator.compare(obj, obj2) < 0) {
                obj = (R) obj2;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: r1 */
    public static final <K, V> Map.Entry<K, V> m142775r1(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (Map.Entry) C35411r0.m143286a4(map.entrySet(), comparator);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    @InterfaceC35063f
    /* renamed from: s1 */
    public static final <K, V> Map.Entry<K, V> m142776s1(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (Map.Entry) C35411r0.m143291b4(map.entrySet(), comparator);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: t1 */
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> m142777t1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        Map.Entry<K, V> entry;
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> entry2 = (Object) it.next();
            if (it.hasNext()) {
                R rInvoke = selector.invoke(entry2);
                do {
                    Map.Entry<K, V> entry3 = (Object) it.next();
                    R rInvoke2 = selector.invoke(entry3);
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        entry2 = entry3;
                        rInvoke = rInvoke2;
                    }
                } while (it.hasNext());
            }
            entry = entry2;
        } else {
            entry = null;
        }
        return entry;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    @InterfaceC35063f
    /* renamed from: u1 */
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> m142778u1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Map.Entry<K, V> entry = (Object) it.next();
        if (it.hasNext()) {
            R rInvoke = selector.invoke(entry);
            do {
                Map.Entry<K, V> entry2 = (Object) it.next();
                R rInvoke2 = selector.invoke(entry2);
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    entry = entry2;
                    rInvoke = rInvoke2;
                }
            } while (it.hasNext());
        }
        return entry;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: v1 */
    public static final <K, V> double m142779v1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Double> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, selector.invoke((Object) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: w1 */
    public static final <K, V> float m142780w1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Float> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, selector.invoke((Object) it.next()).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: x1 */
    public static final <K, V, R extends Comparable<? super R>> R m142781x1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = selector.invoke((Object) it.next());
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: y1 */
    public static final <K, V, R extends Comparable<? super R>> R m142782y1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = selector.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = selector.invoke((Object) it.next());
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: z1 */
    public static final <K, V> Double m142783z1(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, Double> selector) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = selector.invoke((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, selector.invoke((Object) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }
}
