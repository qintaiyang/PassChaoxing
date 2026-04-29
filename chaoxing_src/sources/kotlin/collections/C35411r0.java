package kotlin.collections;

import androidx.activity.C0264s;
import c50.C3132g;
import j50.InterfaceC35062e;
import j50.InterfaceC35063f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import junit.framework.C35212b;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.C36649t1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36765z0;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.Random;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36699v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001a0.AbstractC0000a;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_Collections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,3794:1\n295#1,2:3795\n528#1,7:3797\n543#1,6:3804\n865#1,2:3811\n796#1:3813\n1878#1,2:3814\n797#1,2:3816\n1880#1:3818\n799#1:3819\n1878#1,3:3820\n817#1,2:3823\n855#1,2:3825\n1267#1,4:3835\n1236#1,4:3839\n1252#1,4:3843\n1299#1,4:3847\n1460#1,5:3851\n1475#1,5:3856\n1516#1,3:3861\n1519#1,3:3871\n1534#1,3:3874\n1537#1,3:3884\n1634#1,3:3901\n1604#1,4:3904\n1593#1:3908\n1878#1,2:3909\n1880#1:3912\n1594#1:3913\n1878#1,3:3914\n1625#1:3917\n1869#1:3918\n1870#1:3920\n1626#1:3921\n1869#1,2:3922\n1878#1,3:3924\n2967#1,3:3927\n2970#1,6:3931\n2992#1,3:3937\n2995#1,7:3941\n865#1,2:3948\n827#1:3950\n855#1,2:3951\n827#1:3953\n855#1,2:3954\n827#1:3956\n855#1,2:3957\n3516#1,8:3963\n3544#1,7:3971\n3575#1,10:3978\n1#2:3810\n1#2:3911\n1#2:3919\n1#2:3930\n1#2:3940\n37#3:3827\n36#3,3:3828\n37#3:3831\n36#3,3:3832\n382#4,7:3864\n382#4,7:3877\n382#4,7:3887\n382#4,7:3894\n32#5,2:3959\n32#5,2:3961\n*S KotlinDebug\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n174#1:3795,2\n184#1:3797,7\n194#1:3804,6\n774#1:3811,2\n785#1:3813\n785#1:3814,2\n785#1:3816,2\n785#1:3818\n785#1:3819\n796#1:3820,3\n808#1:3823,2\n827#1:3825,2\n1194#1:3835,4\n1209#1:3839,4\n1223#1:3843,4\n1286#1:3847,4\n1374#1:3851,5\n1387#1:3856,5\n1491#1:3861,3\n1491#1:3871,3\n1504#1:3874,3\n1504#1:3884,3\n1563#1:3901,3\n1573#1:3904,4\n1583#1:3908\n1583#1:3909,2\n1583#1:3912\n1583#1:3913\n1593#1:3914,3\n1617#1:3917\n1617#1:3918\n1617#1:3920\n1617#1:3921\n1625#1:3922,2\n2767#1:3924,3\n3067#1:3927,3\n3067#1:3931,6\n3084#1:3937,3\n3084#1:3941,7\n3254#1:3948,2\n3262#1:3950\n3262#1:3951,2\n3272#1:3953\n3272#1:3954,2\n3282#1:3956\n3282#1:3957,2\n3505#1:3963,8\n3533#1:3971,7\n3562#1:3978,10\n1583#1:3911\n1617#1:3919\n3067#1:3930\n3084#1:3940\n1042#1:3827\n1042#1:3828,3\n1089#1:3831\n1089#1:3832,3\n1491#1:3864,7\n1504#1:3877,7\n1518#1:3887,7\n1536#1:3894,7\n3450#1:3959,2\n3492#1:3961,2\n*E\n"})
/* renamed from: kotlin.collections.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35411r0 extends C35402o0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,731:1\n3635#2:732\n*E\n"})
    /* renamed from: kotlin.collections.r0$a */
    public static final class a<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ Iterable f133463a;

        public a(Iterable iterable) {
            this.f133463a = iterable;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            return this.f133463a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\n_Collections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt$groupingBy$1\n*L\n1#1,3794:1\n*E\n"})
    /* renamed from: kotlin.collections.r0$b */
    public static final class b<K, T> implements InterfaceC35423v0<T, K> {

        /* renamed from: a */
        public final /* synthetic */ Iterable<T> f133464a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<T, K> f133465b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends K> interfaceC39210l) {
            this.f133464a = iterable;
            this.f133465b = interfaceC39210l;
        }

        @Override // kotlin.collections.InterfaceC35423v0
        /* renamed from: a */
        public K mo142410a(T t11) {
            return this.f133465b.invoke(t11);
        }

        @Override // kotlin.collections.InterfaceC35423v0
        /* renamed from: b */
        public Iterator<T> mo142411b() {
            return this.f133464a.iterator();
        }
    }

    /* renamed from: A1 */
    public static <T> boolean m143154A1(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: A2 */
    public static final <T, C extends Collection<? super T>> C m143155A2(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : iterable) {
            if (predicate.invoke(t11).booleanValue()) {
                destination.add(t11);
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: A3 */
    public static <T> T m143156A3(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* renamed from: A4 */
    public static final <T> boolean m143157A4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: A5 */
    public static final <T> Set<T> m143158A5(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> other) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(other, "other");
        Set<T> setM143308e6 = m143308e6(iterable);
        C35396m0.m142713J0(setM143308e6, other);
        return setM143308e6;
    }

    /* renamed from: B1 */
    public static final <T> boolean m143159B1(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable instanceof Collection ? !((Collection) iterable).isEmpty() : iterable.iterator().hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @InterfaceC35063f
    /* renamed from: B2 */
    public static final <T> T m143160B2(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : iterable) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @Nullable
    /* renamed from: B3 */
    public static final <T> T m143161B3(@NotNull List<? extends T> list, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (predicate.invoke(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: B4 */
    public static final <T, C extends Iterable<? extends T>> C m143162B4(@NotNull C c11, @NotNull InterfaceC39210l<? super T, C35487h2> action) {
        C35645f0.m144276p(c11, "<this>");
        C35645f0.m144276p(action, "action");
        Iterator<T> it = c11.iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
        return c11;
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: B5 */
    public static final <T> int m143163B5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Integer> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += selector.invoke(it.next()).intValue();
        }
        return iIntValue;
    }

    /* renamed from: C1 */
    public static final <T> boolean m143164C1(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @InterfaceC35063f
    /* renamed from: C2 */
    public static final <T> T m143165C2(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        for (T t12 : iterable) {
            if (predicate.invoke(t12).booleanValue()) {
                t11 = t12;
            }
        }
        return t11;
    }

    @NotNull
    /* renamed from: C3 */
    public static <T, R> List<R> m143166C3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: C4 */
    public static final <T, C extends Iterable<? extends T>> C m143167C4(@NotNull C c11, @NotNull InterfaceC39214p<? super Integer, ? super T, C35487h2> action) {
        C35645f0.m144276p(c11, "<this>");
        C35645f0.m144276p(action, "action");
        int i11 = 0;
        for (T t11 : c11) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            action.invoke(Integer.valueOf(i11), t11);
            i11 = i12;
        }
        return c11;
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: C5 */
    public static final <T> double m143168C5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += selector.invoke(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: D1 */
    public static final <T> Iterable<T> m143169D1(Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @InterfaceC35063f
    /* renamed from: D2 */
    public static final <T> T m143170D2(List<? extends T> list, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (predicate.invoke(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: D3 */
    public static final <T, R> List<R> m143171D3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterable, 10));
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            arrayList.add(transform.invoke(Integer.valueOf(i11), t11));
            i11 = i12;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: D4 */
    public static final <T> Pair<List<T>, List<T>> m143172D4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t11 : iterable) {
            if (predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
            } else {
                arrayList2.add(t11);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    @InterfaceC38925j(name = "sumOfByte")
    /* renamed from: D5 */
    public static final int m143173D5(@NotNull Iterable<Byte> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Byte> it = iterable.iterator();
        int iByteValue = 0;
        while (it.hasNext()) {
            iByteValue += it.next().byteValue();
        }
        return iByteValue;
    }

    @NotNull
    /* renamed from: E1 */
    public static <T> InterfaceC36625m<T> m143174E1(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return new a(iterable);
    }

    /* renamed from: E2 */
    public static <T> T m143175E2(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m143185G2((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    @NotNull
    /* renamed from: E3 */
    public static final <T, R> List<R> m143176E3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            R rInvoke = transform.invoke(Integer.valueOf(i11), t11);
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
            i11 = i12;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: E4 */
    public static <T> List<T> m143177E4(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(elements, "elements");
        if (iterable instanceof Collection) {
            return m143197I4((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        C35396m0.m142729s0(arrayList, iterable);
        C35396m0.m142729s0(arrayList, elements);
        return arrayList;
    }

    @InterfaceC38925j(name = "sumOfDouble")
    /* renamed from: E5 */
    public static final double m143178E5(@NotNull Iterable<Double> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: F1 */
    public static final <T, K, V> Map<K, V> m143179F1(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(iterable, 10)), 16));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(it.next());
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* renamed from: F2 */
    public static final <T> T m143180F2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : iterable) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: F3 */
    public static final <T, R, C extends Collection<? super R>> C m143181F3(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            R rInvoke = transform.invoke(Integer.valueOf(i11), t11);
            if (rInvoke != null) {
                destination.add(rInvoke);
            }
            i11 = i12;
        }
        return destination;
    }

    @NotNull
    /* renamed from: F4 */
    public static <T> List<T> m143182F4(@NotNull Iterable<? extends T> iterable, T t11) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m143202J4((Collection) iterable, t11);
        }
        ArrayList arrayList = new ArrayList();
        C35396m0.m142729s0(arrayList, iterable);
        arrayList.add(t11);
        return arrayList;
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: F5 */
    public static final <T> double m143183F5(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += selector.invoke(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: G1 */
    public static final <T, K> Map<K, T> m143184G1(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(iterable, 10)), 16));
        for (T t11 : iterable) {
            linkedHashMap.put(keySelector.invoke(t11), t11);
        }
        return linkedHashMap;
    }

    /* renamed from: G2 */
    public static <T> T m143185G2(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    @NotNull
    /* renamed from: G3 */
    public static final <T, R, C extends Collection<? super R>> C m143186G3(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            destination.add(transform.invoke(Integer.valueOf(i11), t11));
            i11 = i12;
        }
        return destination;
    }

    @NotNull
    /* renamed from: G4 */
    public static final <T> List<T> m143187G4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(elements, "elements");
        ArrayList arrayList = new ArrayList();
        C35396m0.m142729s0(arrayList, iterable);
        C35396m0.m142730t0(arrayList, elements);
        return arrayList;
    }

    @InterfaceC38925j(name = "sumOfFloat")
    /* renamed from: G5 */
    public static final float m143188G5(@NotNull Iterable<Float> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += it.next().floatValue();
        }
        return fFloatValue;
    }

    @NotNull
    /* renamed from: H1 */
    public static final <T, K, V> Map<K, V> m143189H1(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(iterable, 10)), 16));
        for (T t11 : iterable) {
            linkedHashMap.put(keySelector.invoke(t11), valueTransform.invoke(t11));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: H2 */
    public static final <T, R> R m143190H2(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends R> transform) {
        R rInvoke;
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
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
        throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
    }

    @NotNull
    /* renamed from: H3 */
    public static final <T, R> List<R> m143191H3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: H4 */
    public static final <T> List<T> m143192H4(@NotNull Iterable<? extends T> iterable, @NotNull T[] elements) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(elements, "elements");
        if (iterable instanceof Collection) {
            return m143212L4((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        C35396m0.m142729s0(arrayList, iterable);
        C35396m0.m142731u0(arrayList, elements);
        return arrayList;
    }

    @InterfaceC38925j(name = "sumOfInt")
    /* renamed from: H5 */
    public static int m143193H5(@NotNull Iterable<Integer> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: I1 */
    public static final <T, K, M extends Map<? super K, ? super T>> M m143194I1(@NotNull Iterable<? extends T> iterable, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (T t11 : iterable) {
            destination.put(keySelector.invoke(t11), t11);
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: I2 */
    public static final <T, R> R m143195I2(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: I3 */
    public static final <T, R, C extends Collection<? super R>> C m143196I3(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                destination.add(rInvoke);
            }
        }
        return destination;
    }

    @NotNull
    /* renamed from: I4 */
    public static <T> List<T> m143197I4(@NotNull Collection<? extends T> collection, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C35396m0.m142729s0(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: I5 */
    public static final <T> int m143198I5(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Integer> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += selector.invoke(it.next()).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: J1 */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M m143199J1(@NotNull Iterable<? extends T> iterable, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (T t11 : iterable) {
            destination.put(keySelector.invoke(t11), valueTransform.invoke(t11));
        }
        return destination;
    }

    @Nullable
    /* renamed from: J2 */
    public static <T> T m143200J2(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @NotNull
    /* renamed from: J3 */
    public static final <T, R, C extends Collection<? super R>> C m143201J3(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(transform.invoke(it.next()));
        }
        return destination;
    }

    @NotNull
    /* renamed from: J4 */
    public static <T> List<T> m143202J4(@NotNull Collection<? extends T> collection, T t11) {
        C35645f0.m144276p(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t11);
        return arrayList;
    }

    @InterfaceC38925j(name = "sumOfLong")
    /* renamed from: J5 */
    public static final long m143203J5(@NotNull Iterable<Long> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Long> it = iterable.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: K1 */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M m143204K1(@NotNull Iterable<? extends T> iterable, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(it.next());
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @Nullable
    /* renamed from: K2 */
    public static final <T> T m143205K2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : iterable) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: K3 */
    public static final <T, R extends Comparable<? super R>> T m143206K3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = selector.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = selector.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @NotNull
    /* renamed from: K4 */
    public static final <T> List<T> m143207K4(@NotNull Collection<? extends T> collection, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        ArrayList arrayList = new ArrayList(collection.size() + 10);
        arrayList.addAll(collection);
        C35396m0.m142730t0(arrayList, elements);
        return arrayList;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: K5 */
    public static final <T> long m143208K5(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Long> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += selector.invoke(it.next()).longValue();
        }
        return jLongValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: L1 */
    public static final <K, V> Map<K, V> m143209L1(@NotNull Iterable<? extends K> iterable, @NotNull InterfaceC39210l<? super K, ? extends V> valueSelector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(iterable, 10)), 16));
        for (K k11 : iterable) {
            linkedHashMap.put(k11, valueSelector.invoke(k11));
        }
        return linkedHashMap;
    }

    @Nullable
    /* renamed from: L2 */
    public static <T> T m143210L2(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: L3 */
    public static final <T, R extends Comparable<? super R>> T m143211L3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = selector.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = selector.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @NotNull
    /* renamed from: L4 */
    public static <T> List<T> m143212L4(@NotNull Collection<? extends T> collection, @NotNull T[] elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        ArrayList arrayList = new ArrayList(collection.size() + elements.length);
        arrayList.addAll(collection);
        C35396m0.m142731u0(arrayList, elements);
        return arrayList;
    }

    @InterfaceC38925j(name = "sumOfShort")
    /* renamed from: L5 */
    public static final int m143213L5(@NotNull Iterable<Short> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Short> it = iterable.iterator();
        int iShortValue = 0;
        while (it.hasNext()) {
            iShortValue += it.next().shortValue();
        }
        return iShortValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: M1 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m143214M1(@NotNull Iterable<? extends K> iterable, @NotNull M destination, @NotNull InterfaceC39210l<? super K, ? extends V> valueSelector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (K k11 : iterable) {
            destination.put(k11, valueSelector.invoke(k11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: M2 */
    public static final <T, R> List<R> m143215M2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, transform.invoke(it.next()));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: M3 */
    public static final <T> double m143216M3(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, selector.invoke(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC35063f
    /* renamed from: M4 */
    public static final <T> List<T> m143217M4(Iterable<? extends T> iterable, T t11) {
        C35645f0.m144276p(iterable, "<this>");
        return m143182F4(iterable, t11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: M5 */
    public static final <T> int m143218M5(Iterable<? extends T> iterable, InterfaceC39210l<? super T, C36649t1> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(it.next()).m149692q0());
        }
        return iM149667j;
    }

    @InterfaceC38925j(name = "averageOfByte")
    /* renamed from: N1 */
    public static final double m143219N1(@NotNull Iterable<Byte> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Byte> it = iterable.iterator();
        double dByteValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dByteValue += it.next().byteValue();
            i11++;
            if (i11 < 0) {
                C35381h0.m142552a0();
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dByteValue / i11;
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: N2 */
    public static final <T, R> List<R> m143220N2(Iterable<? extends T> iterable, InterfaceC39214p<? super Integer, ? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i11), t11));
            i11 = i12;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: N3 */
    public static final <T> float m143221N3(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, selector.invoke(it.next()).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC35063f
    /* renamed from: N4 */
    public static final <T> List<T> m143222N4(Collection<? extends T> collection, T t11) {
        C35645f0.m144276p(collection, "<this>");
        return m143202J4(collection, t11);
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: N5 */
    public static final <T> long m143223N5(Iterable<? extends T> iterable, InterfaceC39210l<? super T, C36760x1> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(it.next()).m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC38925j(name = "averageOfDouble")
    /* renamed from: O1 */
    public static final double m143224O1(@NotNull Iterable<Double> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
            i11++;
            if (i11 < 0) {
                C35381h0.m142552a0();
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dDoubleValue / i11;
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: O2 */
    public static final <T, R, C extends Collection<? super R>> C m143225O2(Iterable<? extends T> iterable, C destination, InterfaceC39214p<? super Integer, ? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i11), t11));
            i11 = i12;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: O3 */
    public static final <T, R extends Comparable<? super R>> R m143226O3(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = selector.invoke(it.next());
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: O4 */
    public static final <T> T m143227O4(Collection<? extends T> collection) {
        C35645f0.m144276p(collection, "<this>");
        return (T) m143232P4(collection, Random.Default);
    }

    @NotNull
    /* renamed from: O5 */
    public static <T> List<T> m143228O5(@NotNull Iterable<? extends T> iterable, int i11) {
        C35645f0.m144276p(iterable, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (iterable instanceof Collection) {
            if (i11 >= ((Collection) iterable).size()) {
                return m143288a6(iterable);
            }
            if (i11 == 1) {
                return C35378g0.m142517l(m143175E2(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i11);
        Iterator<? extends T> it = iterable.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return C35381h0.m142547V(arrayList);
    }

    @InterfaceC38925j(name = "averageOfFloat")
    /* renamed from: P1 */
    public static final double m143229P1(@NotNull Iterable<Float> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        double dFloatValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dFloatValue += it.next().floatValue();
            i11++;
            if (i11 < 0) {
                C35381h0.m142552a0();
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dFloatValue / i11;
    }

    @InterfaceC38925j(name = "flatMapIndexedSequence")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: P2 */
    public static final <T, R> List<R> m143230P2(Iterable<? extends T> iterable, InterfaceC39214p<? super Integer, ? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            C35396m0.m142730t0(arrayList, transform.invoke(Integer.valueOf(i11), t11));
            i11 = i12;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: P3 */
    public static final <T, R extends Comparable<? super R>> R m143231P3(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = selector.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = selector.invoke(it.next());
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: P4 */
    public static final <T> T m143232P4(@NotNull Collection<? extends T> collection, @NotNull Random random) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) m143334k2(collection, random.nextInt(collection.size()));
    }

    @NotNull
    /* renamed from: P5 */
    public static <T> List<T> m143233P5(@NotNull List<? extends T> list, int i11) {
        C35645f0.m144276p(list, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int size = list.size();
        if (i11 >= size) {
            return m143288a6(list);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(m143385u3(list));
        }
        ArrayList arrayList = new ArrayList(i11);
        if (list instanceof RandomAccess) {
            for (int i12 = size - i11; i12 < size; i12++) {
                arrayList.add(list.get(i12));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i11);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    @InterfaceC38925j(name = "averageOfInt")
    /* renamed from: Q1 */
    public static final double m143234Q1(@NotNull Iterable<Integer> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        double dIntValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dIntValue += it.next().intValue();
            i11++;
            if (i11 < 0) {
                C35381h0.m142552a0();
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dIntValue / i11;
    }

    @InterfaceC38925j(name = "flatMapIndexedSequenceTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Q2 */
    public static final <T, R, C extends Collection<? super R>> C m143235Q2(Iterable<? extends T> iterable, C destination, InterfaceC39214p<? super Integer, ? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            C35396m0.m142730t0(destination, transform.invoke(Integer.valueOf(i11), t11));
            i11 = i12;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Q3 */
    public static final <T> Double m143236Q3(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = selector.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, selector.invoke(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Q4 */
    public static final <T> T m143237Q4(Collection<? extends T> collection) {
        C35645f0.m144276p(collection, "<this>");
        return (T) m143242R4(collection, Random.Default);
    }

    @NotNull
    /* renamed from: Q5 */
    public static final <T> List<T> m143238Q5(@NotNull List<? extends T> list, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        if (list.isEmpty()) {
            return C35381h0.m142535J();
        }
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (!predicate.invoke(listIterator.previous()).booleanValue()) {
                listIterator.next();
                int size = list.size() - listIterator.nextIndex();
                if (size == 0) {
                    return C35381h0.m142535J();
                }
                ArrayList arrayList = new ArrayList(size);
                while (listIterator.hasNext()) {
                    arrayList.add(listIterator.next());
                }
                return arrayList;
            }
        }
        return m143288a6(list);
    }

    @InterfaceC38925j(name = "averageOfLong")
    /* renamed from: R1 */
    public static final double m143239R1(@NotNull Iterable<Long> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Long> it = iterable.iterator();
        double dLongValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dLongValue += it.next().longValue();
            i11++;
            if (i11 < 0) {
                C35381h0.m142552a0();
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dLongValue / i11;
    }

    @InterfaceC38925j(name = "flatMapSequence")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: R2 */
    public static final <T, R> List<R> m143240R2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C35396m0.m142730t0(arrayList, transform.invoke(it.next()));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: R3 */
    public static final <T> Float m143241R3(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = selector.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, selector.invoke(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: R4 */
    public static final <T> T m143242R4(@NotNull Collection<? extends T> collection, @NotNull Random random) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(random, "random");
        if (collection.isEmpty()) {
            return null;
        }
        return (T) m143334k2(collection, random.nextInt(collection.size()));
    }

    @NotNull
    /* renamed from: R5 */
    public static final <T> List<T> m143243R5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t11 : iterable) {
            if (!predicate.invoke(t11).booleanValue()) {
                break;
            }
            arrayList.add(t11);
        }
        return arrayList;
    }

    @InterfaceC38925j(name = "averageOfShort")
    /* renamed from: S1 */
    public static final double m143244S1(@NotNull Iterable<Short> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Short> it = iterable.iterator();
        double dShortValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dShortValue += it.next().shortValue();
            i11++;
            if (i11 < 0) {
                C35381h0.m142552a0();
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dShortValue / i11;
    }

    @InterfaceC38925j(name = "flatMapSequenceTo")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: S2 */
    public static final <T, R, C extends Collection<? super R>> C m143245S2(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C35396m0.m142730t0(destination, transform.invoke(it.next()));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: S3 */
    public static final <T, R> R m143246S3(Iterable<? extends T> iterable, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke((T) it.next());
        while (it.hasNext()) {
            Object obj2 = (R) selector.invoke((T) it.next());
            if (comparator.compare(obj, obj2) < 0) {
                obj = (R) obj2;
            }
        }
        return (R) obj;
    }

    /* renamed from: S4 */
    public static final <S, T extends S> S m143247S4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        S next = it.next();
        while (it.hasNext()) {
            next = operation.invoke(next, it.next());
        }
        return next;
    }

    @NotNull
    /* renamed from: S5 */
    public static final boolean[] m143248S5(@NotNull Collection<Boolean> collection) {
        C35645f0.m144276p(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            zArr[i11] = it.next().booleanValue();
            i11++;
        }
        return zArr;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: T1 */
    public static final <T> List<List<T>> m143249T1(@NotNull Iterable<? extends T> iterable, int i11) {
        C35645f0.m144276p(iterable, "<this>");
        return m143328i6(iterable, i11, i11, true);
    }

    @NotNull
    /* renamed from: T2 */
    public static final <T, R, C extends Collection<? super R>> C m143250T2(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(destination, transform.invoke(it.next()));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: T3 */
    public static final <T, R> R m143251T3(Iterable<? extends T> iterable, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object obj = (R) selector.invoke((T) it.next());
        while (it.hasNext()) {
            Object obj2 = (R) selector.invoke((T) it.next());
            if (comparator.compare(obj, obj2) < 0) {
                obj = (R) obj2;
            }
        }
        return (R) obj;
    }

    /* renamed from: T4 */
    public static final <S, T extends S> S m143252T4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        S next = it.next();
        int i11 = 1;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            next = operation.invoke(Integer.valueOf(i11), next, it.next());
            i11 = i12;
        }
        return next;
    }

    @NotNull
    /* renamed from: T5 */
    public static final byte[] m143253T5(@NotNull Collection<Byte> collection) {
        C35645f0.m144276p(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator<Byte> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            bArr[i11] = it.next().byteValue();
            i11++;
        }
        return bArr;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: U1 */
    public static final <T, R> List<R> m143254U1(@NotNull Iterable<? extends T> iterable, int i11, @NotNull InterfaceC39210l<? super List<? extends T>, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        return m143333j6(iterable, i11, i11, true, transform);
    }

    /* renamed from: U2 */
    public static final <T, R> R m143255U2(@NotNull Iterable<? extends T> iterable, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r11 = operation.invoke(r11, it.next());
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: U3 */
    public static <T extends Comparable<? super T>> T m143256U3(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: U4 */
    public static final <S, T extends S> S m143257U4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        int i11 = 1;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            next = operation.invoke(Integer.valueOf(i11), next, it.next());
            i11 = i12;
        }
        return next;
    }

    @NotNull
    /* renamed from: U5 */
    public static final char[] m143258U5(@NotNull Collection<Character> collection) {
        C35645f0.m144276p(collection, "<this>");
        char[] cArr = new char[collection.size()];
        Iterator<Character> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            cArr[i11] = it.next().charValue();
            i11++;
        }
        return cArr;
    }

    @InterfaceC35063f
    /* renamed from: V1 */
    public static final <T> T m143259V1(List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        return list.get(0);
    }

    /* renamed from: V2 */
    public static final <T, R> R m143260V2(@NotNull Iterable<? extends T> iterable, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            r11 = operation.invoke(Integer.valueOf(i11), r11, t11);
            i11 = i12;
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: V3 */
    public static final Double m143261V3(@NotNull Iterable<Double> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: V4 */
    public static final <S, T extends S> S m143262V4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        while (it.hasNext()) {
            next = operation.invoke(next, it.next());
        }
        return next;
    }

    @NotNull
    /* renamed from: V5 */
    public static final <T, C extends Collection<? super T>> C m143263V5(@NotNull Iterable<? extends T> iterable, @NotNull C destination) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: W1 */
    public static final <T> T m143264W1(List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        return list.get(1);
    }

    /* renamed from: W2 */
    public static final <T, R> R m143265W2(@NotNull List<? extends T> list, R r11, @NotNull InterfaceC39214p<? super T, ? super R, ? extends R> operation) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                r11 = operation.invoke(listIterator.previous(), r11);
            }
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: W3 */
    public static final Float m143266W3(@NotNull Iterable<Float> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: W4 */
    public static final <S, T extends S> S m143267W4(@NotNull List<? extends T> list, @NotNull InterfaceC39214p<? super T, ? super S, ? extends S> operation) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(operation, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can't be reduced.");
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = operation.invoke(listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    @NotNull
    /* renamed from: W5 */
    public static final double[] m143268W5(@NotNull Collection<Double> collection) {
        C35645f0.m144276p(collection, "<this>");
        double[] dArr = new double[collection.size()];
        Iterator<Double> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            dArr[i11] = it.next().doubleValue();
            i11++;
        }
        return dArr;
    }

    @InterfaceC35063f
    /* renamed from: X1 */
    public static final <T> T m143269X1(List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        return list.get(2);
    }

    /* renamed from: X2 */
    public static final <T, R> R m143270X2(@NotNull List<? extends T> list, R r11, @NotNull InterfaceC39215q<? super Integer, ? super T, ? super R, ? extends R> operation) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                r11 = operation.invoke(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), r11);
            }
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: X3 */
    public static final double m143271X3(@NotNull Iterable<Double> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    /* renamed from: X4 */
    public static final <S, T extends S> S m143272X4(@NotNull List<? extends T> list, @NotNull InterfaceC39215q<? super Integer, ? super T, ? super S, ? extends S> operation) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(operation, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can't be reduced.");
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = operation.invoke(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    @NotNull
    /* renamed from: X5 */
    public static final float[] m143273X5(@NotNull Collection<Float> collection) {
        C35645f0.m144276p(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator<Float> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            fArr[i11] = it.next().floatValue();
            i11++;
        }
        return fArr;
    }

    @InterfaceC35063f
    /* renamed from: Y1 */
    public static final <T> T m143274Y1(List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        return list.get(3);
    }

    @InterfaceC35062e
    /* renamed from: Y2 */
    public static final <T> void m143275Y2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, C35487h2> action) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(action, "action");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: Y3 */
    public static final float m143276Y3(@NotNull Iterable<Float> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Y4 */
    public static final <S, T extends S> S m143277Y4(@NotNull List<? extends T> list, @NotNull InterfaceC39215q<? super Integer, ? super T, ? super S, ? extends S> operation) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(operation, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            return null;
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = operation.invoke(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    @NotNull
    /* renamed from: Y5 */
    public static final <T> HashSet<T> m143278Y5(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return (HashSet) m143263V5(iterable, new HashSet(C35388j1.m142584j(C35384i0.m142570d0(iterable, 12))));
    }

    @InterfaceC35063f
    /* renamed from: Z1 */
    public static final <T> T m143279Z1(List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        return list.get(4);
    }

    /* renamed from: Z2 */
    public static final <T> void m143280Z2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39214p<? super Integer, ? super T, C35487h2> action) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(action, "action");
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            action.invoke(Integer.valueOf(i11), t11);
            i11 = i12;
        }
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    @NotNull
    /* renamed from: Z3 */
    public static final <T extends Comparable<? super T>> T m143281Z3(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Z4 */
    public static final <S, T extends S> S m143282Z4(@NotNull List<? extends T> list, @NotNull InterfaceC39214p<? super T, ? super S, ? extends S> operation) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(operation, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            return null;
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = operation.invoke(listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    @NotNull
    /* renamed from: Z5 */
    public static int[] m143283Z5(@NotNull Collection<Integer> collection) {
        C35645f0.m144276p(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().intValue();
            i11++;
        }
        return iArr;
    }

    /* renamed from: a2 */
    public static <T> boolean m143284a2(@NotNull Iterable<? extends T> iterable, T t11) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(t11) : m143320h3(iterable, t11) >= 0;
    }

    @InterfaceC35063f
    /* renamed from: a3 */
    public static final <T> T m143285a3(List<? extends T> list, int i11, InterfaceC39210l<? super Integer, ? extends T> defaultValue) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= list.size()) ? defaultValue.invoke(Integer.valueOf(i11)) : list.get(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: a4 */
    public static final <T> T m143286a4(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object obj = (T) it.next();
        while (it.hasNext()) {
            Object obj2 = (T) it.next();
            if (comparator.compare(obj, obj2) < 0) {
                obj = (T) obj2;
            }
        }
        return (T) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a5 */
    public static final <T> Iterable<T> m143287a5(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException("null element found in " + iterable + '.');
            }
        }
        return iterable;
    }

    @NotNull
    /* renamed from: a6 */
    public static <T> List<T> m143288a6(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C35381h0.m142547V(m143298c6(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C35381h0.m142535J();
        }
        if (size != 1) {
            return m143303d6(collection);
        }
        return C35378g0.m142517l(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* renamed from: b2 */
    public static final <T> int m143289b2(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        Iterator<? extends T> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next();
            i11++;
            if (i11 < 0) {
                C35381h0.m142552a0();
            }
        }
        return i11;
    }

    @Nullable
    /* renamed from: b3 */
    public static <T> T m143290b3(@NotNull List<? extends T> list, int i11) {
        C35645f0.m144276p(list, "<this>");
        if (i11 < 0 || i11 >= list.size()) {
            return null;
        }
        return list.get(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: b4 */
    public static final <T> T m143291b4(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = (T) it.next();
        while (it.hasNext()) {
            Object obj2 = (T) it.next();
            if (comparator.compare(obj, obj2) < 0) {
                obj = (T) obj2;
            }
        }
        return (T) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b5 */
    public static final <T> List<T> m143292b5(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException("null element found in " + list + '.');
            }
        }
        return list;
    }

    @NotNull
    /* renamed from: b6 */
    public static final long[] m143293b6(@NotNull Collection<Long> collection) {
        C35645f0.m144276p(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = it.next().longValue();
            i11++;
        }
        return jArr;
    }

    /* renamed from: c2 */
    public static final <T> int m143294c2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return 0;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue() && (i11 = i11 + 1) < 0) {
                C35381h0.m142552a0();
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: c3 */
    public static final <T, K> Map<K, List<T>> m143295c3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t11 : iterable) {
            K kInvoke = keySelector.invoke(t11);
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t11);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: c4 */
    public static final <T, R extends Comparable<? super R>> T m143296c4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = selector.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = selector.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @NotNull
    /* renamed from: c5 */
    public static <T> List<T> m143297c5(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m143288a6(iterable);
        }
        List<T> listM143298c6 = m143298c6(iterable);
        C35402o0.m142811t1(listM143298c6);
        return listM143298c6;
    }

    @NotNull
    /* renamed from: c6 */
    public static final <T> List<T> m143298c6(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable instanceof Collection ? m143303d6((Collection) iterable) : (List) m143263V5(iterable, new ArrayList());
    }

    @InterfaceC35063f
    /* renamed from: d2 */
    public static final <T> int m143299d2(Collection<? extends T> collection) {
        C35645f0.m144276p(collection, "<this>");
        return collection.size();
    }

    @NotNull
    /* renamed from: d3 */
    public static final <T, K, V> Map<K, List<V>> m143300d3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t11 : iterable) {
            K kInvoke = keySelector.invoke(t11);
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(t11));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: d4 */
    public static final <T, R extends Comparable<? super R>> T m143301d4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = selector.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = selector.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: d5 */
    public static final <T, R> List<R> m143302d5(@NotNull Iterable<? extends T> iterable, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM142570d0 = C35384i0.m142570d0(iterable, 9);
        if (iM142570d0 == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(iM142570d0 + 1);
        arrayList.add(r11);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r11 = operation.invoke(r11, it.next());
            arrayList.add(r11);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d6 */
    public static <T> List<T> m143303d6(@NotNull Collection<? extends T> collection) {
        C35645f0.m144276p(collection, "<this>");
        return new ArrayList(collection);
    }

    @NotNull
    /* renamed from: e2 */
    public static <T> List<T> m143304e2(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return m143288a6(m143308e6(iterable));
    }

    @NotNull
    /* renamed from: e3 */
    public static final <T, K, M extends Map<? super K, List<T>>> M m143305e3(@NotNull Iterable<? extends T> iterable, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (T t11 : iterable) {
            K kInvoke = keySelector.invoke(t11);
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t11);
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: e4 */
    public static final <T> double m143306e4(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, selector.invoke(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: e5 */
    public static final <T, R> List<R> m143307e5(@NotNull Iterable<? extends T> iterable, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM142570d0 = C35384i0.m142570d0(iterable, 9);
        if (iM142570d0 == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(iM142570d0 + 1);
        arrayList.add(r11);
        Iterator<? extends T> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, it.next());
            arrayList.add(r11);
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e6 */
    public static <T> Set<T> m143308e6(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) m143263V5(iterable, new LinkedHashSet());
    }

    @NotNull
    /* renamed from: f2 */
    public static final <T, K> List<T> m143309f2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (T t11 : iterable) {
            if (hashSet.add(selector.invoke(t11))) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: f3 */
    public static final <T, K, V, M extends Map<? super K, List<V>>> M m143310f3(@NotNull Iterable<? extends T> iterable, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (T t11 : iterable) {
            K kInvoke = keySelector.invoke(t11);
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(t11));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: f4 */
    public static final <T> float m143311f4(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, selector.invoke(it.next()).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: f5 */
    public static final <S, T extends S> List<S> m143312f5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return C35381h0.m142535J();
        }
        S next = it.next();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterable, 10));
        arrayList.add(next);
        while (it.hasNext()) {
            next = operation.invoke(next, it.next());
            arrayList.add(next);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f6 */
    public static <T> Set<T> m143313f6(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C35424v1.m143443r((Set) m143263V5(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C35424v1.m143436k();
        }
        if (size != 1) {
            return (Set) m143263V5(iterable, new LinkedHashSet(C35388j1.m142584j(collection.size())));
        }
        return C35421u1.m143431f(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    @NotNull
    /* renamed from: g2 */
    public static <T> List<T> m143314g2(@NotNull Iterable<? extends T> iterable, int i11) {
        ArrayList arrayList;
        C35645f0.m144276p(iterable, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return m143288a6(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i11;
            if (size <= 0) {
                return C35381h0.m142535J();
            }
            if (size == 1) {
                return C35378g0.m142517l(m143375s3(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i11 < size2) {
                        arrayList.add(list.get(i11));
                        i11++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i11);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i12 = 0;
        for (T t11 : iterable) {
            if (i12 >= i11) {
                arrayList.add(t11);
            } else {
                i12++;
            }
        }
        return C35381h0.m142547V(arrayList);
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: g3 */
    public static final <T, K> InterfaceC35423v0<T, K> m143315g3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        return new b(iterable, keySelector);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: g4 */
    public static final <T, R extends Comparable<? super R>> R m143316g4(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = selector.invoke(it.next());
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: g5 */
    public static final <S, T extends S> List<S> m143317g5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return C35381h0.m142535J();
        }
        S next = it.next();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterable, 10));
        arrayList.add(next);
        int i11 = 1;
        while (it.hasNext()) {
            next = operation.invoke(Integer.valueOf(i11), next, it.next());
            arrayList.add(next);
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g6 */
    public static final short[] m143318g6(@NotNull Collection<Short> collection) {
        C35645f0.m144276p(collection, "<this>");
        short[] sArr = new short[collection.size()];
        Iterator<Short> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            sArr[i11] = it.next().shortValue();
            i11++;
        }
        return sArr;
    }

    @NotNull
    /* renamed from: h2 */
    public static <T> List<T> m143319h2(@NotNull List<? extends T> list, int i11) {
        C35645f0.m144276p(list, "<this>");
        if (i11 >= 0) {
            return m143228O5(list, C41577u.m168385u(list.size() - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    /* renamed from: h3 */
    public static final <T> int m143320h3(@NotNull Iterable<? extends T> iterable, T t11) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t11);
        }
        int i11 = 0;
        for (T t12 : iterable) {
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            if (C35645f0.m144267g(t11, t12)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: h4 */
    public static final <T, R extends Comparable<? super R>> R m143321h4(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = selector.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = selector.invoke(it.next());
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: h5 */
    public static final <T, R> List<R> m143322h5(@NotNull Iterable<? extends T> iterable, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM142570d0 = C35384i0.m142570d0(iterable, 9);
        if (iM142570d0 == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(iM142570d0 + 1);
        arrayList.add(r11);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r11 = operation.invoke(r11, it.next());
            arrayList.add(r11);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: h6 */
    public static <T> Set<T> m143323h6(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> other) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(other, "other");
        Set<T> setM143308e6 = m143308e6(iterable);
        C35396m0.m142729s0(setM143308e6, other);
        return setM143308e6;
    }

    @NotNull
    /* renamed from: i2 */
    public static final <T> List<T> m143324i2(@NotNull List<? extends T> list, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (!predicate.invoke(listIterator.previous()).booleanValue()) {
                    return m143228O5(list, listIterator.nextIndex() + 1);
                }
            }
        }
        return C35381h0.m142535J();
    }

    /* renamed from: i3 */
    public static final <T> int m143325i3(@NotNull List<? extends T> list, T t11) {
        C35645f0.m144276p(list, "<this>");
        return list.indexOf(t11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: i4 */
    public static final <T> Double m143326i4(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = selector.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, selector.invoke(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: i5 */
    public static final <T, R> List<R> m143327i5(@NotNull Iterable<? extends T> iterable, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM142570d0 = C35384i0.m142570d0(iterable, 9);
        if (iM142570d0 == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(iM142570d0 + 1);
        arrayList.add(r11);
        Iterator<? extends T> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, it.next());
            arrayList.add(r11);
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: i6 */
    public static final <T> List<List<T>> m143328i6(@NotNull Iterable<? extends T> iterable, int i11, int i12, boolean z11) {
        C35645f0.m144276p(iterable, "<this>");
        SlidingWindowKt.m140740a(i11, i12);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itM140741b = SlidingWindowKt.m140741b(iterable.iterator(), i11, i12, z11, false);
            while (itM140741b.hasNext()) {
                arrayList.add((List) itM140741b.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i12) + (size % i12 == 0 ? 0 : 1));
        int i13 = 0;
        while (i13 >= 0 && i13 < size) {
            int iM168251B = C41577u.m168251B(i11, size - i13);
            if (iM168251B < i11 && !z11) {
                return arrayList2;
            }
            ArrayList arrayList3 = new ArrayList(iM168251B);
            for (int i14 = 0; i14 < iM168251B; i14++) {
                arrayList3.add(list.get(i14 + i13));
            }
            arrayList2.add(arrayList3);
            i13 += i12;
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: j2 */
    public static final <T> List<T> m143329j2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (T t11 : iterable) {
            if (z11) {
                arrayList.add(t11);
            } else if (!predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
                z11 = true;
            }
        }
        return arrayList;
    }

    /* renamed from: j3 */
    public static final <T> int m143330j3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (T t11 : iterable) {
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            if (predicate.invoke(t11).booleanValue()) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: j4 */
    public static final <T> Float m143331j4(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = selector.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, selector.invoke(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: j5 */
    public static final <T> void m143332j5(@NotNull List<T> list, @NotNull Random random) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM142537L = C35381h0.m142537L(list); iM142537L > 0; iM142537L--) {
            int iNextInt = random.nextInt(iM142537L + 1);
            list.set(iNextInt, list.set(iM142537L, list.get(iNextInt)));
        }
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: j6 */
    public static final <T, R> List<R> m143333j6(@NotNull Iterable<? extends T> iterable, int i11, int i12, boolean z11, @NotNull InterfaceC39210l<? super List<? extends T>, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        SlidingWindowKt.m140740a(i11, i12);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itM140741b = SlidingWindowKt.m140741b(iterable.iterator(), i11, i12, z11, true);
            while (itM140741b.hasNext()) {
                arrayList.add(transform.invoke((List) itM140741b.next()));
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        int i13 = 0;
        ArrayList arrayList2 = new ArrayList((size / i12) + (size % i12 == 0 ? 0 : 1));
        C35400n1 c35400n1 = new C35400n1(list);
        while (i13 >= 0 && i13 < size) {
            int iM168251B = C41577u.m168251B(i11, size - i13);
            if (!z11 && iM168251B < i11) {
                return arrayList2;
            }
            c35400n1.m142792d(i13, iM168251B + i13);
            arrayList2.add(transform.invoke(c35400n1));
            i13 += i12;
        }
        return arrayList2;
    }

    /* renamed from: k2 */
    public static <T> T m143334k2(@NotNull Iterable<? extends T> iterable, final int i11) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i11) : (T) m143349n2(iterable, i11, new InterfaceC39210l() { // from class: kotlin.collections.q0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C35411r0.m143344m2(i11, ((Integer) obj).intValue());
            }
        });
    }

    /* renamed from: k3 */
    public static final <T> int m143335k3(@NotNull List<? extends T> list, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Iterator<? extends T> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: k4 */
    public static final <T, R> R m143336k4(Iterable<? extends T> iterable, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke((T) it.next());
        while (it.hasNext()) {
            Object obj2 = (R) selector.invoke((T) it.next());
            if (comparator.compare(obj, obj2) > 0) {
                obj = (R) obj2;
            }
        }
        return (R) obj;
    }

    /* renamed from: k5 */
    public static <T> T m143337k5(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m143347m5((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* renamed from: k6 */
    public static /* synthetic */ List m143338k6(Iterable iterable, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 1;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m143328i6(iterable, i11, i12, z11);
    }

    @InterfaceC35063f
    /* renamed from: l2 */
    public static final <T> T m143339l2(List<? extends T> list, int i11) {
        C35645f0.m144276p(list, "<this>");
        return list.get(i11);
    }

    /* renamed from: l3 */
    public static final <T> int m143340l3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = -1;
        int i12 = 0;
        for (T t11 : iterable) {
            if (i12 < 0) {
                C35381h0.m142553b0();
            }
            if (predicate.invoke(t11).booleanValue()) {
                i11 = i12;
            }
            i12++;
        }
        return i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: l4 */
    public static final <T, R> R m143341l4(Iterable<? extends T> iterable, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object obj = (R) selector.invoke((T) it.next());
        while (it.hasNext()) {
            Object obj2 = (R) selector.invoke((T) it.next());
            if (comparator.compare(obj, obj2) > 0) {
                obj = (R) obj2;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* renamed from: l5 */
    public static final <T> T m143342l5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        boolean z11 = false;
        for (T t12 : iterable) {
            if (predicate.invoke(t12).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Collection contains more than one matching element.");
                }
                z11 = true;
                t11 = t12;
            }
        }
        if (z11) {
            return t11;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: l6 */
    public static /* synthetic */ List m143343l6(Iterable iterable, int i11, int i12, boolean z11, InterfaceC39210l interfaceC39210l, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 1;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m143333j6(iterable, i11, i12, z11, interfaceC39210l);
    }

    /* renamed from: m2 */
    public static final Object m143344m2(int i11, int i12) {
        throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i11 + '.');
    }

    /* renamed from: m3 */
    public static final <T> int m143345m3(@NotNull List<? extends T> list, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (predicate.invoke(listIterator.previous()).booleanValue()) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: m4 */
    public static <T extends Comparable<? super T>> T m143346m4(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    /* renamed from: m5 */
    public static <T> T m143347m5(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    @NotNull
    /* renamed from: m6 */
    public static <T> Iterable<C35435z0<T>> m143348m6(@NotNull final Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.p0
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35411r0.m143353n6(iterable);
            }
        });
    }

    /* renamed from: n2 */
    public static final <T> T m143349n2(@NotNull Iterable<? extends T> iterable, int i11, @NotNull InterfaceC39210l<? super Integer, ? extends T> defaultValue) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i11 < 0 || i11 >= list.size()) ? defaultValue.invoke(Integer.valueOf(i11)) : (T) list.get(i11);
        }
        if (i11 < 0) {
            return defaultValue.invoke(Integer.valueOf(i11));
        }
        int i12 = 0;
        for (T t11 : iterable) {
            int i13 = i12 + 1;
            if (i11 == i12) {
                return t11;
            }
            i12 = i13;
        }
        return defaultValue.invoke(Integer.valueOf(i11));
    }

    @NotNull
    /* renamed from: n3 */
    public static <T> Set<T> m143350n3(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> other) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(other, "other");
        Set<T> setM143308e6 = m143308e6(iterable);
        C35396m0.m142723T0(setM143308e6, other);
        return setM143308e6;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: n4 */
    public static final Double m143351n4(@NotNull Iterable<Double> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @Nullable
    /* renamed from: n5 */
    public static <T> T m143352n5(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    @InterfaceC35063f
    /* renamed from: o2 */
    public static final <T> T m143354o2(List<? extends T> list, int i11, InterfaceC39210l<? super Integer, ? extends T> defaultValue) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= list.size()) ? defaultValue.invoke(Integer.valueOf(i11)) : list.get(i11);
    }

    @NotNull
    /* renamed from: o3 */
    public static final <T, A extends Appendable> A m143355o3(@NotNull Iterable<? extends T> iterable, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super T, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (T t11 : iterable) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            C36699v.m150493b(buffer, t11, interfaceC39210l);
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: o4 */
    public static final Float m143356o4(@NotNull Iterable<Float> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    @Nullable
    /* renamed from: o5 */
    public static final <T> T m143357o5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        boolean z11 = false;
        T t11 = null;
        for (T t12 : iterable) {
            if (predicate.invoke(t12).booleanValue()) {
                if (z11) {
                    return null;
                }
                z11 = true;
                t11 = t12;
            }
        }
        if (z11) {
            return t11;
        }
        return null;
    }

    @NotNull
    /* renamed from: o6 */
    public static <T, R> List<Pair<T, R>> m143358o6(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(iterable, 10), C35384i0.m142570d0(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(C35632j1.m144207a(it.next(), it2.next()));
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: p2 */
    public static final <T> T m143359p2(@NotNull Iterable<? extends T> iterable, int i11) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m143290b3((List) iterable, i11);
        }
        if (i11 < 0) {
            return null;
        }
        int i12 = 0;
        for (T t11 : iterable) {
            int i13 = i12 + 1;
            if (i11 == i12) {
                return t11;
            }
            i12 = i13;
        }
        return null;
    }

    /* renamed from: p3 */
    public static /* synthetic */ Appendable m143360p3(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        return m143355o3(iterable, appendable, (i12 & 2) != 0 ? ", " : charSequence, (i12 & 4) != 0 ? "" : charSequence2, (i12 & 8) == 0 ? charSequence3 : "", (i12 & 16) != 0 ? -1 : i11, (i12 & 32) != 0 ? C35212b.f133044f : charSequence4, (i12 & 64) != 0 ? null : interfaceC39210l);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: p4 */
    public static final double m143361p4(@NotNull Iterable<Double> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    @Nullable
    /* renamed from: p5 */
    public static <T> T m143362p5(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    @NotNull
    /* renamed from: p6 */
    public static final <T, R, V> List<V> m143363p6(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super T, ? super R, ? extends V> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(iterable, 10), C35384i0.m142570d0(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(transform.invoke(it.next(), it2.next()));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: q2 */
    public static final <T> T m143364q2(List<? extends T> list, int i11) {
        C35645f0.m144276p(list, "<this>");
        return (T) m143290b3(list, i11);
    }

    @NotNull
    /* renamed from: q3 */
    public static final <T> String m143365q3(@NotNull Iterable<? extends T> iterable, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super T, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m143355o3(iterable, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: q4 */
    public static final float m143366q4(@NotNull Iterable<Float> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return fFloatValue;
    }

    @NotNull
    /* renamed from: q5 */
    public static final <T> List<T> m143367q5(@NotNull List<? extends T> list, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(list.get(it.next().intValue()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: q6 */
    public static final <T, R> List<Pair<T, R>> m143368q6(@NotNull Iterable<? extends T> iterable, @NotNull R[] other) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(other, "other");
        int length = other.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(iterable, 10), length));
        int i11 = 0;
        for (T t11 : iterable) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(t11, other[i11]));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: r2 */
    public static <T> List<T> m143369r2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t11 : iterable) {
            if (predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    /* renamed from: r3 */
    public static /* synthetic */ String m143370r3(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m143365q3(iterable, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    @NotNull
    /* renamed from: r4 */
    public static final <T extends Comparable<? super T>> T m143371r4(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @NotNull
    /* renamed from: r5 */
    public static final <T> List<T> m143372r5(@NotNull List<? extends T> list, @NotNull C41568l indices) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : m143288a6(list.subList(indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: r6 */
    public static final <T, R, V> List<V> m143373r6(@NotNull Iterable<? extends T> iterable, @NotNull R[] other, @NotNull InterfaceC39214p<? super T, ? super R, ? extends V> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = other.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(iterable, 10), length));
        int i11 = 0;
        for (T t11 : iterable) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(t11, other[i11]));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: s2 */
    public static final <T> List<T> m143374s2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39214p<? super Integer, ? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            if (predicate.invoke(Integer.valueOf(i11), t11).booleanValue()) {
                arrayList.add(t11);
            }
            i11 = i12;
        }
        return arrayList;
    }

    /* renamed from: s3 */
    public static <T> T m143375s3(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m143385u3((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: s4 */
    public static final <T> T m143376s4(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object obj = (T) it.next();
        while (it.hasNext()) {
            Object obj2 = (T) it.next();
            if (comparator.compare(obj, obj2) > 0) {
                obj = (T) obj2;
            }
        }
        return (T) obj;
    }

    /* renamed from: s5 */
    public static final <T, R extends Comparable<? super R>> void m143377s5(@NotNull List<T> list, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (list.size() > 1) {
            C35393l0.m142678r0(list, new C3132g.a(selector));
        }
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: s6 */
    public static final <T> List<Pair<T, T>> m143378s6(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList();
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            arrayList.add(C35632j1.m144207a(next, next2));
            next = next2;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: t2 */
    public static final <T, C extends Collection<? super T>> C m143379t2(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (T t11 : iterable) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            if (predicate.invoke(Integer.valueOf(i11), t11).booleanValue()) {
                destination.add(t11);
            }
            i11 = i12;
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* renamed from: t3 */
    public static final <T> T m143380t3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        boolean z11 = false;
        for (T t12 : iterable) {
            if (predicate.invoke(t12).booleanValue()) {
                z11 = true;
                t11 = t12;
            }
        }
        if (z11) {
            return t11;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: t4 */
    public static final <T> T m143381t4(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = (T) it.next();
        while (it.hasNext()) {
            Object obj2 = (T) it.next();
            if (comparator.compare(obj, obj2) > 0) {
                obj = (T) obj2;
            }
        }
        return (T) obj;
    }

    /* renamed from: t5 */
    public static final <T, R extends Comparable<? super R>> void m143382t5(@NotNull List<T> list, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (list.size() > 1) {
            C35393l0.m142678r0(list, new C3132g.c(selector));
        }
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: t6 */
    public static final <T, R> List<R> m143383t6(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39214p<? super T, ? super T, ? extends R> transform) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList();
        AbstractC0000a.b next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            arrayList.add(transform.invoke(next, next2));
            next = next2;
        }
        return arrayList;
    }

    /* renamed from: u2 */
    public static final /* synthetic */ <R> List<R> m143384u2(Iterable<?> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            C35645f0.m144285y(3, "R");
            if (C0264s.m968a(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: u3 */
    public static <T> T m143385u3(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(C35381h0.m142537L(list));
    }

    @NotNull
    /* renamed from: u4 */
    public static final <T> List<T> m143386u4(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(elements, "elements");
        Collection collectionM142732v0 = C35396m0.m142732v0(elements);
        if (collectionM142732v0.isEmpty()) {
            return m143288a6(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t11 : iterable) {
            if (!collectionM142732v0.contains(t11)) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    /* renamed from: u5 */
    public static final <T extends Comparable<? super T>> void m143387u5(@NotNull List<T> list) {
        C35645f0.m144276p(list, "<this>");
        C35393l0.m142678r0(list, C3132g.m5196x());
    }

    /* renamed from: v2 */
    public static final /* synthetic */ <R, C extends Collection<? super R>> C m143388v2(Iterable<?> iterable, C destination) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (Object obj : iterable) {
            C35645f0.m144285y(3, "R");
            if (C0264s.m968a(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* renamed from: v3 */
    public static final <T> T m143389v3(@NotNull List<? extends T> list, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (predicate.invoke(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: v4 */
    public static <T> List<T> m143390v4(@NotNull Iterable<? extends T> iterable, T t11) {
        C35645f0.m144276p(iterable, "<this>");
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterable, 10));
        boolean z11 = false;
        for (T t12 : iterable) {
            boolean z12 = true;
            if (!z11 && C35645f0.m144267g(t12, t11)) {
                z11 = true;
                z12 = false;
            }
            if (z12) {
                arrayList.add(t12);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: v5 */
    public static <T extends Comparable<? super T>> List<T> m143391v5(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listM143298c6 = m143298c6(iterable);
            C35393l0.m142675o0(listM143298c6);
            return listM143298c6;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m143288a6(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        C35407q.m142951U3((Comparable[]) array);
        return C35407q.m143078t(array);
    }

    @NotNull
    /* renamed from: w2 */
    public static final <T> List<T> m143392w2(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t11 : iterable) {
            if (!predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    /* renamed from: w3 */
    public static final <T> int m143393w3(@NotNull Iterable<? extends T> iterable, T t11) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).lastIndexOf(t11);
        }
        int i11 = -1;
        int i12 = 0;
        for (T t12 : iterable) {
            if (i12 < 0) {
                C35381h0.m142553b0();
            }
            if (C35645f0.m144267g(t11, t12)) {
                i11 = i12;
            }
            i12++;
        }
        return i11;
    }

    @NotNull
    /* renamed from: w4 */
    public static final <T> List<T> m143394w4(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(elements, "elements");
        List listM149335I3 = SequencesKt___SequencesKt.m149335I3(elements);
        if (listM149335I3.isEmpty()) {
            return m143288a6(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t11 : iterable) {
            if (!listM149335I3.contains(t11)) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: w5 */
    public static final <T, R extends Comparable<? super R>> List<T> m143395w5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m143409z5(iterable, new C3132g.a(selector));
    }

    @NotNull
    /* renamed from: x2 */
    public static <T> List<T> m143396x2(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return (List) m143401y2(iterable, new ArrayList());
    }

    /* renamed from: x3 */
    public static final <T> int m143397x3(@NotNull List<? extends T> list, T t11) {
        C35645f0.m144276p(list, "<this>");
        return list.lastIndexOf(t11);
    }

    @NotNull
    /* renamed from: x4 */
    public static final <T> List<T> m143398x4(@NotNull Iterable<? extends T> iterable, @NotNull T[] elements) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(elements, "elements");
        if (elements.length == 0) {
            return m143288a6(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t11 : iterable) {
            if (!C35340a0.m140778B8(elements, t11)) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: x5 */
    public static final <T, R extends Comparable<? super R>> List<T> m143399x5(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m143409z5(iterable, new C3132g.c(selector));
    }

    @NotNull
    /* renamed from: y2 */
    public static final <C extends Collection<? super T>, T> C m143401y2(@NotNull Iterable<? extends T> iterable, @NotNull C destination) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (T t11 : iterable) {
            if (t11 != null) {
                destination.add(t11);
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: y3 */
    public static <T> T m143402y3(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    @InterfaceC35063f
    /* renamed from: y4 */
    public static final <T> List<T> m143403y4(Iterable<? extends T> iterable, T t11) {
        C35645f0.m144276p(iterable, "<this>");
        return m143390v4(iterable, t11);
    }

    @NotNull
    /* renamed from: y5 */
    public static final <T extends Comparable<? super T>> List<T> m143404y5(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return m143409z5(iterable, C3132g.m5196x());
    }

    @NotNull
    /* renamed from: z2 */
    public static final <T, C extends Collection<? super T>> C m143406z2(@NotNull Iterable<? extends T> iterable, @NotNull C destination, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : iterable) {
            if (!predicate.invoke(t11).booleanValue()) {
                destination.add(t11);
            }
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @Nullable
    /* renamed from: z3 */
    public static final <T> T m143407z3(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        for (T t12 : iterable) {
            if (predicate.invoke(t12).booleanValue()) {
                t11 = t12;
            }
        }
        return t11;
    }

    /* renamed from: z4 */
    public static final <T> boolean m143408z4(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: z5 */
    public static <T> List<T> m143409z5(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listM143298c6 = m143298c6(iterable);
            C35393l0.m142678r0(listM143298c6, comparator);
            return listM143298c6;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m143288a6(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        C35407q.m143016h4(array, comparator);
        return C35407q.m143078t(array);
    }

    /* renamed from: n6 */
    public static final Iterator m143353n6(Iterable iterable) {
        return iterable.iterator();
    }
}
