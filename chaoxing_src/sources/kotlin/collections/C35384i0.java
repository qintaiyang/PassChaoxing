package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C35632j1;
import kotlin.InterfaceC36762y0;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35384i0 extends C35381h0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n*L\n1#1,70:1\n*E\n"})
    /* renamed from: kotlin.collections.i0$a */
    public static final class a<T> implements Iterable<T>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39199a<Iterator<T>> f133432a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC39199a<? extends Iterator<? extends T>> interfaceC39199a) {
            this.f133432a = interfaceC39199a;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f133432a.invoke();
        }
    }

    @InterfaceC35063f
    /* renamed from: c0 */
    public static final <T> Iterable<T> m142569c0(InterfaceC39199a<? extends Iterator<? extends T>> iterator) {
        C35645f0.m144276p(iterator, "iterator");
        return new a(iterator);
    }

    @InterfaceC36762y0
    /* renamed from: d0 */
    public static <T> int m142570d0(@NotNull Iterable<? extends T> iterable, int i11) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i11;
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: e0 */
    public static final <T> Integer m142571e0(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }

    @NotNull
    /* renamed from: f0 */
    public static <T> List<T> m142572f0(@NotNull Iterable<? extends Iterable<? extends T>> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Iterable<? extends T>> it = iterable.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, it.next());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g0 */
    public static final <T, R> Pair<List<T>, List<R>> m142573g0(@NotNull Iterable<? extends Pair<? extends T, ? extends R>> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        int iM142570d0 = m142570d0(iterable, 10);
        ArrayList arrayList = new ArrayList(iM142570d0);
        ArrayList arrayList2 = new ArrayList(iM142570d0);
        for (Pair<? extends T, ? extends R> pair : iterable) {
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return C35632j1.m144207a(arrayList, arrayList2);
    }
}
