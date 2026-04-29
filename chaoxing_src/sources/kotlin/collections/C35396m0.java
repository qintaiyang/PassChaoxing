package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35396m0 extends C35393l0 {
    @InterfaceC35063f
    /* renamed from: A0 */
    public static final <T> void m142704A0(Collection<? super T> collection, InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        m142715L0(collection, elements);
    }

    @InterfaceC35063f
    /* renamed from: B0 */
    public static final <T> void m142705B0(Collection<? super T> collection, T[] elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        m142716M0(collection, elements);
    }

    @InterfaceC35063f
    /* renamed from: C0 */
    public static final <T> void m142706C0(Collection<? super T> collection, Iterable<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        m142729s0(collection, elements);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: D0 */
    public static final <T> void m142707D0(Collection<? super T> collection, T t11) {
        C35645f0.m144276p(collection, "<this>");
        collection.add(t11);
    }

    @InterfaceC35063f
    /* renamed from: E0 */
    public static final <T> void m142708E0(Collection<? super T> collection, InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        m142730t0(collection, elements);
    }

    @InterfaceC35063f
    /* renamed from: F0 */
    public static final <T> void m142709F0(Collection<? super T> collection, T[] elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        m142731u0(collection, elements);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use removeAt(index) instead.", replaceWith = @InterfaceC36765z0(expression = "removeAt(index)", imports = {}))
    @InterfaceC35063f
    /* renamed from: G0 */
    public static final <T> T m142710G0(List<T> list, int i11) {
        C35645f0.m144276p(list, "<this>");
        return list.remove(i11);
    }

    @InterfaceC35063f
    /* renamed from: H0 */
    public static final <T> boolean m142711H0(Collection<? extends T> collection, T t11) {
        C35645f0.m144276p(collection, "<this>");
        return C35679w0.m144470a(collection).remove(t11);
    }

    /* renamed from: I0 */
    public static <T> boolean m142712I0(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return m142733w0(iterable, predicate, true);
    }

    /* renamed from: J0 */
    public static final <T> boolean m142713J0(@NotNull Collection<? super T> collection, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        return collection.removeAll(m142732v0(elements));
    }

    @InterfaceC35063f
    /* renamed from: K0 */
    public static final <T> boolean m142714K0(Collection<? extends T> collection, Collection<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        return C35679w0.m144470a(collection).removeAll(elements);
    }

    /* renamed from: L0 */
    public static final <T> boolean m142715L0(@NotNull Collection<? super T> collection, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        List listM149335I3 = SequencesKt___SequencesKt.m149335I3(elements);
        return !listM149335I3.isEmpty() && collection.removeAll(listM149335I3);
    }

    /* renamed from: M0 */
    public static final <T> boolean m142716M0(@NotNull Collection<? super T> collection, @NotNull T[] elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        return !(elements.length == 0) && collection.removeAll(C35407q.m143078t(elements));
    }

    /* renamed from: N0 */
    public static <T> boolean m142717N0(@NotNull List<T> list, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return m142734x0(list, predicate, true);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: O0 */
    public static <T> T m142718O0(@NotNull List<T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: P0 */
    public static final <T> T m142719P0(@NotNull List<T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Q0 */
    public static <T> T m142720Q0(@NotNull List<T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(C35381h0.m142537L(list));
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: R0 */
    public static <T> T m142721R0(@NotNull List<T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(C35381h0.m142537L(list));
    }

    /* renamed from: S0 */
    public static <T> boolean m142722S0(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return m142733w0(iterable, predicate, false);
    }

    /* renamed from: T0 */
    public static final <T> boolean m142723T0(@NotNull Collection<? super T> collection, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        return collection.retainAll(m142732v0(elements));
    }

    @InterfaceC35063f
    /* renamed from: U0 */
    public static final <T> boolean m142724U0(Collection<? extends T> collection, Collection<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        return C35679w0.m144470a(collection).retainAll(elements);
    }

    /* renamed from: V0 */
    public static final <T> boolean m142725V0(@NotNull Collection<? super T> collection, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        List listM149335I3 = SequencesKt___SequencesKt.m149335I3(elements);
        return !listM149335I3.isEmpty() ? collection.retainAll(listM149335I3) : m142728Y0(collection);
    }

    /* renamed from: W0 */
    public static final <T> boolean m142726W0(@NotNull Collection<? super T> collection, @NotNull T[] elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        return !(elements.length == 0) ? collection.retainAll(C35407q.m143078t(elements)) : m142728Y0(collection);
    }

    /* renamed from: X0 */
    public static final <T> boolean m142727X0(@NotNull List<T> list, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        return m142734x0(list, predicate, false);
    }

    /* renamed from: s0 */
    public static <T> boolean m142729s0(@NotNull Collection<? super T> collection, @NotNull Iterable<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator<? extends T> it = elements.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: t0 */
    public static <T> boolean m142730t0(@NotNull Collection<? super T> collection, @NotNull InterfaceC36625m<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends T> it = elements.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: u0 */
    public static <T> boolean m142731u0(@NotNull Collection<? super T> collection, @NotNull T[] elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        return collection.addAll(C35407q.m143078t(elements));
    }

    @NotNull
    /* renamed from: v0 */
    public static <T> Collection<T> m142732v0(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : C35411r0.m143288a6(iterable);
    }

    /* renamed from: x0 */
    public static final <T> boolean m142734x0(List<T> list, InterfaceC39210l<? super T, Boolean> interfaceC39210l, boolean z11) {
        int i11;
        if (!(list instanceof RandomAccess)) {
            C35645f0.m144274n(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return m142733w0(C35679w0.m144472c(list), interfaceC39210l, z11);
        }
        int iM142537L = C35381h0.m142537L(list);
        if (iM142537L >= 0) {
            int i12 = 0;
            i11 = 0;
            while (true) {
                T t11 = list.get(i12);
                if (interfaceC39210l.invoke(t11).booleanValue() != z11) {
                    if (i11 != i12) {
                        list.set(i11, t11);
                    }
                    i11++;
                }
                if (i12 == iM142537L) {
                    break;
                }
                i12++;
            }
        } else {
            i11 = 0;
        }
        if (i11 >= list.size()) {
            return false;
        }
        int iM142537L2 = C35381h0.m142537L(list);
        if (i11 > iM142537L2) {
            return true;
        }
        while (true) {
            list.remove(iM142537L2);
            if (iM142537L2 == i11) {
                return true;
            }
            iM142537L2--;
        }
    }

    @InterfaceC35063f
    /* renamed from: y0 */
    public static final <T> void m142735y0(Collection<? super T> collection, Iterable<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        m142713J0(collection, elements);
    }

    @InterfaceC35063f
    /* renamed from: z0 */
    public static final <T> void m142736z0(Collection<? super T> collection, T t11) {
        C35645f0.m144276p(collection, "<this>");
        collection.remove(t11);
    }

    /* renamed from: Y0 */
    public static final boolean m142728Y0(Collection<?> collection) {
        boolean z11 = !collection.isEmpty();
        collection.clear();
        return z11;
    }

    /* renamed from: w0 */
    public static final <T> boolean m142733w0(Iterable<? extends T> iterable, InterfaceC39210l<? super T, Boolean> interfaceC39210l, boolean z11) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z12 = false;
        while (it.hasNext()) {
            if (interfaceC39210l.invoke(it.next()).booleanValue() == z11) {
                it.remove();
                z12 = true;
            }
        }
        return z12;
    }
}
