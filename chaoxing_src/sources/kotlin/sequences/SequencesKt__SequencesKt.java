package kotlin.sequences;

import j50.InterfaceC35063f;
import j50.InterfaceC35066i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C35632j1;
import kotlin.InterfaceC35332b1;
import kotlin.Pair;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SequencesKt__SequencesKt extends C36635r {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n*L\n1#1,731:1\n*E\n"})
    /* renamed from: kotlin.sequences.SequencesKt__SequencesKt$a */
    public static final class C36588a<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39199a<Iterator<T>> f136309a;

        /* JADX WARN: Multi-variable type inference failed */
        public C36588a(InterfaceC39199a<? extends Iterator<? extends T>> interfaceC39199a) {
            this.f136309a = interfaceC39199a;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            return this.f136309a.invoke();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt\n*L\n1#1,731:1\n31#2:732\n*E\n"})
    /* renamed from: kotlin.sequences.SequencesKt__SequencesKt$b */
    public static final class C36589b<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ Iterator f136310a;

        public C36589b(Iterator it) {
            this.f136310a = it;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            return this.f136310a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt\n*L\n1#1,731:1\n49#2,11:732\n*E\n"})
    /* renamed from: kotlin.sequences.SequencesKt__SequencesKt$c */
    public static final class C36590c<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ Object f136311a;

        public C36590c(Object obj) {
            this.f136311a = obj;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            return new C36591d(this.f136311a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.sequences.SequencesKt__SequencesKt$d */
    public static final class C36591d<T> implements Iterator<T>, InterfaceC39452a {

        /* renamed from: a */
        public boolean f136312a = true;

        /* renamed from: b */
        public final /* synthetic */ T f136313b;

        public C36591d(T t11) {
            this.f136313b = t11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136312a;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f136312a) {
                throw new NoSuchElementException();
            }
            this.f136312a = false;
            return this.f136313b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @InterfaceC35332b1(version = "2.2")
    @NotNull
    /* renamed from: B */
    public static <T> InterfaceC36625m<T> m149272B(T t11) {
        return new C36590c(t11);
    }

    @NotNull
    /* renamed from: C */
    public static final <T> InterfaceC36625m<T> m149273C(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return C35340a0.m141351T5(elements);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: D */
    public static final <T> InterfaceC36625m<T> m149274D(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149275E(interfaceC36625m, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: E */
    public static final <T> InterfaceC36625m<T> m149275E(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull Random random) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(random, "random");
        return C36633q.m149599b(new SequencesKt__SequencesKt$shuffled$1(interfaceC36625m, random, null));
    }

    @NotNull
    /* renamed from: F */
    public static final <T, R> Pair<List<T>, List<R>> m149276F(@NotNull InterfaceC36625m<? extends Pair<? extends T, ? extends R>> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Pair<? extends T, ? extends R> pair : interfaceC36625m) {
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return C35632j1.m144207a(arrayList, arrayList2);
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final <T> InterfaceC36625m<T> m149282i(InterfaceC39199a<? extends Iterator<? extends T>> iterator) {
        C35645f0.m144276p(iterator, "iterator");
        return new C36588a(iterator);
    }

    @NotNull
    /* renamed from: j */
    public static <T> InterfaceC36625m<T> m149283j(@NotNull Iterator<? extends T> it) {
        C35645f0.m144276p(it, "<this>");
        return m149284k(new C36589b(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: k */
    public static <T> InterfaceC36625m<T> m149284k(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return interfaceC36625m instanceof C36601a ? interfaceC36625m : new C36601a(interfaceC36625m);
    }

    @NotNull
    /* renamed from: l */
    public static <T> InterfaceC36625m<T> m149285l() {
        return C36613g.f136348a;
    }

    @NotNull
    /* renamed from: m */
    public static final <T, C, R> InterfaceC36625m<R> m149286m(@NotNull InterfaceC36625m<? extends T> source, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends C> transform, @NotNull InterfaceC39210l<? super C, ? extends Iterator<? extends R>> iterator) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(transform, "transform");
        C35645f0.m144276p(iterator, "iterator");
        return C36633q.m149599b(new SequencesKt__SequencesKt$flatMapIndexed$1(source, transform, iterator, null));
    }

    @NotNull
    /* renamed from: n */
    public static <T> InterfaceC36625m<T> m149287n(@NotNull InterfaceC36625m<? extends InterfaceC36625m<? extends T>> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149288o(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.u
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.m149289p((InterfaceC36625m) obj);
            }
        });
    }

    /* renamed from: o */
    public static final <T, R> InterfaceC36625m<R> m149288o(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39210l<? super T, ? extends Iterator<? extends R>> interfaceC39210l) {
        return interfaceC36625m instanceof C36636r0 ? ((C36636r0) interfaceC36625m).m149608e(interfaceC39210l) : new C36617i(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.w
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.m149291r(obj);
            }
        }, interfaceC39210l);
    }

    /* renamed from: p */
    public static final Iterator m149289p(InterfaceC36625m it) {
        C35645f0.m144276p(it, "it");
        return it.iterator();
    }

    /* renamed from: q */
    public static final Iterator m149290q(Iterable it) {
        C35645f0.m144276p(it, "it");
        return it.iterator();
    }

    @InterfaceC38925j(name = "flattenSequenceOfIterable")
    @NotNull
    /* renamed from: s */
    public static final <T> InterfaceC36625m<T> m149292s(@NotNull InterfaceC36625m<? extends Iterable<? extends T>> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        return m149288o(interfaceC36625m, new InterfaceC39210l() { // from class: kotlin.sequences.v
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.m149290q((Iterable) obj);
            }
        });
    }

    @InterfaceC35066i
    @NotNull
    /* renamed from: t */
    public static <T> InterfaceC36625m<T> m149293t(@Nullable final T t11, @NotNull InterfaceC39210l<? super T, ? extends T> nextFunction) {
        C35645f0.m144276p(nextFunction, "nextFunction");
        return t11 == null ? C36613g.f136348a : new C36619j(new InterfaceC39199a() { // from class: kotlin.sequences.s
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return SequencesKt__SequencesKt.m149297x(t11);
            }
        }, nextFunction);
    }

    @NotNull
    /* renamed from: u */
    public static <T> InterfaceC36625m<T> m149294u(@NotNull final InterfaceC39199a<? extends T> nextFunction) {
        C35645f0.m144276p(nextFunction, "nextFunction");
        return m149284k(new C36619j(nextFunction, new InterfaceC39210l() { // from class: kotlin.sequences.t
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.m149296w(nextFunction, obj);
            }
        }));
    }

    @NotNull
    /* renamed from: v */
    public static <T> InterfaceC36625m<T> m149295v(@NotNull InterfaceC39199a<? extends T> seedFunction, @NotNull InterfaceC39210l<? super T, ? extends T> nextFunction) {
        C35645f0.m144276p(seedFunction, "seedFunction");
        C35645f0.m144276p(nextFunction, "nextFunction");
        return new C36619j(seedFunction, nextFunction);
    }

    /* renamed from: w */
    public static final Object m149296w(InterfaceC39199a interfaceC39199a, Object it) {
        C35645f0.m144276p(it, "it");
        return interfaceC39199a.invoke();
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: y */
    public static final <T> InterfaceC36625m<T> m149298y(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, @NotNull InterfaceC39199a<? extends InterfaceC36625m<? extends T>> defaultValue) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return C36633q.m149599b(new SequencesKt__SequencesKt$ifEmpty$1(interfaceC36625m, defaultValue, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: z */
    public static final <T> InterfaceC36625m<T> m149299z(InterfaceC36625m<? extends T> interfaceC36625m) {
        return interfaceC36625m == 0 ? m149285l() : interfaceC36625m;
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35063f
    /* renamed from: A */
    public static final <T> InterfaceC36625m<T> m149271A() {
        return m149285l();
    }

    /* renamed from: r */
    public static final Object m149291r(Object obj) {
        return obj;
    }

    /* renamed from: x */
    public static final Object m149297x(Object obj) {
        return obj;
    }
}
