package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nArrayDeque.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,660:1\n476#1,53:665\n476#1,53:718\n37#2:661\n36#2,3:662\n*S KotlinDebug\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n*L\n471#1:665,53\n473#1:718,53\n46#1:661\n46#1:662,3\n*E\n"})
@InterfaceC35332b1(version = "1.4")
/* renamed from: kotlin.collections.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35395m<E> extends AbstractC35380h<E> {

    /* renamed from: d */
    @NotNull
    public static final a f133438d = new a(null);

    /* renamed from: e */
    @NotNull
    public static final Object[] f133439e = new Object[0];

    /* renamed from: f */
    public static final int f133440f = 10;

    /* renamed from: a */
    public int f133441a;

    /* renamed from: b */
    @NotNull
    public Object[] f133442b;

    /* renamed from: c */
    public int f133443c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C35395m(int i11) {
        Object[] objArr;
        if (i11 == 0) {
            objArr = f133439e;
        } else {
            if (i11 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i11);
            }
            objArr = new Object[i11];
        }
        this.f133442b = objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e11) {
        addLast(e11);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        registerModification();
        m142683h(size() + elements.size());
        m142687a(m142699u(this.f133441a + size()), elements);
        return true;
    }

    /* renamed from: t */
    public final void m142698t(int i11, int i12) {
        if (i11 < i12) {
            C35407q.m142901M1(this.f133442b, null, i11, i12);
            return;
        }
        Object[] objArr = this.f133442b;
        C35407q.m142901M1(objArr, null, i11, objArr.length);
        C35407q.m142901M1(this.f133442b, null, 0, i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        C35645f0.m144276p(array, "array");
        if (array.length < size()) {
            array = (T[]) C35401o.m142793a(array, size());
        }
        T[] tArr = array;
        int iM142699u = m142699u(this.f133441a + size());
        int i11 = this.f133441a;
        if (i11 < iM142699u) {
            C35407q.m142888K0(this.f133442b, tArr, 0, i11, iM142699u, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f133442b;
            C35407q.m142834B0(objArr, tArr, 0, this.f133441a, objArr.length);
            Object[] objArr2 = this.f133442b;
            C35407q.m142834B0(objArr2, tArr, objArr2.length - this.f133441a, 0, iM142699u);
        }
        return (T[]) C35378g0.m142520o(size(), tArr);
    }

    /* renamed from: h */
    private final void m142683h(int i11) {
        if (i11 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f133442b;
        if (i11 <= objArr.length) {
            return;
        }
        if (objArr == f133439e) {
            this.f133442b = new Object[C41577u.m168385u(i11, 10)];
        } else {
            m142688c(AbstractC35368d.Companion.m142479e(objArr.length, i11));
        }
    }

    @NotNull
    /* renamed from: C */
    public final <T> T[] m142686C(@NotNull T[] array) {
        C35645f0.m144276p(array, "array");
        return (T[]) toArray(array);
    }

    @Override // kotlin.collections.AbstractC35380h, java.util.AbstractList, java.util.List
    public void add(int i11, E e11) {
        AbstractC35368d.Companion.m142477c(i11, size());
        if (i11 == size()) {
            addLast(e11);
            return;
        }
        if (i11 == 0) {
            addFirst(e11);
            return;
        }
        registerModification();
        m142683h(size() + 1);
        int iM142699u = m142699u(this.f133441a + i11);
        if (i11 < ((size() + 1) >> 1)) {
            int iM142689d = m142689d(iM142699u);
            int iM142689d2 = m142689d(this.f133441a);
            int i12 = this.f133441a;
            if (iM142689d >= i12) {
                Object[] objArr = this.f133442b;
                objArr[iM142689d2] = objArr[i12];
                C35407q.m142834B0(objArr, objArr, i12, i12 + 1, iM142689d + 1);
            } else {
                Object[] objArr2 = this.f133442b;
                C35407q.m142834B0(objArr2, objArr2, i12 - 1, i12, objArr2.length);
                Object[] objArr3 = this.f133442b;
                objArr3[objArr3.length - 1] = objArr3[0];
                C35407q.m142834B0(objArr3, objArr3, 0, 1, iM142689d + 1);
            }
            this.f133442b[iM142689d] = e11;
            this.f133441a = iM142689d2;
        } else {
            int iM142699u2 = m142699u(this.f133441a + size());
            if (iM142699u < iM142699u2) {
                Object[] objArr4 = this.f133442b;
                C35407q.m142834B0(objArr4, objArr4, iM142699u + 1, iM142699u, iM142699u2);
            } else {
                Object[] objArr5 = this.f133442b;
                C35407q.m142834B0(objArr5, objArr5, 1, 0, iM142699u2);
                Object[] objArr6 = this.f133442b;
                objArr6[0] = objArr6[objArr6.length - 1];
                C35407q.m142834B0(objArr6, objArr6, iM142699u + 1, iM142699u, objArr6.length - 1);
            }
            this.f133442b[iM142699u] = e11;
        }
        this.f133443c = size() + 1;
    }

    /* renamed from: c */
    public final void m142688c(int i11) {
        Object[] objArr = new Object[i11];
        Object[] objArr2 = this.f133442b;
        C35407q.m142834B0(objArr2, objArr, 0, this.f133441a, objArr2.length);
        Object[] objArr3 = this.f133442b;
        int length = objArr3.length;
        int i12 = this.f133441a;
        C35407q.m142834B0(objArr3, objArr, length - i12, 0, i12);
        this.f133441a = 0;
        this.f133442b = objArr;
    }

    /* renamed from: d */
    public final int m142689d(int i11) {
        return i11 == 0 ? C35340a0.m140913Fe(this.f133442b) : i11 - 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i11) {
        AbstractC35368d.Companion.m142476b(i11, size());
        return (E) this.f133442b[m142699u(this.f133441a + i11)];
    }

    @Override // kotlin.collections.AbstractC35380h
    public int getSize() {
        return this.f133443c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i11;
        int iM142699u = m142699u(this.f133441a + size());
        int length = this.f133441a;
        if (length < iM142699u) {
            while (length < iM142699u) {
                if (C35645f0.m144267g(obj, this.f133442b[length])) {
                    i11 = this.f133441a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM142699u) {
            return -1;
        }
        int length2 = this.f133442b.length;
        while (true) {
            if (length >= length2) {
                for (int i12 = 0; i12 < iM142699u; i12++) {
                    if (C35645f0.m144267g(obj, this.f133442b[i12])) {
                        length = i12 + this.f133442b.length;
                        i11 = this.f133441a;
                    }
                }
                return -1;
            }
            if (C35645f0.m144267g(obj, this.f133442b[length])) {
                i11 = this.f133441a;
                break;
            }
            length++;
        }
        return length - i11;
    }

    /* renamed from: l */
    public final int m142692l(int i11) {
        if (i11 == C35340a0.m140913Fe(this.f133442b)) {
            return 0;
        }
        return i11 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iM140913Fe;
        int i11;
        int iM142699u = m142699u(this.f133441a + size());
        int i12 = this.f133441a;
        if (i12 < iM142699u) {
            iM140913Fe = iM142699u - 1;
            if (i12 <= iM140913Fe) {
                while (!C35645f0.m144267g(obj, this.f133442b[iM140913Fe])) {
                    if (iM140913Fe != i12) {
                        iM140913Fe--;
                    }
                }
                i11 = this.f133441a;
                return iM140913Fe - i11;
            }
            return -1;
        }
        if (i12 > iM142699u) {
            int i13 = iM142699u - 1;
            while (true) {
                if (-1 >= i13) {
                    iM140913Fe = C35340a0.m140913Fe(this.f133442b);
                    int i14 = this.f133441a;
                    if (i14 <= iM140913Fe) {
                        while (!C35645f0.m144267g(obj, this.f133442b[iM140913Fe])) {
                            if (iM140913Fe != i14) {
                                iM140913Fe--;
                            }
                        }
                        i11 = this.f133441a;
                    }
                } else {
                    if (C35645f0.m144267g(obj, this.f133442b[i13])) {
                        iM140913Fe = i13 + this.f133442b.length;
                        i11 = this.f133441a;
                        break;
                    }
                    i13--;
                }
            }
        }
        return -1;
    }

    @InterfaceC35063f
    /* renamed from: m */
    public final E m142693m(int i11) {
        return (E) this.f133442b[i11];
    }

    @InterfaceC35063f
    /* renamed from: n */
    public final int m142694n(int i11) {
        return m142699u(this.f133441a + i11);
    }

    /* renamed from: o */
    public final void m142695o(@NotNull InterfaceC39214p<? super Integer, ? super Object[], C35487h2> structure) {
        int i11;
        C35645f0.m144276p(structure, "structure");
        structure.invoke(Integer.valueOf((isEmpty() || (i11 = this.f133441a) < m142699u(this.f133441a + size())) ? this.f133441a : i11 - this.f133442b.length), toArray());
    }

    public final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<?> elements) {
        int iM142699u;
        C35645f0.m144276p(elements, "elements");
        boolean z11 = false;
        z11 = false;
        z11 = false;
        if (!isEmpty() && this.f133442b.length != 0) {
            int iM142699u2 = m142699u(this.f133441a + size());
            int i11 = this.f133441a;
            if (i11 < iM142699u2) {
                iM142699u = i11;
                while (i11 < iM142699u2) {
                    Object obj = this.f133442b[i11];
                    if (elements.contains(obj)) {
                        z11 = true;
                    } else {
                        this.f133442b[iM142699u] = obj;
                        iM142699u++;
                    }
                    i11++;
                }
                C35407q.m142901M1(this.f133442b, null, iM142699u, iM142699u2);
            } else {
                int length = this.f133442b.length;
                int i12 = i11;
                boolean z12 = false;
                while (i11 < length) {
                    Object[] objArr = this.f133442b;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (elements.contains(obj2)) {
                        z12 = true;
                    } else {
                        this.f133442b[i12] = obj2;
                        i12++;
                    }
                    i11++;
                }
                iM142699u = m142699u(i12);
                for (int i13 = 0; i13 < iM142699u2; i13++) {
                    Object[] objArr2 = this.f133442b;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (elements.contains(obj3)) {
                        z12 = true;
                    } else {
                        this.f133442b[iM142699u] = obj3;
                        iM142699u = m142692l(iM142699u);
                    }
                }
                z11 = z12;
            }
            if (z11) {
                registerModification();
                this.f133443c = m142697s(iM142699u - this.f133441a);
            }
        }
        return z11;
    }

    @Override // kotlin.collections.AbstractC35380h
    public E removeAt(int i11) {
        AbstractC35368d.Companion.m142476b(i11, size());
        if (i11 == C35381h0.m142537L(this)) {
            return removeLast();
        }
        if (i11 == 0) {
            return removeFirst();
        }
        registerModification();
        int iM142699u = m142699u(this.f133441a + i11);
        E e11 = (E) this.f133442b[iM142699u];
        if (i11 < (size() >> 1)) {
            int i12 = this.f133441a;
            if (iM142699u >= i12) {
                Object[] objArr = this.f133442b;
                C35407q.m142834B0(objArr, objArr, i12 + 1, i12, iM142699u);
            } else {
                Object[] objArr2 = this.f133442b;
                C35407q.m142834B0(objArr2, objArr2, 1, 0, iM142699u);
                Object[] objArr3 = this.f133442b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i13 = this.f133441a;
                C35407q.m142834B0(objArr3, objArr3, i13 + 1, i13, objArr3.length - 1);
            }
            Object[] objArr4 = this.f133442b;
            int i14 = this.f133441a;
            objArr4[i14] = null;
            this.f133441a = m142692l(i14);
        } else {
            int iM142699u2 = m142699u(this.f133441a + C35381h0.m142537L(this));
            if (iM142699u <= iM142699u2) {
                Object[] objArr5 = this.f133442b;
                C35407q.m142834B0(objArr5, objArr5, iM142699u, iM142699u + 1, iM142699u2 + 1);
            } else {
                Object[] objArr6 = this.f133442b;
                C35407q.m142834B0(objArr6, objArr6, iM142699u, iM142699u + 1, objArr6.length);
                Object[] objArr7 = this.f133442b;
                objArr7[objArr7.length - 1] = objArr7[0];
                C35407q.m142834B0(objArr7, objArr7, 0, 1, iM142699u2 + 1);
            }
            this.f133442b[iM142699u2] = null;
        }
        this.f133443c = size() - 1;
        return e11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i11, int i12) {
        AbstractC35368d.Companion.m142478d(i11, i12, size());
        int i13 = i12 - i11;
        if (i13 == 0) {
            return;
        }
        if (i13 == size()) {
            clear();
            return;
        }
        if (i13 == 1) {
            removeAt(i11);
            return;
        }
        registerModification();
        if (i11 < size() - i12) {
            m142702y(i11, i12);
            int iM142699u = m142699u(this.f133441a + i13);
            m142698t(this.f133441a, iM142699u);
            this.f133441a = iM142699u;
        } else {
            m142703z(i11, i12);
            int iM142699u2 = m142699u(this.f133441a + size());
            m142698t(m142697s(iM142699u2 - i13), iM142699u2);
        }
        this.f133443c = size() - i13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<?> elements) {
        int iM142699u;
        C35645f0.m144276p(elements, "elements");
        boolean z11 = false;
        z11 = false;
        z11 = false;
        if (!isEmpty() && this.f133442b.length != 0) {
            int iM142699u2 = m142699u(this.f133441a + size());
            int i11 = this.f133441a;
            if (i11 < iM142699u2) {
                iM142699u = i11;
                while (i11 < iM142699u2) {
                    Object obj = this.f133442b[i11];
                    if (elements.contains(obj)) {
                        this.f133442b[iM142699u] = obj;
                        iM142699u++;
                    } else {
                        z11 = true;
                    }
                    i11++;
                }
                C35407q.m142901M1(this.f133442b, null, iM142699u, iM142699u2);
            } else {
                int length = this.f133442b.length;
                int i12 = i11;
                boolean z12 = false;
                while (i11 < length) {
                    Object[] objArr = this.f133442b;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (elements.contains(obj2)) {
                        this.f133442b[i12] = obj2;
                        i12++;
                    } else {
                        z12 = true;
                    }
                    i11++;
                }
                iM142699u = m142699u(i12);
                for (int i13 = 0; i13 < iM142699u2; i13++) {
                    Object[] objArr2 = this.f133442b;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (elements.contains(obj3)) {
                        this.f133442b[iM142699u] = obj3;
                        iM142699u = m142692l(iM142699u);
                    } else {
                        z12 = true;
                    }
                }
                z11 = z12;
            }
            if (z11) {
                registerModification();
                this.f133443c = m142697s(iM142699u - this.f133441a);
            }
        }
        return z11;
    }

    /* renamed from: s */
    public final int m142697s(int i11) {
        return i11 < 0 ? i11 + this.f133442b.length : i11;
    }

    @Override // kotlin.collections.AbstractC35380h, java.util.AbstractList, java.util.List
    public E set(int i11, E e11) {
        AbstractC35368d.Companion.m142476b(i11, size());
        int iM142699u = m142699u(this.f133441a + i11);
        Object[] objArr = this.f133442b;
        E e12 = (E) objArr[iM142699u];
        objArr[iM142699u] = e11;
        return e12;
    }

    /* renamed from: u */
    public final int m142699u(int i11) {
        Object[] objArr = this.f133442b;
        return i11 >= objArr.length ? i11 - objArr.length : i11;
    }

    /* renamed from: y */
    public final void m142702y(int i11, int i12) {
        int iM142699u = m142699u(this.f133441a + (i11 - 1));
        int iM142699u2 = m142699u(this.f133441a + (i12 - 1));
        while (i11 > 0) {
            int i13 = iM142699u + 1;
            int iMin = Math.min(i11, Math.min(i13, iM142699u2 + 1));
            Object[] objArr = this.f133442b;
            int i14 = iM142699u2 - iMin;
            int i15 = iM142699u - iMin;
            C35407q.m142834B0(objArr, objArr, i14 + 1, i15 + 1, i13);
            iM142699u = m142697s(i15);
            iM142699u2 = m142697s(i14);
            i11 -= iMin;
        }
    }

    /* renamed from: z */
    public final void m142703z(int i11, int i12) {
        int iM142699u = m142699u(this.f133441a + i12);
        int iM142699u2 = m142699u(this.f133441a + i11);
        int size = size();
        while (true) {
            size -= i12;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f133442b;
            i12 = Math.min(size, Math.min(objArr.length - iM142699u, objArr.length - iM142699u2));
            Object[] objArr2 = this.f133442b;
            int i13 = iM142699u + i12;
            C35407q.m142834B0(objArr2, objArr2, iM142699u2, iM142699u, i13);
            iM142699u = m142699u(i13);
            iM142699u2 = m142699u(iM142699u2 + i12);
        }
    }

    /* renamed from: A */
    public final void m142684A(int i11, int i12) {
        removeRange(i11, i12);
    }

    @NotNull
    /* renamed from: B */
    public final Object[] m142685B() {
        return toArray();
    }

    /* renamed from: a */
    public final void m142687a(int i11, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f133442b.length;
        while (i11 < length && it.hasNext()) {
            this.f133442b[i11] = it.next();
            i11++;
        }
        int i12 = this.f133441a;
        for (int i13 = 0; i13 < i12 && it.hasNext(); i13++) {
            this.f133442b[i13] = it.next();
        }
        this.f133443c = size() + collection.size();
    }

    public final void addFirst(E e11) {
        registerModification();
        m142683h(size() + 1);
        int iM142689d = m142689d(this.f133441a);
        this.f133441a = iM142689d;
        this.f133442b[iM142689d] = e11;
        this.f133443c = size() + 1;
    }

    public final void addLast(E e11) {
        registerModification();
        m142683h(size() + 1);
        this.f133442b[m142699u(this.f133441a + size())] = e11;
        this.f133443c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            registerModification();
            m142698t(this.f133441a, m142699u(this.f133441a + size()));
        }
        this.f133441a = 0;
        this.f133443c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final E first() {
        if (!isEmpty()) {
            return (E) this.f133442b[this.f133441a];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    /* renamed from: i */
    public final boolean m142690i(InterfaceC39210l<? super E, Boolean> interfaceC39210l) {
        int iM142699u;
        boolean z11 = false;
        z11 = false;
        z11 = false;
        if (!isEmpty() && this.f133442b.length != 0) {
            int iM142699u2 = m142699u(this.f133441a + size());
            int i11 = this.f133441a;
            if (i11 < iM142699u2) {
                iM142699u = i11;
                while (i11 < iM142699u2) {
                    Object obj = this.f133442b[i11];
                    if (interfaceC39210l.invoke(obj).booleanValue()) {
                        this.f133442b[iM142699u] = obj;
                        iM142699u++;
                    } else {
                        z11 = true;
                    }
                    i11++;
                }
                C35407q.m142901M1(this.f133442b, null, iM142699u, iM142699u2);
            } else {
                int length = this.f133442b.length;
                int i12 = i11;
                boolean z12 = false;
                while (i11 < length) {
                    Object[] objArr = this.f133442b;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (interfaceC39210l.invoke(obj2).booleanValue()) {
                        this.f133442b[i12] = obj2;
                        i12++;
                    } else {
                        z12 = true;
                    }
                    i11++;
                }
                iM142699u = m142699u(i12);
                for (int i13 = 0; i13 < iM142699u2; i13++) {
                    Object[] objArr2 = this.f133442b;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (interfaceC39210l.invoke(obj3).booleanValue()) {
                        this.f133442b[iM142699u] = obj3;
                        iM142699u = m142692l(iM142699u);
                    } else {
                        z12 = true;
                    }
                }
                z11 = z12;
            }
            if (z11) {
                registerModification();
                this.f133443c = m142697s(iM142699u - this.f133441a);
            }
        }
        return z11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Nullable
    /* renamed from: k */
    public final E m142691k() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f133442b[this.f133441a];
    }

    public final E last() {
        if (!isEmpty()) {
            return (E) this.f133442b[m142699u(this.f133441a + C35381h0.m142537L(this))];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Nullable
    /* renamed from: r */
    public final E m142696r() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f133442b[m142699u(this.f133441a + C35381h0.m142537L(this))];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final E removeFirst() {
        if (!isEmpty()) {
            registerModification();
            Object[] objArr = this.f133442b;
            int i11 = this.f133441a;
            E e11 = (E) objArr[i11];
            objArr[i11] = null;
            this.f133441a = m142692l(i11);
            this.f133443c = size() - 1;
            return e11;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E removeLast() {
        if (!isEmpty()) {
            registerModification();
            int iM142699u = m142699u(this.f133441a + C35381h0.m142537L(this));
            Object[] objArr = this.f133442b;
            E e11 = (E) objArr[iM142699u];
            objArr[iM142699u] = null;
            this.f133443c = size() - 1;
            return e11;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Nullable
    /* renamed from: w */
    public final E m142700w() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Nullable
    /* renamed from: x */
    public final E m142701x() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i11, @NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        AbstractC35368d.Companion.m142477c(i11, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i11 == size()) {
            return addAll(elements);
        }
        registerModification();
        m142683h(size() + elements.size());
        int iM142699u = m142699u(this.f133441a + size());
        int iM142699u2 = m142699u(this.f133441a + i11);
        int size = elements.size();
        if (i11 < ((size() + 1) >> 1)) {
            int i12 = this.f133441a;
            int length = i12 - size;
            if (iM142699u2 < i12) {
                Object[] objArr = this.f133442b;
                C35407q.m142834B0(objArr, objArr, length, i12, objArr.length);
                if (size >= iM142699u2) {
                    Object[] objArr2 = this.f133442b;
                    C35407q.m142834B0(objArr2, objArr2, objArr2.length - size, 0, iM142699u2);
                } else {
                    Object[] objArr3 = this.f133442b;
                    C35407q.m142834B0(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f133442b;
                    C35407q.m142834B0(objArr4, objArr4, 0, size, iM142699u2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f133442b;
                C35407q.m142834B0(objArr5, objArr5, length, i12, iM142699u2);
            } else {
                Object[] objArr6 = this.f133442b;
                length += objArr6.length;
                int i13 = iM142699u2 - i12;
                int length2 = objArr6.length - length;
                if (length2 >= i13) {
                    C35407q.m142834B0(objArr6, objArr6, length, i12, iM142699u2);
                } else {
                    C35407q.m142834B0(objArr6, objArr6, length, i12, i12 + length2);
                    Object[] objArr7 = this.f133442b;
                    C35407q.m142834B0(objArr7, objArr7, 0, this.f133441a + length2, iM142699u2);
                }
            }
            this.f133441a = length;
            m142687a(m142697s(iM142699u2 - size), elements);
        } else {
            int i14 = iM142699u2 + size;
            if (iM142699u2 < iM142699u) {
                int i15 = size + iM142699u;
                Object[] objArr8 = this.f133442b;
                if (i15 <= objArr8.length) {
                    C35407q.m142834B0(objArr8, objArr8, i14, iM142699u2, iM142699u);
                } else if (i14 >= objArr8.length) {
                    C35407q.m142834B0(objArr8, objArr8, i14 - objArr8.length, iM142699u2, iM142699u);
                } else {
                    int length3 = iM142699u - (i15 - objArr8.length);
                    C35407q.m142834B0(objArr8, objArr8, 0, length3, iM142699u);
                    Object[] objArr9 = this.f133442b;
                    C35407q.m142834B0(objArr9, objArr9, i14, iM142699u2, length3);
                }
            } else {
                Object[] objArr10 = this.f133442b;
                C35407q.m142834B0(objArr10, objArr10, size, 0, iM142699u);
                Object[] objArr11 = this.f133442b;
                if (i14 >= objArr11.length) {
                    C35407q.m142834B0(objArr11, objArr11, i14 - objArr11.length, iM142699u2, objArr11.length);
                } else {
                    C35407q.m142834B0(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f133442b;
                    C35407q.m142834B0(objArr12, objArr12, i14, iM142699u2, objArr12.length - size);
                }
            }
            m142687a(iM142699u2, elements);
        }
        return true;
    }

    public C35395m() {
        this.f133442b = f133439e;
    }

    public C35395m(@NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.f133442b = array;
        this.f133443c = array.length;
        if (array.length == 0) {
            this.f133442b = f133439e;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
