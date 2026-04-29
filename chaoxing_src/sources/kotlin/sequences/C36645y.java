package kotlin.sequences;

import j50.InterfaceC35063f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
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
@InterfaceC35673t0({"SMAP\n_SequencesJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _SequencesJvm.kt\nkotlin/sequences/SequencesKt___SequencesJvmKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,172:1\n1463#2,14:173\n1923#2,14:187\n*S KotlinDebug\n*F\n+ 1 _SequencesJvm.kt\nkotlin/sequences/SequencesKt___SequencesJvmKt\n*L\n89#1:173,14\n126#1:187,14\n*E\n"})
/* renamed from: kotlin.sequences.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36645y extends SequencesKt__SequencesKt {
    @NotNull
    /* renamed from: H */
    public static final <R> InterfaceC36625m<R> m149615H(@NotNull InterfaceC36625m<?> interfaceC36625m, @NotNull final Class<R> klass) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(klass, "klass");
        InterfaceC36625m<R> interfaceC36625mM149360P0 = SequencesKt___SequencesKt.m149360P0(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.x
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C36645y.m149616I(klass, obj));
            }
        });
        C35645f0.m144274n(interfaceC36625mM149360P0, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesJvmKt.filterIsInstance>");
        return interfaceC36625mM149360P0;
    }

    @NotNull
    /* renamed from: J */
    public static final <C extends Collection<? super R>, R> C m149617J(@NotNull InterfaceC36625m<?> interfaceC36625m, @NotNull C destination, @NotNull Class<R> klass) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(klass, "klass");
        for (Object obj : interfaceC36625m) {
            if (klass.isInstance(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: K */
    public static final /* synthetic */ Comparable m149618K(InterfaceC36625m interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return SequencesKt___SequencesKt.m149425f2(interfaceC36625m);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: L */
    public static final /* synthetic */ Double m149619L(InterfaceC36625m interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return SequencesKt___SequencesKt.m149429g2(interfaceC36625m);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: M */
    public static final /* synthetic */ Float m149620M(InterfaceC36625m interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return SequencesKt___SequencesKt.m149433h2(interfaceC36625m);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: N */
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T m149621N(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends R> selector) {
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

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: O */
    public static final /* synthetic */ Object m149622O(InterfaceC36625m interfaceC36625m, Comparator comparator) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return SequencesKt___SequencesKt.m149449l2(interfaceC36625m, comparator);
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: P */
    public static final /* synthetic */ Comparable m149623P(InterfaceC36625m interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return SequencesKt___SequencesKt.m149497x2(interfaceC36625m);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: Q */
    public static final /* synthetic */ Double m149624Q(InterfaceC36625m interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return SequencesKt___SequencesKt.m149501y2(interfaceC36625m);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: R */
    public static final /* synthetic */ Float m149625R(InterfaceC36625m interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return SequencesKt___SequencesKt.m149505z2(interfaceC36625m);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: S */
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T m149626S(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends R> selector) {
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

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: T */
    public static final /* synthetic */ Object m149627T(InterfaceC36625m interfaceC36625m, Comparator comparator) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return SequencesKt___SequencesKt.m149314D2(interfaceC36625m, comparator);
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: U */
    public static final <T> BigDecimal m149628U(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends BigDecimal> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        Iterator<? extends T> it = interfaceC36625m.iterator();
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
    /* renamed from: V */
    public static final <T> BigInteger m149629V(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends BigInteger> selector) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        Iterator<? extends T> it = interfaceC36625m.iterator();
        while (it.hasNext()) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(it.next()));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @NotNull
    /* renamed from: W */
    public static final <T extends Comparable<? super T>> SortedSet<T> m149630W(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return (SortedSet) SequencesKt___SequencesKt.m149327G3(interfaceC36625m, new TreeSet());
    }

    @NotNull
    /* renamed from: X */
    public static final <T> SortedSet<T> m149631X(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (SortedSet) SequencesKt___SequencesKt.m149327G3(interfaceC36625m, new TreeSet(comparator));
    }

    /* renamed from: I */
    public static final boolean m149616I(Class cls, Object obj) {
        return cls.isInstance(obj);
    }
}
