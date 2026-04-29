package c50;

import j50.InterfaceC35063f;
import java.util.Comparator;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c50.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3132g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$a */
    public static final class a<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39210l<T, Comparable<?>> f3746a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC39210l<? super T, ? extends Comparable<?>> interfaceC39210l) {
            this.f3746a = interfaceC39210l;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            InterfaceC39210l<T, Comparable<?>> interfaceC39210l = this.f3746a;
            return C3132g.m5184l(interfaceC39210l.invoke(t11), interfaceC39210l.invoke(t12));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$3\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$b */
    public static final class b<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Comparator<? super K> f3747a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<T, K> f3748b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Comparator<? super K> comparator, InterfaceC39210l<? super T, ? extends K> interfaceC39210l) {
            this.f3747a = comparator;
            this.f3748b = interfaceC39210l;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            Comparator<? super K> comparator = this.f3747a;
            InterfaceC39210l<T, K> interfaceC39210l = this.f3748b;
            return comparator.compare(interfaceC39210l.invoke(t11), interfaceC39210l.invoke(t12));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$c */
    public static final class c<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39210l<T, Comparable<?>> f3749a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC39210l<? super T, ? extends Comparable<?>> interfaceC39210l) {
            this.f3749a = interfaceC39210l;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            InterfaceC39210l<T, Comparable<?>> interfaceC39210l = this.f3749a;
            return C3132g.m5184l(interfaceC39210l.invoke(t12), interfaceC39210l.invoke(t11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$2\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$d */
    public static final class d<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Comparator<? super K> f3750a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<T, K> f3751b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Comparator<? super K> comparator, InterfaceC39210l<? super T, ? extends K> interfaceC39210l) {
            this.f3750a = comparator;
            this.f3751b = interfaceC39210l;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            Comparator<? super K> comparator = this.f3750a;
            InterfaceC39210l<T, K> interfaceC39210l = this.f3751b;
            return comparator.compare(interfaceC39210l.invoke(t12), interfaceC39210l.invoke(t11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$e */
    public static final class e<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Comparator<T> f3752a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<T, Comparable<?>> f3753b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Comparator<T> comparator, InterfaceC39210l<? super T, ? extends Comparable<?>> interfaceC39210l) {
            this.f3752a = comparator;
            this.f3753b = interfaceC39210l;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            int iCompare = this.f3752a.compare(t11, t12);
            if (iCompare != 0) {
                return iCompare;
            }
            InterfaceC39210l<T, Comparable<?>> interfaceC39210l = this.f3753b;
            return C3132g.m5184l(interfaceC39210l.invoke(t11), interfaceC39210l.invoke(t12));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$f */
    public static final class f<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Comparator<T> f3754a;

        /* renamed from: b */
        public final /* synthetic */ Comparator<? super K> f3755b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39210l<T, K> f3756c;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Comparator<T> comparator, Comparator<? super K> comparator2, InterfaceC39210l<? super T, ? extends K> interfaceC39210l) {
            this.f3754a = comparator;
            this.f3755b = comparator2;
            this.f3756c = interfaceC39210l;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            int iCompare = this.f3754a.compare(t11, t12);
            if (iCompare != 0) {
                return iCompare;
            }
            Comparator<? super K> comparator = this.f3755b;
            InterfaceC39210l<T, K> interfaceC39210l = this.f3756c;
            return comparator.compare(interfaceC39210l.invoke(t11), interfaceC39210l.invoke(t12));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenByDescending$1\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$g */
    public static final class g<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Comparator<T> f3757a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<T, Comparable<?>> f3758b;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Comparator<T> comparator, InterfaceC39210l<? super T, ? extends Comparable<?>> interfaceC39210l) {
            this.f3757a = comparator;
            this.f3758b = interfaceC39210l;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            int iCompare = this.f3757a.compare(t11, t12);
            if (iCompare != 0) {
                return iCompare;
            }
            InterfaceC39210l<T, Comparable<?>> interfaceC39210l = this.f3758b;
            return C3132g.m5184l(interfaceC39210l.invoke(t12), interfaceC39210l.invoke(t11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenByDescending$2\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$h */
    public static final class h<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Comparator<T> f3759a;

        /* renamed from: b */
        public final /* synthetic */ Comparator<? super K> f3760b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39210l<T, K> f3761c;

        /* JADX WARN: Multi-variable type inference failed */
        public h(Comparator<T> comparator, Comparator<? super K> comparator2, InterfaceC39210l<? super T, ? extends K> interfaceC39210l) {
            this.f3759a = comparator;
            this.f3760b = comparator2;
            this.f3761c = interfaceC39210l;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            int iCompare = this.f3759a.compare(t11, t12);
            if (iCompare != 0) {
                return iCompare;
            }
            Comparator<? super K> comparator = this.f3760b;
            InterfaceC39210l<T, K> interfaceC39210l = this.f3761c;
            return comparator.compare(interfaceC39210l.invoke(t12), interfaceC39210l.invoke(t11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenComparator$1\n*L\n1#1,328:1\n*E\n"})
    /* renamed from: c50.g$i */
    public static final class i<T> implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Comparator<T> f3762a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39214p<T, T, Integer> f3763b;

        /* JADX WARN: Multi-variable type inference failed */
        public i(Comparator<T> comparator, InterfaceC39214p<? super T, ? super T, Integer> interfaceC39214p) {
            this.f3762a = comparator;
            this.f3763b = interfaceC39214p;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            int iCompare = this.f3762a.compare(t11, t12);
            return iCompare != 0 ? iCompare : this.f3763b.invoke(t11, t12).intValue();
        }
    }

    /* renamed from: p */
    public static final <T> int m5188p(T t11, T t12, InterfaceC39210l<? super T, ? extends Comparable<?>>[] interfaceC39210lArr) {
        for (InterfaceC39210l<? super T, ? extends Comparable<?>> interfaceC39210l : interfaceC39210lArr) {
            int iM5184l = m5184l(interfaceC39210l.invoke(t11), interfaceC39210l.invoke(t12));
            if (iM5184l != 0) {
                return iM5184l;
            }
        }
        return 0;
    }

    @InterfaceC35063f
    /* renamed from: B */
    public static final <T, K> Comparator<T> m5166B(Comparator<T> comparator, Comparator<? super K> comparator2, InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(comparator, "<this>");
        C35645f0.m144276p(comparator2, "comparator");
        C35645f0.m144276p(selector, "selector");
        return new f(comparator, comparator2, selector);
    }

    @InterfaceC35063f
    /* renamed from: C */
    public static final <T> Comparator<T> m5167C(Comparator<T> comparator, InterfaceC39210l<? super T, ? extends Comparable<?>> selector) {
        C35645f0.m144276p(comparator, "<this>");
        C35645f0.m144276p(selector, "selector");
        return new e(comparator, selector);
    }

    @InterfaceC35063f
    /* renamed from: D */
    public static final <T, K> Comparator<T> m5168D(Comparator<T> comparator, Comparator<? super K> comparator2, InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(comparator, "<this>");
        C35645f0.m144276p(comparator2, "comparator");
        C35645f0.m144276p(selector, "selector");
        return new h(comparator, comparator2, selector);
    }

    @InterfaceC35063f
    /* renamed from: E */
    public static final <T> Comparator<T> m5169E(Comparator<T> comparator, InterfaceC39210l<? super T, ? extends Comparable<?>> selector) {
        C35645f0.m144276p(comparator, "<this>");
        C35645f0.m144276p(selector, "selector");
        return new g(comparator, selector);
    }

    @InterfaceC35063f
    /* renamed from: F */
    public static final <T> Comparator<T> m5170F(Comparator<T> comparator, InterfaceC39214p<? super T, ? super T, Integer> comparison) {
        C35645f0.m144276p(comparator, "<this>");
        C35645f0.m144276p(comparison, "comparison");
        return new i(comparator, comparison);
    }

    @NotNull
    /* renamed from: G */
    public static final <T> Comparator<T> m5171G(@NotNull final Comparator<T> comparator, @NotNull final Comparator<? super T> comparator2) {
        C35645f0.m144276p(comparator, "<this>");
        C35645f0.m144276p(comparator2, "comparator");
        return new Comparator() { // from class: c50.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3132g.m5172H(comparator, comparator2, obj, obj2);
            }
        };
    }

    @InterfaceC35063f
    /* renamed from: f */
    public static final <T, K> Comparator<T> m5178f(Comparator<? super K> comparator, InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        return new b(comparator, selector);
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final <T> Comparator<T> m5179g(InterfaceC39210l<? super T, ? extends Comparable<?>> selector) {
        C35645f0.m144276p(selector, "selector");
        return new a(selector);
    }

    @NotNull
    /* renamed from: h */
    public static final <T> Comparator<T> m5180h(@NotNull final InterfaceC39210l<? super T, ? extends Comparable<?>>... selectors) {
        C35645f0.m144276p(selectors, "selectors");
        if (selectors.length > 0) {
            return new Comparator() { // from class: c50.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C3132g.m5181i(selectors, obj, obj2);
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @InterfaceC35063f
    /* renamed from: j */
    public static final <T, K> Comparator<T> m5182j(Comparator<? super K> comparator, InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        return new d(comparator, selector);
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final <T> Comparator<T> m5183k(InterfaceC39210l<? super T, ? extends Comparable<?>> selector) {
        C35645f0.m144276p(selector, "selector");
        return new c(selector);
    }

    /* renamed from: l */
    public static <T extends Comparable<?>> int m5184l(@Nullable T t11, @Nullable T t12) {
        if (t11 == t12) {
            return 0;
        }
        if (t11 == null) {
            return -1;
        }
        if (t12 == null) {
            return 1;
        }
        return t11.compareTo(t12);
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final <T, K> int m5185m(T t11, T t12, Comparator<? super K> comparator, InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        return comparator.compare(selector.invoke(t11), selector.invoke(t12));
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final <T> int m5186n(T t11, T t12, InterfaceC39210l<? super T, ? extends Comparable<?>> selector) {
        C35645f0.m144276p(selector, "selector");
        return m5184l(selector.invoke(t11), selector.invoke(t12));
    }

    /* renamed from: o */
    public static final <T> int m5187o(T t11, T t12, @NotNull InterfaceC39210l<? super T, ? extends Comparable<?>>... selectors) {
        C35645f0.m144276p(selectors, "selectors");
        if (selectors.length > 0) {
            return m5188p(t11, t12, selectors);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @NotNull
    /* renamed from: q */
    public static <T extends Comparable<? super T>> Comparator<T> m5189q() {
        C3135j c3135j = C3135j.f3764a;
        C35645f0.m144274n(c3135j, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return c3135j;
    }

    @NotNull
    /* renamed from: s */
    public static final <T> Comparator<T> m5191s(@NotNull final Comparator<? super T> comparator) {
        C35645f0.m144276p(comparator, "comparator");
        return new Comparator() { // from class: c50.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3132g.m5192t(comparator, obj, obj2);
            }
        };
    }

    /* renamed from: t */
    public static final int m5192t(Comparator comparator, Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return comparator.compare(obj, obj2);
    }

    @NotNull
    /* renamed from: v */
    public static final <T> Comparator<T> m5194v(@NotNull final Comparator<? super T> comparator) {
        C35645f0.m144276p(comparator, "comparator");
        return new Comparator() { // from class: c50.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3132g.m5195w(comparator, obj, obj2);
            }
        };
    }

    /* renamed from: w */
    public static final int m5195w(Comparator comparator, Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return 1;
        }
        if (obj2 == null) {
            return -1;
        }
        return comparator.compare(obj, obj2);
    }

    @NotNull
    /* renamed from: x */
    public static <T extends Comparable<? super T>> Comparator<T> m5196x() {
        C3136k c3136k = C3136k.f3765a;
        C35645f0.m144274n(c3136k, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>");
        return c3136k;
    }

    @NotNull
    /* renamed from: y */
    public static final <T> Comparator<T> m5197y(@NotNull Comparator<T> comparator) {
        C35645f0.m144276p(comparator, "<this>");
        if (comparator instanceof C3137l) {
            return ((C3137l) comparator).m5249a();
        }
        C3135j c3135j = C3135j.f3764a;
        if (C35645f0.m144267g(comparator, c3135j)) {
            C3136k c3136k = C3136k.f3765a;
            C35645f0.m144274n(c3136k, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed>");
            return c3136k;
        }
        if (!C35645f0.m144267g(comparator, C3136k.f3765a)) {
            return new C3137l(comparator);
        }
        C35645f0.m144274n(c3135j, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed>");
        return c3135j;
    }

    @NotNull
    /* renamed from: z */
    public static final <T> Comparator<T> m5198z(@NotNull final Comparator<T> comparator, @NotNull final Comparator<? super T> comparator2) {
        C35645f0.m144276p(comparator, "<this>");
        C35645f0.m144276p(comparator2, "comparator");
        return new Comparator() { // from class: c50.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3132g.m5165A(comparator, comparator2, obj, obj2);
            }
        };
    }

    /* renamed from: A */
    public static final int m5165A(Comparator comparator, Comparator comparator2, Object obj, Object obj2) {
        int iCompare = comparator.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        return comparator2.compare(obj, obj2);
    }

    /* renamed from: H */
    public static final int m5172H(Comparator comparator, Comparator comparator2, Object obj, Object obj2) {
        int iCompare = comparator.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        return comparator2.compare(obj2, obj);
    }

    /* renamed from: i */
    public static final int m5181i(InterfaceC39210l[] interfaceC39210lArr, Object obj, Object obj2) {
        return m5188p(obj, obj2, interfaceC39210lArr);
    }

    @InterfaceC35063f
    /* renamed from: r */
    public static final <T extends Comparable<? super T>> Comparator<T> m5190r() {
        return m5191s(m5189q());
    }

    @InterfaceC35063f
    /* renamed from: u */
    public static final <T extends Comparable<? super T>> Comparator<T> m5193u() {
        return m5194v(m5189q());
    }
}
