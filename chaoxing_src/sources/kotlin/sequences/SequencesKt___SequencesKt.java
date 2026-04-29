package kotlin.sequences;

import androidx.activity.C0264s;
import c50.C3132g;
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
import java.util.Map;
import java.util.NoSuchElementException;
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
import kotlin.collections.C35340a0;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35393l0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.collections.C35435z0;
import kotlin.collections.InterfaceC35423v0;
import kotlin.collections.SlidingWindowKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36699v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,3218:1\n183#1,2:3219\n320#1,7:3221\n1332#1,3:3229\n747#1,4:3232\n712#1,4:3236\n730#1,4:3240\n783#1,4:3244\n1025#1,3:3248\n1028#1,3:3258\n1045#1,3:3261\n1048#1,3:3271\n1332#1,3:3288\n1321#1,2:3291\n1#2:3228\n382#3,7:3251\n382#3,7:3264\n382#3,7:3274\n382#3,7:3281\n*S KotlinDebug\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n91#1:3219,2\n103#1:3221,7\n462#1:3229,3\n666#1:3232,4\n682#1:3236,4\n697#1:3240,4\n768#1:3244,4\n996#1:3248,3\n996#1:3258,3\n1011#1:3261,3\n1011#1:3271,3\n1114#1:3288,3\n1152#1:3291,2\n996#1:3251,7\n1011#1:3264,7\n1027#1:3274,7\n1047#1:3281,7\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SequencesKt___SequencesKt extends C36645y {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,70:1\n3027#2:71\n*E\n"})
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$a */
    public static final class C36592a<T> implements Iterable<T>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36625m f136314a;

        public C36592a(InterfaceC36625m interfaceC36625m) {
            this.f136314a = interfaceC36625m;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f136314a.iterator();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt$filterIsInstance$1\n*L\n1#1,3218:1\n*E\n"})
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$b */
    public static final class C36593b implements InterfaceC39210l<Object, Boolean> {

        /* renamed from: a */
        public static final C36593b f136315a = new C36593b();

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            C35645f0.m144285y(3, "R");
            return Boolean.valueOf(C0264s.m968a(obj));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt$groupingBy$1\n*L\n1#1,3218:1\n*E\n"})
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$c */
    public static final class C36594c<K, T> implements InterfaceC35423v0<T, K> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36625m<T> f136316a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<T, K> f136317b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36594c(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends K> interfaceC39210l) {
            this.f136316a = interfaceC36625m;
            this.f136317b = interfaceC39210l;
        }

        @Override // kotlin.collections.InterfaceC35423v0
        /* renamed from: a */
        public K mo142410a(T t11) {
            return this.f136317b.invoke(t11);
        }

        @Override // kotlin.collections.InterfaceC35423v0
        /* renamed from: b */
        public Iterator<T> mo142411b() {
            return this.f136316a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$d */
    public static final class C36595d<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36625m<T> f136318a;

        /* renamed from: b */
        public final /* synthetic */ T f136319b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36595d(InterfaceC36625m<? extends T> interfaceC36625m, T t11) {
            this.f136318a = interfaceC36625m;
            this.f136319b = t11;
        }

        /* renamed from: d */
        public static final boolean m149509d(Ref.BooleanRef booleanRef, Object obj, Object obj2) {
            if (booleanRef.element || !C35645f0.m144267g(obj2, obj)) {
                return true;
            }
            booleanRef.element = true;
            return false;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            InterfaceC36625m<T> interfaceC36625m = this.f136318a;
            final T t11 = this.f136319b;
            return SequencesKt___SequencesKt.m149360P0(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.j0
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SequencesKt___SequencesKt.C36595d.m149509d(booleanRef, t11, obj));
                }
            }).iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$e */
    public static final class C36596e<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36625m<T> f136320a;

        /* renamed from: b */
        public final /* synthetic */ T[] f136321b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36596e(InterfaceC36625m<? extends T> interfaceC36625m, T[] tArr) {
            this.f136320a = interfaceC36625m;
            this.f136321b = tArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            InterfaceC36625m<T> interfaceC36625m = this.f136320a;
            final T[] tArr = this.f136321b;
            return SequencesKt___SequencesKt.m149388W0(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.k0
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SequencesKt___SequencesKt.C36596e.m149511d(tArr, obj));
                }
            }).iterator();
        }

        /* renamed from: d */
        public static final boolean m149511d(Object[] objArr, Object obj) {
            return C35340a0.m140778B8(objArr, obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$f */
    public static final class C36597f<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ Iterable<T> f136322a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC36625m<T> f136323b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36597f(Iterable<? extends T> iterable, InterfaceC36625m<? extends T> interfaceC36625m) {
            this.f136322a = iterable;
            this.f136323b = interfaceC36625m;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            final Collection collectionM142732v0 = C35396m0.m142732v0(this.f136322a);
            return collectionM142732v0.isEmpty() ? this.f136323b.iterator() : SequencesKt___SequencesKt.m149388W0(this.f136323b, new InterfaceC39210l() { // from class: kotlin.sequences.l0
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SequencesKt___SequencesKt.C36597f.m149513d(collectionM142732v0, obj));
                }
            }).iterator();
        }

        /* renamed from: d */
        public static final boolean m149513d(Collection collection, Object obj) {
            return collection.contains(obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$g */
    public static final class C36598g<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36625m<T> f136324a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC36625m<T> f136325b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36598g(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC36625m<? extends T> interfaceC36625m2) {
            this.f136324a = interfaceC36625m;
            this.f136325b = interfaceC36625m2;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            final List listM149335I3 = SequencesKt___SequencesKt.m149335I3(this.f136324a);
            return listM149335I3.isEmpty() ? this.f136325b.iterator() : SequencesKt___SequencesKt.m149388W0(this.f136325b, new InterfaceC39210l() { // from class: kotlin.sequences.m0
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SequencesKt___SequencesKt.C36598g.m149515d(listM149335I3, obj));
                }
            }).iterator();
        }

        /* renamed from: d */
        public static final boolean m149515d(List list, Object obj) {
            return list.contains(obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$h */
    public static final class C36599h<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36625m<T> f136326a;

        /* JADX WARN: Multi-variable type inference failed */
        public C36599h(InterfaceC36625m<? extends T> interfaceC36625m) {
            this.f136326a = interfaceC36625m;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            List listM149339J3 = SequencesKt___SequencesKt.m149339J3(this.f136326a);
            C35393l0.m142675o0(listM149339J3);
            return listM149339J3.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$i */
    public static final class C36600i<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36625m<T> f136327a;

        /* renamed from: b */
        public final /* synthetic */ Comparator<? super T> f136328b;

        /* JADX WARN: Multi-variable type inference failed */
        public C36600i(InterfaceC36625m<? extends T> interfaceC36625m, Comparator<? super T> comparator) {
            this.f136327a = interfaceC36625m;
            this.f136328b = comparator;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            List listM149339J3 = SequencesKt___SequencesKt.m149339J3(this.f136327a);
            C35393l0.m142678r0(listM149339J3, this.f136328b);
            return listM149339J3.iterator();
        }
    }

    @InterfaceC38925j(name = "averageOfShort")
    /* renamed from: A0 */
    public static final double m149300A0(@NotNull InterfaceC36625m<Short> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Short> it = interfaceC36625m.iterator();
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

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: A1 */
    public static final <T, K> InterfaceC35423v0<T, K> m149301A1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        return new C36594c(interfaceC36625m, keySelector);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: A2 */
    public static final double m149302A2(@NotNull InterfaceC36625m<Double> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Double> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: A3 */
    public static final <T> long m149303A3(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Long> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += selector.invoke(it.next()).longValue();
        }
        return jLongValue;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: B0 */
    public static final <T> InterfaceC36625m<List<T>> m149304B0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149351M3(interfaceC36625m, i11, i11, true);
    }

    /* renamed from: B1 */
    public static final <T> int m149305B1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, T t11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        int i11 = 0;
        for (T t12 : interfaceC36625m) {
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

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: B2 */
    public static final float m149306B2(@NotNull InterfaceC36625m<Float> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Float> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC38925j(name = "sumOfShort")
    /* renamed from: B3 */
    public static final int m149307B3(@NotNull InterfaceC36625m<Short> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Short> it = interfaceC36625m.iterator();
        int iShortValue = 0;
        while (it.hasNext()) {
            iShortValue += it.next().shortValue();
        }
        return iShortValue;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: C0 */
    public static final <T, R> InterfaceC36625m<R> m149308C0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11, @NotNull InterfaceC39210l<? super List<? extends T>, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return m149355N3(interfaceC36625m, i11, i11, true, transform);
    }

    /* renamed from: C1 */
    public static final <T> int m149309C1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (T t11 : interfaceC36625m) {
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

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    @NotNull
    /* renamed from: C2 */
    public static final <T extends Comparable<? super T>> T m149310C2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: C3 */
    public static final <T> int m149311C3(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, C36649t1> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(it.next()).m149692q0());
        }
        return iM149667j;
    }

    /* renamed from: D0 */
    public static <T> boolean m149312D0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, T t11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149305B1(interfaceC36625m, t11) >= 0;
    }

    /* renamed from: D1 */
    public static final <T> int m149313D1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = -1;
        int i12 = 0;
        for (T t11 : interfaceC36625m) {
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
    @Nullable
    /* renamed from: D2 */
    public static final <T> T m149314D2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: D3 */
    public static final <T> long m149315D3(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, C36760x1> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(it.next()).m150980q0());
        }
        return jM150955j;
    }

    /* renamed from: E0 */
    public static <T> int m149316E0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @NotNull
    /* renamed from: E1 */
    public static final <T, A extends Appendable> A m149317E1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super T, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (T t11 : interfaceC36625m) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: E2 */
    public static final <T> T m149318E2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @NotNull
    /* renamed from: E3 */
    public static final <T> InterfaceC36625m<T> m149319E3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        if (i11 >= 0) {
            return i11 == 0 ? SequencesKt__SequencesKt.m149285l() : interfaceC36625m instanceof InterfaceC36609e ? ((InterfaceC36609e) interfaceC36625m).mo149519b(i11) : new C36630o0(interfaceC36625m, i11);
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    /* renamed from: F0 */
    public static final <T> int m149320F0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue() && (i11 = i11 + 1) < 0) {
                C35381h0.m142552a0();
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: F2 */
    public static final <T> InterfaceC36625m<T> m149322F2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(elements, "elements");
        return new C36597f(elements, interfaceC36625m);
    }

    @NotNull
    /* renamed from: F3 */
    public static <T> InterfaceC36625m<T> m149323F3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return new C36632p0(interfaceC36625m, predicate);
    }

    @NotNull
    /* renamed from: G0 */
    public static final <T> InterfaceC36625m<T> m149324G0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149332I0(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.i0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.m149328H0(obj);
            }
        });
    }

    @NotNull
    /* renamed from: G1 */
    public static final <T> String m149325G1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super T, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m149317E1(interfaceC36625m, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @NotNull
    /* renamed from: G2 */
    public static final <T> InterfaceC36625m<T> m149326G2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, T t11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return new C36595d(interfaceC36625m, t11);
    }

    @NotNull
    /* renamed from: G3 */
    public static final <T, C extends Collection<? super T>> C m149327G3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* renamed from: H1 */
    public static /* synthetic */ String m149329H1(InterfaceC36625m interfaceC36625m, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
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
        return m149325G1(interfaceC36625m, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @NotNull
    /* renamed from: H2 */
    public static final <T> InterfaceC36625m<T> m149330H2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(elements, "elements");
        return new C36598g(elements, interfaceC36625m);
    }

    @NotNull
    /* renamed from: H3 */
    public static final <T> HashSet<T> m149331H3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return (HashSet) m149327G3(interfaceC36625m, new HashSet());
    }

    @NotNull
    /* renamed from: I0 */
    public static final <T, K> InterfaceC36625m<T> m149332I0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        return new C36605c(interfaceC36625m, selector);
    }

    /* renamed from: I1 */
    public static <T> T m149333I1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: I2 */
    public static final <T> InterfaceC36625m<T> m149334I2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull T[] elements) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(elements, "elements");
        return elements.length == 0 ? interfaceC36625m : new C36596e(interfaceC36625m, elements);
    }

    @NotNull
    /* renamed from: I3 */
    public static <T> List<T> m149335I3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return C35381h0.m142535J();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C35378g0.m142517l(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: J0 */
    public static <T> InterfaceC36625m<T> m149336J0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        if (i11 >= 0) {
            return i11 == 0 ? interfaceC36625m : interfaceC36625m instanceof InterfaceC36609e ? ((InterfaceC36609e) interfaceC36625m).mo149518a(i11) : new C36607d(interfaceC36625m, i11);
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* renamed from: J1 */
    public static final <T> T m149337J1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        boolean z11 = false;
        for (T t12 : interfaceC36625m) {
            if (predicate.invoke(t12).booleanValue()) {
                z11 = true;
                t11 = t12;
            }
        }
        if (z11) {
            return t11;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @InterfaceC35063f
    /* renamed from: J2 */
    public static final <T> InterfaceC36625m<T> m149338J2(InterfaceC36625m<? extends T> interfaceC36625m, T t11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149326G2(interfaceC36625m, t11);
    }

    @NotNull
    /* renamed from: J3 */
    public static <T> List<T> m149339J3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return (List) m149327G3(interfaceC36625m, new ArrayList());
    }

    @NotNull
    /* renamed from: K0 */
    public static final <T> InterfaceC36625m<T> m149340K0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return new C36611f(interfaceC36625m, predicate);
    }

    /* renamed from: K1 */
    public static final <T> int m149341K1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, T t11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        int i11 = -1;
        int i12 = 0;
        for (T t12 : interfaceC36625m) {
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

    /* renamed from: K2 */
    public static final <T> boolean m149342K2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return !interfaceC36625m.iterator().hasNext();
    }

    @NotNull
    /* renamed from: K3 */
    public static final <T> Set<T> m149343K3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    /* renamed from: L0 */
    public static final <T> T m149344L0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, final int i11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return (T) m149352N0(interfaceC36625m, i11, new InterfaceC39210l() { // from class: kotlin.sequences.e0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.m149348M0(i11, ((Integer) obj).intValue());
            }
        });
    }

    @Nullable
    /* renamed from: L1 */
    public static final <T> T m149345L1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* renamed from: L2 */
    public static final <T> boolean m149346L2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: L3 */
    public static <T> Set<T> m149347L3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return C35424v1.m143436k();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C35421u1.m143431f(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    /* renamed from: M0 */
    public static final Object m149348M0(int i11, int i12) {
        throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + i11 + '.');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @Nullable
    /* renamed from: M1 */
    public static final <T> T m149349M1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        for (T t12 : interfaceC36625m) {
            if (predicate.invoke(t12).booleanValue()) {
                t11 = t12;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: M2 */
    public static final <T> InterfaceC36625m<T> m149350M2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull final InterfaceC39210l<? super T, C35487h2> action) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(action, "action");
        return m149353N1(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.g0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.m149354N2(action, obj);
            }
        });
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: M3 */
    public static final <T> InterfaceC36625m<List<T>> m149351M3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11, int i12, boolean z11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return SlidingWindowKt.m140742c(interfaceC36625m, i11, i12, z11, false);
    }

    /* renamed from: N0 */
    public static final <T> T m149352N0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11, @NotNull InterfaceC39210l<? super Integer, ? extends T> defaultValue) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        if (i11 < 0) {
            return defaultValue.invoke(Integer.valueOf(i11));
        }
        int i12 = 0;
        for (T t11 : interfaceC36625m) {
            int i13 = i12 + 1;
            if (i11 == i12) {
                return t11;
            }
            i12 = i13;
        }
        return defaultValue.invoke(Integer.valueOf(i11));
    }

    @NotNull
    /* renamed from: N1 */
    public static <T, R> InterfaceC36625m<R> m149353N1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return new C36636r0(interfaceC36625m, transform);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: N3 */
    public static final <T, R> InterfaceC36625m<R> m149355N3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11, int i12, boolean z11, @NotNull InterfaceC39210l<? super List<? extends T>, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return m149353N1(SlidingWindowKt.m140742c(interfaceC36625m, i11, i12, z11, true), transform);
    }

    @Nullable
    /* renamed from: O0 */
    public static final <T> T m149356O0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        if (i11 < 0) {
            return null;
        }
        int i12 = 0;
        for (T t11 : interfaceC36625m) {
            int i13 = i12 + 1;
            if (i11 == i12) {
                return t11;
            }
            i12 = i13;
        }
        return null;
    }

    @NotNull
    /* renamed from: O1 */
    public static final <T, R> InterfaceC36625m<R> m149357O1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return new C36634q0(interfaceC36625m, transform);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: O2 */
    public static final <T> InterfaceC36625m<T> m149358O2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull final InterfaceC39214p<? super Integer, ? super T, C35487h2> action) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(action, "action");
        return m149357O1(interfaceC36625m, new InterfaceC39214p() { // from class: kotlin.sequences.h0
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return SequencesKt___SequencesKt.m149362P2(action, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* renamed from: O3 */
    public static /* synthetic */ InterfaceC36625m m149359O3(InterfaceC36625m interfaceC36625m, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 1;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m149351M3(interfaceC36625m, i11, i12, z11);
    }

    @NotNull
    /* renamed from: P0 */
    public static <T> InterfaceC36625m<T> m149360P0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return new C36615h(interfaceC36625m, true, predicate);
    }

    @NotNull
    /* renamed from: P1 */
    public static final <T, R> InterfaceC36625m<R> m149361P1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return m149392X0(new C36634q0(interfaceC36625m, transform));
    }

    /* renamed from: P3 */
    public static /* synthetic */ InterfaceC36625m m149363P3(InterfaceC36625m interfaceC36625m, int i11, int i12, boolean z11, InterfaceC39210l interfaceC39210l, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 1;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m149355N3(interfaceC36625m, i11, i12, z11, interfaceC39210l);
    }

    @NotNull
    /* renamed from: Q0 */
    public static <T> InterfaceC36625m<T> m149364Q0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull final InterfaceC39214p<? super Integer, ? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return new C36636r0(new C36615h(new C36621k(interfaceC36625m), true, new InterfaceC39210l() { // from class: kotlin.sequences.b0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SequencesKt___SequencesKt.m149368R0(predicate, (C35435z0) obj));
            }
        }), new InterfaceC39210l() { // from class: kotlin.sequences.c0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.m149372S0((C35435z0) obj);
            }
        });
    }

    @NotNull
    /* renamed from: Q1 */
    public static final <T, R, C extends Collection<? super R>> C m149365Q1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        for (T t11 : interfaceC36625m) {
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
    /* renamed from: Q2 */
    public static final <T> Pair<List<T>, List<T>> m149366Q2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t11 : interfaceC36625m) {
            if (predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
            } else {
                arrayList2.add(t11);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    @NotNull
    /* renamed from: Q3 */
    public static final <T> InterfaceC36625m<C35435z0<T>> m149367Q3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return new C36621k(interfaceC36625m);
    }

    /* renamed from: R0 */
    public static final boolean m149368R0(InterfaceC39214p interfaceC39214p, C35435z0 it) {
        C35645f0.m144276p(it, "it");
        return ((Boolean) interfaceC39214p.invoke(Integer.valueOf(it.m143476e()), it.m143477f())).booleanValue();
    }

    @NotNull
    /* renamed from: R1 */
    public static final <T, R, C extends Collection<? super R>> C m149369R1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        for (T t11 : interfaceC36625m) {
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
    /* renamed from: R2 */
    public static <T> InterfaceC36625m<T> m149370R2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(elements, "elements");
        return SequencesKt__SequencesKt.m149287n(SequencesKt__SequencesKt.m149273C(interfaceC36625m, C35411r0.m143174E1(elements)));
    }

    @NotNull
    /* renamed from: R3 */
    public static final <T, R> InterfaceC36625m<Pair<T, R>> m149371R3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC36625m<? extends R> other) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(other, "other");
        return new C36623l(interfaceC36625m, other, new InterfaceC39214p() { // from class: kotlin.sequences.z
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return SequencesKt___SequencesKt.m149379T3(obj, obj2);
            }
        });
    }

    /* renamed from: S0 */
    public static final Object m149372S0(C35435z0 it) {
        C35645f0.m144276p(it, "it");
        return it.m143477f();
    }

    @NotNull
    /* renamed from: S1 */
    public static <T, R> InterfaceC36625m<R> m149373S1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return m149392X0(new C36636r0(interfaceC36625m, transform));
    }

    @NotNull
    /* renamed from: S2 */
    public static <T> InterfaceC36625m<T> m149374S2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, T t11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return SequencesKt__SequencesKt.m149287n(SequencesKt__SequencesKt.m149273C(interfaceC36625m, SequencesKt__SequencesKt.m149272B(t11)));
    }

    @NotNull
    /* renamed from: S3 */
    public static final <T, R, V> InterfaceC36625m<V> m149375S3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC36625m<? extends R> other, @NotNull InterfaceC39214p<? super T, ? super R, ? extends V> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        return new C36623l(interfaceC36625m, other, transform);
    }

    @NotNull
    /* renamed from: T0 */
    public static final <T, C extends Collection<? super T>> C m149376T0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (T t11 : interfaceC36625m) {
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

    @NotNull
    /* renamed from: T1 */
    public static final <T, R, C extends Collection<? super R>> C m149377T1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            R rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                destination.add(rInvoke);
            }
        }
        return destination;
    }

    @NotNull
    /* renamed from: T2 */
    public static <T> InterfaceC36625m<T> m149378T2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(elements, "elements");
        return SequencesKt__SequencesKt.m149287n(SequencesKt__SequencesKt.m149273C(interfaceC36625m, elements));
    }

    /* renamed from: U0 */
    public static final /* synthetic */ <R> InterfaceC36625m<R> m149380U0(InterfaceC36625m<?> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144283w();
        InterfaceC36625m<R> interfaceC36625mM149360P0 = m149360P0(interfaceC36625m, C36593b.f136315a);
        C35645f0.m144274n(interfaceC36625mM149360P0, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return interfaceC36625mM149360P0;
    }

    @NotNull
    /* renamed from: U1 */
    public static final <T, R, C extends Collection<? super R>> C m149381U1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            destination.add(transform.invoke(it.next()));
        }
        return destination;
    }

    @NotNull
    /* renamed from: U2 */
    public static final <T> InterfaceC36625m<T> m149382U2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull T[] elements) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(elements, "elements");
        return m149370R2(interfaceC36625m, C35407q.m143078t(elements));
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: U3 */
    public static final <T> InterfaceC36625m<Pair<T, T>> m149383U3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149387V3(interfaceC36625m, new InterfaceC39214p() { // from class: kotlin.sequences.d0
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return SequencesKt___SequencesKt.m149391W3(obj, obj2);
            }
        });
    }

    /* renamed from: V0 */
    public static final /* synthetic */ <R, C extends Collection<? super R>> C m149384V0(InterfaceC36625m<?> interfaceC36625m, C destination) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (Object obj : interfaceC36625m) {
            C35645f0.m144285y(3, "R");
            if (C0264s.m968a(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: V1 */
    public static final <T, R extends Comparable<? super R>> T m149385V1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC35063f
    /* renamed from: V2 */
    public static final <T> InterfaceC36625m<T> m149386V2(InterfaceC36625m<? extends T> interfaceC36625m, T t11) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149374S2(interfaceC36625m, t11);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: V3 */
    public static final <T, R> InterfaceC36625m<R> m149387V3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super T, ? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return C36633q.m149599b(new SequencesKt___SequencesKt$zipWithNext$2(interfaceC36625m, transform, null));
    }

    @NotNull
    /* renamed from: W0 */
    public static <T> InterfaceC36625m<T> m149388W0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return new C36615h(interfaceC36625m, false, predicate);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: W1 */
    public static final <T, R extends Comparable<? super R>> T m149389W1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    /* renamed from: W2 */
    public static final <S, T extends S> S m149390W2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
        }
        S next = it.next();
        while (it.hasNext()) {
            next = operation.invoke(next, it.next());
        }
        return next;
    }

    @NotNull
    /* renamed from: X0 */
    public static <T> InterfaceC36625m<T> m149392X0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        InterfaceC36625m<T> interfaceC36625mM149388W0 = m149388W0(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.f0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SequencesKt___SequencesKt.m149396Y0(obj));
            }
        });
        C35645f0.m144274n(interfaceC36625mM149388W0, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return interfaceC36625mM149388W0;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: X1 */
    public static final <T> double m149393X1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, selector.invoke(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    /* renamed from: X2 */
    public static final <S, T extends S> S m149394X2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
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

    /* renamed from: Y0 */
    public static final boolean m149396Y0(Object obj) {
        return obj == null;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Y1 */
    public static final <T> float m149397Y1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, selector.invoke(it.next()).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Y2 */
    public static final <S, T extends S> S m149398Y2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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
    /* renamed from: Z0 */
    public static final <C extends Collection<? super T>, T> C m149400Z0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (T t11 : interfaceC36625m) {
            if (t11 != null) {
                destination.add(t11);
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Z1 */
    public static final <T, R extends Comparable<? super R>> R m149401Z1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Z2 */
    public static final <S, T extends S> S m149402Z2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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
    /* renamed from: a1 */
    public static final <T, C extends Collection<? super T>> C m149404a1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : interfaceC36625m) {
            if (!predicate.invoke(t11).booleanValue()) {
                destination.add(t11);
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: a2 */
    public static final <T, R extends Comparable<? super R>> R m149405a2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @NotNull
    /* renamed from: a3 */
    public static final <T> InterfaceC36625m<T> m149406a3(@NotNull final InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149353N1(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.a0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.m149410b3(interfaceC36625m, obj);
            }
        });
    }

    @NotNull
    /* renamed from: b1 */
    public static final <T, C extends Collection<? super T>> C m149408b1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : interfaceC36625m) {
            if (predicate.invoke(t11).booleanValue()) {
                destination.add(t11);
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: b2 */
    public static final <T> Double m149409b2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = selector.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, selector.invoke(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: b3 */
    public static final Object m149410b3(InterfaceC36625m interfaceC36625m, Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalArgumentException("null element found in " + interfaceC36625m + '.');
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @InterfaceC35063f
    /* renamed from: c1 */
    public static final <T> T m149412c1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : interfaceC36625m) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: c2 */
    public static final <T> Float m149413c2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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
    @NotNull
    /* renamed from: c3 */
    public static final <T, R> InterfaceC36625m<R> m149414c3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        return C36633q.m149599b(new SequencesKt___SequencesKt$runningFold$1(r11, interfaceC36625m, operation, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @InterfaceC35063f
    /* renamed from: d1 */
    public static final <T> T m149416d1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        for (T t12 : interfaceC36625m) {
            if (predicate.invoke(t12).booleanValue()) {
                t11 = t12;
            }
        }
        return t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: d2 */
    public static final <T, R> R m149417d2(InterfaceC36625m<? extends T> interfaceC36625m, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: d3 */
    public static final <T, R> InterfaceC36625m<R> m149418d3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        return C36633q.m149599b(new SequencesKt___SequencesKt$runningFoldIndexed$1(r11, interfaceC36625m, operation, null));
    }

    /* renamed from: e1 */
    public static final <T> T m149420e1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: e2 */
    public static final <T, R> R m149421e2(InterfaceC36625m<? extends T> interfaceC36625m, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: e3 */
    public static final <S, T extends S> InterfaceC36625m<S> m149422e3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        return C36633q.m149599b(new SequencesKt___SequencesKt$runningReduce$1(interfaceC36625m, operation, null));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* renamed from: f1 */
    public static final <T> T m149424f1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : interfaceC36625m) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: f2 */
    public static final <T extends Comparable<? super T>> T m149425f2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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
    @NotNull
    /* renamed from: f3 */
    public static final <S, T extends S> InterfaceC36625m<S> m149426f3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        return C36633q.m149599b(new SequencesKt___SequencesKt$runningReduceIndexed$1(interfaceC36625m, operation, null));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: g1 */
    public static final <T, R> R m149428g1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends R> transform) {
        R rInvoke;
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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
        throw new NoSuchElementException("No element of the sequence was transformed to a non-null value.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: g2 */
    public static final Double m149429g2(@NotNull InterfaceC36625m<Double> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Double> it = interfaceC36625m.iterator();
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
    @NotNull
    /* renamed from: g3 */
    public static final <T, R> InterfaceC36625m<R> m149430g3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        return m149414c3(interfaceC36625m, r11, operation);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: h1 */
    public static final <T, R> R m149432h1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            R rInvoke = transform.invoke(it.next());
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: h2 */
    public static final Float m149433h2(@NotNull InterfaceC36625m<Float> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Float> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: h3 */
    public static final <T, R> InterfaceC36625m<R> m149434h3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        return m149418d3(interfaceC36625m, r11, operation);
    }

    /* renamed from: i0 */
    public static final <T> boolean m149435i0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    /* renamed from: i1 */
    public static <T> T m149436i1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: i2 */
    public static final double m149437i2(@NotNull InterfaceC36625m<Double> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Double> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    /* renamed from: i3 */
    public static final <T> T m149438i3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Sequence has more than one element.");
        }
        return next;
    }

    /* renamed from: j0 */
    public static final <T> boolean m149439j0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return interfaceC36625m.iterator().hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @Nullable
    /* renamed from: j1 */
    public static final <T> T m149440j1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : interfaceC36625m) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: j2 */
    public static final float m149441j2(@NotNull InterfaceC36625m<Float> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Float> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* renamed from: j3 */
    public static final <T> T m149442j3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        boolean z11 = false;
        for (T t12 : interfaceC36625m) {
            if (predicate.invoke(t12).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Sequence contains more than one matching element.");
                }
                z11 = true;
                t11 = t12;
            }
        }
        if (z11) {
            return t11;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* renamed from: k0 */
    public static final <T> boolean m149443k0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: k1 */
    public static <T, R> InterfaceC36625m<R> m149444k1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return new C36617i(interfaceC36625m, transform, SequencesKt___SequencesKt$flatMap$2.INSTANCE);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    @NotNull
    /* renamed from: k2 */
    public static final <T extends Comparable<? super T>> T m149445k2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @Nullable
    /* renamed from: k3 */
    public static final <T> T m149446k3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    @NotNull
    /* renamed from: l0 */
    public static <T> Iterable<T> m149447l0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return new C36592a(interfaceC36625m);
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: l1 */
    public static final <T, R> InterfaceC36625m<R> m149448l1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return SequencesKt__SequencesKt.m149286m(interfaceC36625m, transform, SequencesKt___SequencesKt$flatMapIndexed$1.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: l2 */
    public static final <T> T m149449l2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    @Nullable
    /* renamed from: l3 */
    public static final <T> T m149450l3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        boolean z11 = false;
        T t11 = null;
        for (T t12 : interfaceC36625m) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: m0 */
    public static final <T> InterfaceC36625m<T> m149451m0(InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return interfaceC36625m;
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: m1 */
    public static final <T, R, C extends Collection<? super R>> C m149452m1(InterfaceC36625m<? extends T> interfaceC36625m, C destination, InterfaceC39214p<? super Integer, ? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        for (T t11 : interfaceC36625m) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i11), t11));
            i11 = i12;
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: m2 */
    public static final <T> T m149453m2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @NotNull
    /* renamed from: m3 */
    public static final <T extends Comparable<? super T>> InterfaceC36625m<T> m149454m3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return new C36599h(interfaceC36625m);
    }

    @NotNull
    /* renamed from: n0 */
    public static final <T, K, V> Map<K, V> m149455n0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(it.next());
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC38925j(name = "flatMapIndexedSequence")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: n1 */
    public static final <T, R> InterfaceC36625m<R> m149456n1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return SequencesKt__SequencesKt.m149286m(interfaceC36625m, transform, SequencesKt___SequencesKt$flatMapIndexed$2.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: n2 */
    public static final <T, R extends Comparable<? super R>> T m149457n2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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
    /* renamed from: n3 */
    public static final <T, R extends Comparable<? super R>> InterfaceC36625m<T> m149458n3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m149470q3(interfaceC36625m, new C3132g.a(selector));
    }

    @NotNull
    /* renamed from: o0 */
    public static final <T, K> Map<K, T> m149459o0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t11 : interfaceC36625m) {
            linkedHashMap.put(keySelector.invoke(t11), t11);
        }
        return linkedHashMap;
    }

    @InterfaceC38925j(name = "flatMapIndexedSequenceTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: o1 */
    public static final <T, R, C extends Collection<? super R>> C m149460o1(InterfaceC36625m<? extends T> interfaceC36625m, C destination, InterfaceC39214p<? super Integer, ? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        for (T t11 : interfaceC36625m) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            C35396m0.m142730t0(destination, transform.invoke(Integer.valueOf(i11), t11));
            i11 = i12;
        }
        return destination;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: o2 */
    public static final <T, R extends Comparable<? super R>> T m149461o2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @NotNull
    /* renamed from: o3 */
    public static final <T, R extends Comparable<? super R>> InterfaceC36625m<T> m149462o3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m149470q3(interfaceC36625m, new C3132g.c(selector));
    }

    @NotNull
    /* renamed from: p0 */
    public static final <T, K, V> Map<K, V> m149463p0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t11 : interfaceC36625m) {
            linkedHashMap.put(keySelector.invoke(t11), valueTransform.invoke(t11));
        }
        return linkedHashMap;
    }

    @InterfaceC38925j(name = "flatMapIterable")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: p1 */
    public static final <T, R> InterfaceC36625m<R> m149464p1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(transform, "transform");
        return new C36617i(interfaceC36625m, transform, SequencesKt___SequencesKt$flatMap$1.INSTANCE);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: p2 */
    public static final <T> double m149465p2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, selector.invoke(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: p3 */
    public static final <T extends Comparable<? super T>> InterfaceC36625m<T> m149466p3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149470q3(interfaceC36625m, C3132g.m5196x());
    }

    @NotNull
    /* renamed from: q0 */
    public static final <T, K, M extends Map<? super K, ? super T>> M m149467q0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (T t11 : interfaceC36625m) {
            destination.put(keySelector.invoke(t11), t11);
        }
        return destination;
    }

    @InterfaceC38925j(name = "flatMapIterableTo")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: q1 */
    public static final <T, R, C extends Collection<? super R>> C m149468q1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(destination, transform.invoke(it.next()));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: q2 */
    public static final <T> float m149469q2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, selector.invoke(it.next()).floatValue());
        }
        return fFloatValue;
    }

    @NotNull
    /* renamed from: q3 */
    public static <T> InterfaceC36625m<T> m149470q3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return new C36600i(interfaceC36625m, comparator);
    }

    @NotNull
    /* renamed from: r0 */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M m149471r0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (T t11 : interfaceC36625m) {
            destination.put(keySelector.invoke(t11), valueTransform.invoke(t11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: r1 */
    public static final <T, R, C extends Collection<? super R>> C m149472r1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            C35396m0.m142730t0(destination, transform.invoke(it.next()));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: r2 */
    public static final <T, R extends Comparable<? super R>> R m149473r2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: r3 */
    public static final <T> int m149474r3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Integer> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += selector.invoke(it.next()).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: s0 */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M m149475s0(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(it.next());
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    /* renamed from: s1 */
    public static final <T, R> R m149476s1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            r11 = operation.invoke(r11, it.next());
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: s2 */
    public static final <T, R extends Comparable<? super R>> R m149477s2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: s3 */
    public static final <T> double m149478s3(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += selector.invoke(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: t0 */
    public static final <K, V> Map<K, V> m149479t0(@NotNull InterfaceC36625m<? extends K> interfaceC36625m, @NotNull InterfaceC39210l<? super K, ? extends V> valueSelector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (K k11 : interfaceC36625m) {
            linkedHashMap.put(k11, valueSelector.invoke(k11));
        }
        return linkedHashMap;
    }

    /* renamed from: t1 */
    public static final <T, R> R m149480t1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(operation, "operation");
        int i11 = 0;
        for (T t11 : interfaceC36625m) {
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
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: t2 */
    public static final <T> Double m149481t2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = selector.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, selector.invoke(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC38925j(name = "sumOfByte")
    /* renamed from: t3 */
    public static final int m149482t3(@NotNull InterfaceC36625m<Byte> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Byte> it = interfaceC36625m.iterator();
        int iByteValue = 0;
        while (it.hasNext()) {
            iByteValue += it.next().byteValue();
        }
        return iByteValue;
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: u0 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m149483u0(@NotNull InterfaceC36625m<? extends K> interfaceC36625m, @NotNull M destination, @NotNull InterfaceC39210l<? super K, ? extends V> valueSelector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (K k11 : interfaceC36625m) {
            destination.put(k11, valueSelector.invoke(k11));
        }
        return destination;
    }

    /* renamed from: u1 */
    public static final <T> void m149484u1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, C35487h2> action) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(action, "action");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: u2 */
    public static final <T> Float m149485u2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = selector.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, selector.invoke(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    /* renamed from: u3 */
    public static final double m149486u3(@NotNull InterfaceC36625m<Double> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Double> it = interfaceC36625m.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "averageOfByte")
    /* renamed from: v0 */
    public static final double m149487v0(@NotNull InterfaceC36625m<Byte> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Byte> it = interfaceC36625m.iterator();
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

    /* renamed from: v1 */
    public static final <T> void m149488v1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39214p<? super Integer, ? super T, C35487h2> action) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(action, "action");
        int i11 = 0;
        for (T t11 : interfaceC36625m) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            action.invoke(Integer.valueOf(i11), t11);
            i11 = i12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: v2 */
    public static final <T, R> R m149489v2(InterfaceC36625m<? extends T> interfaceC36625m, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: v3 */
    public static final <T> double m149490v3(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += selector.invoke(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "averageOfDouble")
    /* renamed from: w0 */
    public static final double m149491w0(@NotNull InterfaceC36625m<Double> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Double> it = interfaceC36625m.iterator();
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

    @NotNull
    /* renamed from: w1 */
    public static final <T, K> Map<K, List<T>> m149492w1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t11 : interfaceC36625m) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: w2 */
    public static final <T, R> R m149493w2(InterfaceC36625m<? extends T> interfaceC36625m, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC38925j(name = "sumOfFloat")
    /* renamed from: w3 */
    public static final float m149494w3(@NotNull InterfaceC36625m<Float> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Float> it = interfaceC36625m.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += it.next().floatValue();
        }
        return fFloatValue;
    }

    @InterfaceC38925j(name = "averageOfFloat")
    /* renamed from: x0 */
    public static final double m149495x0(@NotNull InterfaceC36625m<Float> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Float> it = interfaceC36625m.iterator();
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

    @NotNull
    /* renamed from: x1 */
    public static final <T, K, V> Map<K, List<V>> m149496x1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t11 : interfaceC36625m) {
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

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: x2 */
    public static final <T extends Comparable<? super T>> T m149497x2(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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

    @InterfaceC38925j(name = "sumOfInt")
    /* renamed from: x3 */
    public static final int m149498x3(@NotNull InterfaceC36625m<Integer> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Integer> it = interfaceC36625m.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @InterfaceC38925j(name = "averageOfInt")
    /* renamed from: y0 */
    public static final double m149499y0(@NotNull InterfaceC36625m<Integer> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Integer> it = interfaceC36625m.iterator();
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

    @NotNull
    /* renamed from: y1 */
    public static final <T, K, M extends Map<? super K, List<T>>> M m149500y1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (T t11 : interfaceC36625m) {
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
    @Nullable
    /* renamed from: y2 */
    public static final Double m149501y2(@NotNull InterfaceC36625m<Double> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Double> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: y3 */
    public static final <T> int m149502y3(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, Integer> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += selector.invoke(it.next()).intValue();
        }
        return iIntValue;
    }

    @InterfaceC38925j(name = "averageOfLong")
    /* renamed from: z0 */
    public static final double m149503z0(@NotNull InterfaceC36625m<Long> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Long> it = interfaceC36625m.iterator();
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

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: z1 */
    public static final <T, K, V, M extends Map<? super K, List<V>>> M m149504z1(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (T t11 : interfaceC36625m) {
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
    @Nullable
    /* renamed from: z2 */
    public static final Float m149505z2(@NotNull InterfaceC36625m<Float> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Float> it = interfaceC36625m.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC38925j(name = "sumOfLong")
    /* renamed from: z3 */
    public static final long m149506z3(@NotNull InterfaceC36625m<Long> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Iterator<Long> it = interfaceC36625m.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().longValue();
        }
        return jLongValue;
    }

    /* renamed from: N2 */
    public static final Object m149354N2(InterfaceC39210l interfaceC39210l, Object obj) {
        interfaceC39210l.invoke(obj);
        return obj;
    }

    /* renamed from: P2 */
    public static final Object m149362P2(InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        interfaceC39214p.invoke(Integer.valueOf(i11), obj);
        return obj;
    }

    /* renamed from: T3 */
    public static final Pair m149379T3(Object obj, Object obj2) {
        return C35632j1.m144207a(obj, obj2);
    }

    /* renamed from: W3 */
    public static final Pair m149391W3(Object obj, Object obj2) {
        return C35632j1.m144207a(obj, obj2);
    }

    /* renamed from: H0 */
    public static final Object m149328H0(Object obj) {
        return obj;
    }
}
