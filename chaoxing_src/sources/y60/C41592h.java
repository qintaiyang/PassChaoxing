package y60;

import java.util.Iterator;
import java.util.List;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import kotlin.InterfaceC35332b1;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "StreamsKt")
/* renamed from: y60.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41592h {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,731:1\n31#2:732\n*E\n"})
    /* renamed from: y60.h$a */
    public static final class a<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ Stream f151019a;

        public a(Stream stream) {
            this.f151019a = stream;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            Iterator<T> it = this.f151019a.iterator();
            C35645f0.m144275o(it, "iterator(...)");
            return it;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,731:1\n39#2:732\n*E\n"})
    /* renamed from: y60.h$b */
    public static final class b implements InterfaceC36625m<Integer> {

        /* renamed from: a */
        public final /* synthetic */ IntStream f151020a;

        public b(IntStream intStream) {
            this.f151020a = intStream;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Integer> iterator() {
            PrimitiveIterator.OfInt it = this.f151020a.iterator();
            C35645f0.m144275o(it, "iterator(...)");
            return it;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,731:1\n47#2:732\n*E\n"})
    /* renamed from: y60.h$c */
    public static final class c implements InterfaceC36625m<Long> {

        /* renamed from: a */
        public final /* synthetic */ LongStream f151021a;

        public c(LongStream longStream) {
            this.f151021a = longStream;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Long> iterator() {
            PrimitiveIterator.OfLong it = this.f151021a.iterator();
            C35645f0.m144275o(it, "iterator(...)");
            return it;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,731:1\n55#2:732\n*E\n"})
    /* renamed from: y60.h$d */
    public static final class d implements InterfaceC36625m<Double> {

        /* renamed from: a */
        public final /* synthetic */ DoubleStream f151022a;

        public d(DoubleStream doubleStream) {
            this.f151022a = doubleStream;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Double> iterator() {
            PrimitiveIterator.OfDouble it = this.f151022a.iterator();
            C35645f0.m144275o(it, "iterator(...)");
            return it;
        }
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: b */
    public static final InterfaceC36625m<Double> m168429b(@NotNull DoubleStream doubleStream) {
        C35645f0.m144276p(doubleStream, "<this>");
        return new d(doubleStream);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: c */
    public static final InterfaceC36625m<Integer> m168430c(@NotNull IntStream intStream) {
        C35645f0.m144276p(intStream, "<this>");
        return new b(intStream);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: d */
    public static final InterfaceC36625m<Long> m168431d(@NotNull LongStream longStream) {
        C35645f0.m144276p(longStream, "<this>");
        return new c(longStream);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36625m<T> m168432e(@NotNull Stream<T> stream) {
        C35645f0.m144276p(stream, "<this>");
        return new a(stream);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: f */
    public static final <T> Stream<T> m168433f(@NotNull final InterfaceC36625m<? extends T> interfaceC36625m) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        Stream<T> stream = StreamSupport.stream(new Supplier() { // from class: y60.f
            @Override // java.util.function.Supplier
            public final Object get() {
                return C41592h.m168434g(interfaceC36625m);
            }
        }, 16, false);
        C35645f0.m144275o(stream, "stream(...)");
        return stream;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: h */
    public static final List<Double> m168435h(@NotNull DoubleStream doubleStream) {
        C35645f0.m144276p(doubleStream, "<this>");
        double[] array = doubleStream.toArray();
        C35645f0.m144275o(array, "toArray(...)");
        return C35407q.m143054p(array);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: i */
    public static final List<Integer> m168436i(@NotNull IntStream intStream) {
        C35645f0.m144276p(intStream, "<this>");
        int[] array = intStream.toArray();
        C35645f0.m144275o(array, "toArray(...)");
        return C35407q.m143066r(array);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: j */
    public static final List<Long> m168437j(@NotNull LongStream longStream) {
        C35645f0.m144276p(longStream, "<this>");
        long[] array = longStream.toArray();
        C35645f0.m144275o(array, "toArray(...)");
        return C35407q.m143072s(array);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: k */
    public static final <T> List<T> m168438k(@NotNull Stream<T> stream) {
        C35645f0.m144276p(stream, "<this>");
        Object objCollect = stream.collect(Collectors.toList());
        C35645f0.m144275o(objCollect, "collect(...)");
        return (List) objCollect;
    }

    /* renamed from: g */
    public static final Spliterator m168434g(InterfaceC36625m interfaceC36625m) {
        return Spliterators.spliteratorUnknownSize(interfaceC36625m.iterator(), 16);
    }
}
