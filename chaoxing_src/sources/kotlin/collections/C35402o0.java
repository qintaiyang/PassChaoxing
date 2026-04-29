package kotlin.collections;

import j50.InterfaceC35063f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_CollectionsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _CollectionsJvm.kt\nkotlin/collections/CollectionsKt___CollectionsJvmKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1999#2,14:169\n2423#2,14:183\n*S KotlinDebug\n*F\n+ 1 _CollectionsJvm.kt\nkotlin/collections/CollectionsKt___CollectionsJvmKt\n*L\n89#1:169,14\n126#1:183,14\n*E\n"})
/* renamed from: kotlin.collections.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35402o0 extends C35399n0 {
    @NotNull
    /* renamed from: h1 */
    public static <R> List<R> m142799h1(@NotNull Iterable<?> iterable, @NotNull Class<R> klass) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(klass, "klass");
        return (List) m142800i1(iterable, new ArrayList(), klass);
    }

    @NotNull
    /* renamed from: i1 */
    public static final <C extends Collection<? super R>, R> C m142800i1(@NotNull Iterable<?> iterable, @NotNull C destination, @NotNull Class<R> klass) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(klass, "klass");
        for (Object obj : iterable) {
            if (klass.isInstance(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: j1 */
    public static /* synthetic */ Comparable m142801j1(Iterable iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return C35411r0.m143256U3(iterable);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: k1 */
    public static final /* synthetic */ Double m142802k1(Iterable iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return C35411r0.m143261V3(iterable);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: l1 */
    public static final /* synthetic */ Float m142803l1(Iterable iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return C35411r0.m143266W3(iterable);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: m1 */
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T m142804m1(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends R> selector) {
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

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: n1 */
    public static final /* synthetic */ Object m142805n1(Iterable iterable, Comparator comparator) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35411r0.m143286a4(iterable, comparator);
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: o1 */
    public static final /* synthetic */ Comparable m142806o1(Iterable iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return C35411r0.m143346m4(iterable);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: p1 */
    public static final /* synthetic */ Double m142807p1(Iterable iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return C35411r0.m143351n4(iterable);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: q1 */
    public static final /* synthetic */ Float m142808q1(Iterable iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return C35411r0.m143356o4(iterable);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: r1 */
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T m142809r1(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends R> selector) {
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

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: s1 */
    public static final /* synthetic */ Object m142810s1(Iterable iterable, Comparator comparator) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35411r0.m143376s4(iterable, comparator);
    }

    /* renamed from: t1 */
    public static <T> void m142811t1(@NotNull List<T> list) {
        C35645f0.m144276p(list, "<this>");
        Collections.reverse(list);
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: u1 */
    public static final <T> BigDecimal m142812u1(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends BigDecimal> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(it.next()));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: v1 */
    public static final <T> BigInteger m142813v1(Iterable<? extends T> iterable, InterfaceC39210l<? super T, ? extends BigInteger> selector) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(it.next()));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @NotNull
    /* renamed from: w1 */
    public static final <T extends Comparable<? super T>> SortedSet<T> m142814w1(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return (SortedSet) C35411r0.m143263V5(iterable, new TreeSet());
    }

    @NotNull
    /* renamed from: x1 */
    public static final <T> SortedSet<T> m142815x1(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (SortedSet) C35411r0.m143263V5(iterable, new TreeSet(comparator));
    }
}
