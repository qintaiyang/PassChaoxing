package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractList.kt\nkotlin/collections/AbstractList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n360#2,7:182\n388#2,7:189\n*S KotlinDebug\n*F\n+ 1 AbstractList.kt\nkotlin/collections/AbstractList\n*L\n27#1:182,7\n29#1:189,7\n*E\n"})
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.collections.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35368d<E> extends AbstractC35343b<E> implements List<E>, InterfaceC39452a {

    @NotNull
    public static final a Companion = new a(null);
    private static final int maxArraySize = 2147483639;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: a */
        public final void m142475a(int i11, int i12, int i13) {
            if (i11 < 0 || i12 > i13) {
                throw new IndexOutOfBoundsException("startIndex: " + i11 + ", endIndex: " + i12 + ", size: " + i13);
            }
            if (i11 <= i12) {
                return;
            }
            throw new IllegalArgumentException("startIndex: " + i11 + " > endIndex: " + i12);
        }

        /* renamed from: b */
        public final void m142476b(int i11, int i12) {
            if (i11 < 0 || i11 >= i12) {
                throw new IndexOutOfBoundsException("index: " + i11 + ", size: " + i12);
            }
        }

        /* renamed from: c */
        public final void m142477c(int i11, int i12) {
            if (i11 < 0 || i11 > i12) {
                throw new IndexOutOfBoundsException("index: " + i11 + ", size: " + i12);
            }
        }

        /* renamed from: d */
        public final void m142478d(int i11, int i12, int i13) {
            if (i11 < 0 || i12 > i13) {
                throw new IndexOutOfBoundsException("fromIndex: " + i11 + ", toIndex: " + i12 + ", size: " + i13);
            }
            if (i11 <= i12) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i11 + " > toIndex: " + i12);
        }

        /* renamed from: e */
        public final int m142479e(int i11, int i12) {
            int i13 = i11 + (i11 >> 1);
            if (i13 - i12 < 0) {
                i13 = i12;
            }
            if (i13 - AbstractC35368d.maxArraySize <= 0) {
                return i13;
            }
            if (i12 > AbstractC35368d.maxArraySize) {
                return Integer.MAX_VALUE;
            }
            return AbstractC35368d.maxArraySize;
        }

        /* renamed from: f */
        public final boolean m142480f(@NotNull Collection<?> c11, @NotNull Collection<?> other) {
            C35645f0.m144276p(c11, "c");
            C35645f0.m144276p(other, "other");
            if (c11.size() != other.size()) {
                return false;
            }
            Iterator<?> it = other.iterator();
            Iterator<?> it2 = c11.iterator();
            while (it2.hasNext()) {
                if (!C35645f0.m144267g(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: g */
        public final int m142481g(@NotNull Collection<?> c11) {
            C35645f0.m144276p(c11, "c");
            Iterator<?> it = c11.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            }
            return iHashCode;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.d$b */
    public class b implements Iterator<E>, InterfaceC39452a {

        /* renamed from: a */
        public int f133414a;

        public b() {
        }

        /* renamed from: a */
        public final int m142482a() {
            return this.f133414a;
        }

        /* renamed from: c */
        public final void m142483c(int i11) {
            this.f133414a = i11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f133414a < AbstractC35368d.this.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                AbstractC35368d<E> abstractC35368d = AbstractC35368d.this;
                int i11 = this.f133414a;
                this.f133414a = i11 + 1;
                return abstractC35368d.get(i11);
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.d$c */
    public class c extends AbstractC35368d<E>.b implements ListIterator<E>, InterfaceC39452a {
        public c(int i11) {
            super();
            AbstractC35368d.Companion.m142477c(i11, AbstractC35368d.this.size());
            m142483c(i11);
        }

        @Override // java.util.ListIterator
        public void add(E e11) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(E e11) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (m142482a() > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return m142482a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                AbstractC35368d<E> abstractC35368d = AbstractC35368d.this;
                m142483c(m142482a() - 1);
                return abstractC35368d.get(m142482a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return m142482a() - 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.d$d */
    public static final class d<E> extends AbstractC35368d<E> implements RandomAccess {

        /* renamed from: a */
        @NotNull
        public final AbstractC35368d<E> f133417a;

        /* renamed from: b */
        public final int f133418b;

        /* renamed from: c */
        public int f133419c;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull AbstractC35368d<? extends E> list, int i11, int i12) {
            C35645f0.m144276p(list, "list");
            this.f133417a = list;
            this.f133418b = i11;
            AbstractC35368d.Companion.m142478d(i11, i12, list.size());
            this.f133419c = i12 - i11;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public E get(int i11) {
            AbstractC35368d.Companion.m142476b(i11, this.f133419c);
            return this.f133417a.get(this.f133418b + i11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133419c;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        @NotNull
        public List<E> subList(int i11, int i12) {
            AbstractC35368d.Companion.m142478d(i11, i12, this.f133419c);
            AbstractC35368d<E> abstractC35368d = this.f133417a;
            int i13 = this.f133418b;
            return new d(abstractC35368d, i11 + i13, i13 + i12);
        }
    }

    public abstract E get(int i11);

    @Override // kotlin.collections.AbstractC35343b
    public abstract int getSize();

    @Override // java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public void add(int i11, E e11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return Companion.m142480f(this, (Collection) obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return Companion.m142481g(this);
    }

    @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<E> iterator() {
        return new b();
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<E> listIterator(int i11) {
        return new c(i11);
    }

    @Override // java.util.List
    public E remove(int i11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i11, E e11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public List<E> subList(int i11, int i12) {
        return new d(this, i11, i12);
    }

    public int indexOf(Object obj) {
        Iterator<E> it = iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (C35645f0.m144267g(it.next(), obj)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C35645f0.m144267g(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }
}
