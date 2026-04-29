package kotlin.collections;

import c50.C3132g;
import j50.InterfaceC35063f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,527:1\n1#2:528\n*E\n"})
/* renamed from: kotlin.collections.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35381h0 extends C35378g0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt$binarySearchBy$1\n*L\n1#1,527:1\n*E\n"})
    /* renamed from: kotlin.collections.h0$a */
    public static final class a<T> implements InterfaceC39210l<T, Integer> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39210l<T, K> f133430a;

        /* renamed from: b */
        /* JADX INFO: Incorrect field signature: TK; */
        public final /* synthetic */ Comparable f133431b;

        /* JADX WARN: Incorrect types in method signature: (Lq50/l<-TT;+TK;>;TK;)V */
        public a(InterfaceC39210l interfaceC39210l, Comparable comparable) {
            this.f133430a = interfaceC39210l;
            this.f133431b = comparable;
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(T t11) {
            return Integer.valueOf(C3132g.m5184l((Comparable) this.f133430a.invoke(t11), this.f133431b));
        }
    }

    /* renamed from: A */
    public static /* synthetic */ int m142526A(List list, Comparable comparable, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = list.size();
        }
        return m142561x(list, comparable, i11, i12);
    }

    /* renamed from: B */
    public static /* synthetic */ int m142527B(List list, Object obj, Comparator comparator, int i11, int i12, int i13, Object obj2) {
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = list.size();
        }
        return m142562y(list, obj, comparator, i11, i12);
    }

    /* renamed from: C */
    public static final <T, K extends Comparable<? super K>> int m142528C(@NotNull List<? extends T> list, @Nullable K k11, int i11, int i12, @NotNull InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m142560w(list, i11, i12, new a(selector, k11));
    }

    /* renamed from: D */
    public static /* synthetic */ int m142529D(List list, Comparable comparable, int i11, int i12, InterfaceC39210l selector, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = list.size();
        }
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m142560w(list, i11, i12, new a(selector, comparable));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: E */
    public static final <E> List<E> m142530E(int i11, @InterfaceC35330b InterfaceC39210l<? super List<E>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        List listM142516k = C35378g0.m142516k(i11);
        builderAction.invoke(listM142516k);
        return C35378g0.m142507b(listM142516k);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: F */
    public static final <E> List<E> m142531F(@InterfaceC35330b InterfaceC39210l<? super List<E>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        List listM142515j = C35378g0.m142515j();
        builderAction.invoke(listM142515j);
        return C35378g0.m142507b(listM142515j);
    }

    @NotNull
    /* renamed from: G */
    public static final Object[] m142532G(@NotNull Collection<?> collection) {
        C35645f0.m144276p(collection, "collection");
        int i11 = 0;
        if (collection.isEmpty()) {
            return new Object[0];
        }
        Object[] objArr = new Object[collection.size()];
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
        return objArr;
    }

    @NotNull
    /* renamed from: H */
    public static final <T> T[] m142533H(@NotNull Collection<?> collection, @NotNull T[] array) {
        C35645f0.m144276p(collection, "collection");
        C35645f0.m144276p(array, "array");
        int i11 = 0;
        if (collection.isEmpty()) {
            return (T[]) C35378g0.m142520o(0, array);
        }
        int length = array.length;
        Object[] objArr = array;
        if (length < collection.size()) {
            objArr = (T[]) C35401o.m142793a(array, collection.size());
        }
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
        return (T[]) C35378g0.m142520o(collection.size(), objArr);
    }

    @InterfaceC35063f
    /* renamed from: I */
    public static final <T> boolean m142534I(Collection<? extends T> collection, Collection<? extends T> elements) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(elements, "elements");
        return collection.containsAll(elements);
    }

    @NotNull
    /* renamed from: J */
    public static <T> List<T> m142535J() {
        return EmptyList.INSTANCE;
    }

    @NotNull
    /* renamed from: K */
    public static C41568l m142536K(@NotNull Collection<?> collection) {
        C35645f0.m144276p(collection, "<this>");
        return new C41568l(0, collection.size() - 1);
    }

    /* renamed from: L */
    public static <T> int m142537L(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        return list.size() - 1;
    }

    /* JADX WARN: Incorrect types in method signature: <C::Ljava/util/Collection<*>;:TR;R:Ljava/lang/Object;>(TC;Lq50/a<+TR;>;)TR; */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: M */
    public static final Object m142538M(Collection collection, InterfaceC39199a defaultValue) {
        C35645f0.m144276p(defaultValue, "defaultValue");
        return collection.isEmpty() ? defaultValue.invoke() : collection;
    }

    @InterfaceC35063f
    /* renamed from: N */
    public static final <T> boolean m142539N(Collection<? extends T> collection) {
        C35645f0.m144276p(collection, "<this>");
        return !collection.isEmpty();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: O */
    public static final <T> boolean m142540O(Collection<? extends T> collection) {
        return collection == null || collection.isEmpty();
    }

    @NotNull
    /* renamed from: Q */
    public static <T> List<T> m142542Q(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return elements.length > 0 ? C35407q.m143078t(elements) : m142535J();
    }

    @NotNull
    /* renamed from: R */
    public static <T> List<T> m142543R(@Nullable T t11) {
        return t11 != null ? C35378g0.m142517l(t11) : m142535J();
    }

    @NotNull
    /* renamed from: S */
    public static <T> List<T> m142544S(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return C35340a0.m141652cb(elements);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: T */
    public static final <T> List<T> m142545T() {
        return new ArrayList();
    }

    @NotNull
    /* renamed from: U */
    public static <T> List<T> m142546U(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(m142558u(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: V */
    public static final <T> List<T> m142547V(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : C35378g0.m142517l(list.get(0)) : m142535J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: W */
    public static final <T> Collection<T> m142548W(Collection<? extends T> collection) {
        return collection == 0 ? m142535J() : collection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: X */
    public static final <T> List<T> m142549X(List<? extends T> list) {
        return list == 0 ? m142535J() : list;
    }

    /* renamed from: Y */
    public static final void m142550Y(int i11, int i12, int i13) {
        if (i12 > i13) {
            throw new IllegalArgumentException("fromIndex (" + i12 + ") is greater than toIndex (" + i13 + ").");
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i12 + ") is less than zero.");
        }
        if (i13 <= i11) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i13 + ") is greater than size (" + i11 + ").");
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: Z */
    public static final <T> List<T> m142551Z(@NotNull Iterable<? extends T> iterable, @NotNull Random random) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(random, "random");
        List<T> listM143298c6 = C35411r0.m143298c6(iterable);
        C35411r0.m143332j5(listM143298c6, random);
        return listM143298c6;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: a0 */
    public static void m142552a0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: b0 */
    public static void m142553b0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: q */
    public static final <T> List<T> m142554q(int i11, InterfaceC39210l<? super Integer, ? extends T> init) {
        C35645f0.m144276p(init, "init");
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(init.invoke(Integer.valueOf(i12)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: r */
    public static final <T> List<T> m142555r(int i11, InterfaceC39210l<? super Integer, ? extends T> init) {
        C35645f0.m144276p(init, "init");
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(init.invoke(Integer.valueOf(i12)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: s */
    public static final <T> ArrayList<T> m142556s() {
        return new ArrayList<>();
    }

    @NotNull
    /* renamed from: t */
    public static <T> ArrayList<T> m142557t(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        return elements.length == 0 ? new ArrayList<>() : new ArrayList<>(m142558u(elements, true));
    }

    @NotNull
    /* renamed from: u */
    public static final <T> Collection<T> m142558u(@NotNull T[] tArr, boolean z11) {
        C35645f0.m144276p(tArr, "<this>");
        return new C35392l(tArr, z11);
    }

    /* renamed from: v */
    public static /* synthetic */ Collection m142559v(Object[] objArr, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return m142558u(objArr, z11);
    }

    /* renamed from: w */
    public static final <T> int m142560w(@NotNull List<? extends T> list, int i11, int i12, @NotNull InterfaceC39210l<? super T, Integer> comparison) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(comparison, "comparison");
        m142550Y(list.size(), i11, i12);
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int iIntValue = comparison.invoke(list.get(i14)).intValue();
            if (iIntValue < 0) {
                i11 = i14 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* renamed from: x */
    public static final <T extends Comparable<? super T>> int m142561x(@NotNull List<? extends T> list, @Nullable T t11, int i11, int i12) {
        C35645f0.m144276p(list, "<this>");
        m142550Y(list.size(), i11, i12);
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int iM5184l = C3132g.m5184l(list.get(i14), t11);
            if (iM5184l < 0) {
                i11 = i14 + 1;
            } else {
                if (iM5184l <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* renamed from: y */
    public static final <T> int m142562y(@NotNull List<? extends T> list, T t11, @NotNull Comparator<? super T> comparator, int i11, int i12) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        m142550Y(list.size(), i11, i12);
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int iCompare = comparator.compare(list.get(i14), t11);
            if (iCompare < 0) {
                i11 = i14 + 1;
            } else {
                if (iCompare <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* renamed from: z */
    public static /* synthetic */ int m142563z(List list, int i11, int i12, InterfaceC39210l interfaceC39210l, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = list.size();
        }
        return m142560w(list, i11, i12, interfaceC39210l);
    }

    @InterfaceC35063f
    /* renamed from: P */
    public static final <T> List<T> m142541P() {
        return m142535J();
    }
}
