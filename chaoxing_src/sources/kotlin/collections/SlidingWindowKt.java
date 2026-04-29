package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.C36633q;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SlidingWindowKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SlidingWindow.kt\nkotlin/collections/SlidingWindowKt\n*L\n1#1,731:1\n19#2:732\n*E\n"})
    /* renamed from: kotlin.collections.SlidingWindowKt$a */
    public static final class C35338a<T> implements InterfaceC36625m<List<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36625m f133365a;

        /* renamed from: b */
        public final /* synthetic */ int f133366b;

        /* renamed from: c */
        public final /* synthetic */ int f133367c;

        /* renamed from: d */
        public final /* synthetic */ boolean f133368d;

        /* renamed from: e */
        public final /* synthetic */ boolean f133369e;

        public C35338a(InterfaceC36625m interfaceC36625m, int i11, int i12, boolean z11, boolean z12) {
            this.f133365a = interfaceC36625m;
            this.f133366b = i11;
            this.f133367c = i12;
            this.f133368d = z11;
            this.f133369e = z12;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<List<? extends T>> iterator() {
            return SlidingWindowKt.m140741b(this.f133365a.iterator(), this.f133366b, this.f133367c, this.f133368d, this.f133369e);
        }
    }

    /* renamed from: a */
    public static final void m140740a(int i11, int i12) {
        String str;
        if (i11 <= 0 || i12 <= 0) {
            if (i11 != i12) {
                str = "Both size " + i11 + " and step " + i12 + " must be greater than zero.";
            } else {
                str = "size " + i11 + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T> Iterator<List<T>> m140741b(@NotNull Iterator<? extends T> iterator, int i11, int i12, boolean z11, boolean z12) {
        C35645f0.m144276p(iterator, "iterator");
        return !iterator.hasNext() ? C35417t0.f133478a : C36633q.m149598a(new SlidingWindowKt$windowedIterator$1(i11, i12, iterator, z12, z11, null));
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC36625m<List<T>> m140742c(@NotNull InterfaceC36625m<? extends T> interfaceC36625m, int i11, int i12, boolean z11, boolean z12) {
        C35645f0.m144276p(interfaceC36625m, "<this>");
        m140740a(i11, i12);
        return new C35338a(interfaceC36625m, i11, i12, z11, z12);
    }
}
