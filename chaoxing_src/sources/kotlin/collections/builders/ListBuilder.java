package kotlin.collections.builders;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.AbstractC35368d;
import kotlin.collections.AbstractC35380h;
import kotlin.collections.C35378g0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39456e;
import r50.InterfaceC39457f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ListBuilder<E> extends AbstractC35380h<E> implements List<E>, RandomAccess, Serializable, InterfaceC39456e {

    @NotNull
    private static final C35348a Companion = new C35348a(null);

    @NotNull
    private static final ListBuilder Empty;

    @NotNull
    private E[] backing;
    private boolean isReadOnly;
    private int length;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BuilderSubList<E> extends AbstractC35380h<E> implements List<E>, RandomAccess, Serializable, InterfaceC39456e {

        @NotNull
        private E[] backing;
        private int length;
        private final int offset;

        @Nullable
        private final BuilderSubList<E> parent;

        @NotNull
        private final ListBuilder<E> root;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$BuilderSubList$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
        /* renamed from: kotlin.collections.builders.ListBuilder$BuilderSubList$a */
        public static final class C35347a<E> implements ListIterator<E>, InterfaceC39457f {

            /* renamed from: a */
            @NotNull
            public final BuilderSubList<E> f133394a;

            /* renamed from: b */
            public int f133395b;

            /* renamed from: c */
            public int f133396c;

            /* renamed from: d */
            public int f133397d;

            public C35347a(@NotNull BuilderSubList<E> list, int i11) {
                C35645f0.m144276p(list, "list");
                this.f133394a = list;
                this.f133395b = i11;
                this.f133396c = -1;
                this.f133397d = ((AbstractList) list).modCount;
            }

            /* renamed from: a */
            public final void m142428a() {
                if (((AbstractList) ((BuilderSubList) this.f133394a).root).modCount != this.f133397d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f133395b < ((BuilderSubList) this.f133394a).length;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f133395b > 0;
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f133395b;
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f133395b - 1;
            }

            @Override // java.util.ListIterator
            public void add(E e11) {
                m142428a();
                BuilderSubList<E> builderSubList = this.f133394a;
                int i11 = this.f133395b;
                this.f133395b = i11 + 1;
                builderSubList.add(i11, e11);
                this.f133396c = -1;
                this.f133397d = ((AbstractList) this.f133394a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public E next() {
                m142428a();
                if (this.f133395b < ((BuilderSubList) this.f133394a).length) {
                    int i11 = this.f133395b;
                    this.f133395b = i11 + 1;
                    this.f133396c = i11;
                    return (E) ((BuilderSubList) this.f133394a).backing[((BuilderSubList) this.f133394a).offset + this.f133396c];
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public E previous() {
                m142428a();
                int i11 = this.f133395b;
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    this.f133395b = i12;
                    this.f133396c = i12;
                    return (E) ((BuilderSubList) this.f133394a).backing[((BuilderSubList) this.f133394a).offset + this.f133396c];
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                m142428a();
                int i11 = this.f133396c;
                if (i11 != -1) {
                    this.f133394a.removeAt(i11);
                    this.f133395b = this.f133396c;
                    this.f133396c = -1;
                    this.f133397d = ((AbstractList) this.f133394a).modCount;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }

            @Override // java.util.ListIterator
            public void set(E e11) {
                m142428a();
                int i11 = this.f133396c;
                if (i11 != -1) {
                    this.f133394a.set(i11, e11);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(E e11) {
            checkIsMutable();
            checkForComodification();
            addAtInternal(this.offset + this.length, e11);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(@NotNull Collection<? extends E> elements) {
            C35645f0.m144276p(elements, "elements");
            checkIsMutable();
            checkForComodification();
            int size = elements.size();
            addAllInternal(this.offset + this.length, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        @NotNull
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @NotNull
        public <T> T[] toArray(@NotNull T[] array) {
            C35645f0.m144276p(array, "array");
            checkForComodification();
            int length = array.length;
            int i11 = this.length;
            if (length >= i11) {
                E[] eArr = this.backing;
                int i12 = this.offset;
                C35407q.m142834B0(eArr, array, 0, i12, i11 + i12);
                return (T[]) C35378g0.m142520o(this.length, array);
            }
            E[] eArr2 = this.backing;
            int i13 = this.offset;
            T[] tArr = (T[]) Arrays.copyOfRange(eArr2, i13, i11 + i13, array.getClass());
            C35645f0.m144275o(tArr, "copyOfRange(...)");
            return tArr;
        }

        public BuilderSubList(@NotNull E[] backing, int i11, int i12, @Nullable BuilderSubList<E> builderSubList, @NotNull ListBuilder<E> root) {
            C35645f0.m144276p(backing, "backing");
            C35645f0.m144276p(root, "root");
            this.backing = backing;
            this.offset = i11;
            this.length = i12;
            this.parent = builderSubList;
            this.root = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final void checkForComodification() {
            if (((AbstractList) this.root).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final boolean contentEquals(List<?> list) {
            return C35360b.m142456h(this.backing, this.offset, this.length, list);
        }

        private final boolean isReadOnly() {
            return ((ListBuilder) this.root).isReadOnly;
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final void registerModification() {
            ((AbstractList) this).modCount++;
        }

        private final void removeRangeInternal(int i11, int i12) {
            if (i12 > 0) {
                registerModification();
            }
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.removeRangeInternal(i11, i12);
            } else {
                this.root.removeRangeInternal(i11, i12);
            }
            this.length -= i12;
        }

        private final int retainOrRemoveAllInternal(int i11, int i12, Collection<? extends E> collection, boolean z11) {
            BuilderSubList<E> builderSubList = this.parent;
            int iRetainOrRemoveAllInternal = builderSubList != null ? builderSubList.retainOrRemoveAllInternal(i11, i12, collection, z11) : this.root.retainOrRemoveAllInternal(i11, i12, collection, z11);
            if (iRetainOrRemoveAllInternal > 0) {
                registerModification();
            }
            this.length -= iRetainOrRemoveAllInternal;
            return iRetainOrRemoveAllInternal;
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public ListIterator<E> listIterator(int i11) {
            checkForComodification();
            AbstractC35368d.Companion.m142477c(i11, this.length);
            return new C35347a(this, i11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(@NotNull Collection<?> elements) {
            C35645f0.m144276p(elements, "elements");
            checkIsMutable();
            checkForComodification();
            return retainOrRemoveAllInternal(this.offset, this.length, elements, false) > 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(@NotNull Collection<?> elements) {
            C35645f0.m144276p(elements, "elements");
            checkIsMutable();
            checkForComodification();
            return retainOrRemoveAllInternal(this.offset, this.length, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public List<E> subList(int i11, int i12) {
            AbstractC35368d.Companion.m142478d(i11, i12, this.length);
            return new BuilderSubList(this.backing, this.offset + i11, i12 - i11, this, this.root);
        }

        private final void addAllInternal(int i11, Collection<? extends E> collection, int i12) {
            registerModification();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList == null) {
                this.root.addAllInternal(i11, collection, i12);
            } else {
                builderSubList.addAllInternal(i11, collection, i12);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length += i12;
        }

        private final void addAtInternal(int i11, E e11) {
            registerModification();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList == null) {
                this.root.addAtInternal(i11, e11);
            } else {
                builderSubList.addAtInternal(i11, e11);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length++;
        }

        private final void checkIsMutable() {
            if (!isReadOnly()) {
            } else {
                throw new UnsupportedOperationException();
            }
        }

        private final E removeAtInternal(int i11) {
            E eRemoveAtInternal;
            registerModification();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList == null) {
                eRemoveAtInternal = (E) this.root.removeAtInternal(i11);
            } else {
                eRemoveAtInternal = builderSubList.removeAtInternal(i11);
            }
            this.length--;
            return eRemoveAtInternal;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (isReadOnly()) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            checkIsMutable();
            checkForComodification();
            removeRangeInternal(this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@Nullable Object obj) {
            checkForComodification();
            if (obj != this) {
                if (!(obj instanceof List) || !contentEquals((List) obj)) {
                    return false;
                }
                return true;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i11) {
            checkForComodification();
            AbstractC35368d.Companion.m142476b(i11, this.length);
            return this.backing[this.offset + i11];
        }

        @Override // kotlin.collections.AbstractC35380h
        public int getSize() {
            checkForComodification();
            return this.length;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            checkForComodification();
            return C35360b.m142457i(this.backing, this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            checkForComodification();
            for (int i11 = 0; i11 < this.length; i11++) {
                if (C35645f0.m144267g(this.backing[this.offset + i11], obj)) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            checkForComodification();
            if (this.length == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            checkForComodification();
            for (int i11 = this.length - 1; i11 >= 0; i11--) {
                if (C35645f0.m144267g(this.backing[this.offset + i11], obj)) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            checkIsMutable();
            checkForComodification();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                removeAt(iIndexOf);
            }
            if (iIndexOf >= 0) {
                return true;
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC35380h
        public E removeAt(int i11) {
            checkIsMutable();
            checkForComodification();
            AbstractC35368d.Companion.m142476b(i11, this.length);
            return removeAtInternal(this.offset + i11);
        }

        @Override // kotlin.collections.AbstractC35380h, java.util.AbstractList, java.util.List
        public E set(int i11, E e11) {
            checkIsMutable();
            checkForComodification();
            AbstractC35368d.Companion.m142476b(i11, this.length);
            E[] eArr = this.backing;
            int i12 = this.offset;
            E e12 = eArr[i12 + i11];
            eArr[i12 + i11] = e11;
            return e12;
        }

        @Override // java.util.AbstractCollection
        @NotNull
        public String toString() {
            checkForComodification();
            return C35360b.m142458j(this.backing, this.offset, this.length, this);
        }

        @Override // kotlin.collections.AbstractC35380h, java.util.AbstractList, java.util.List
        public void add(int i11, E e11) {
            checkIsMutable();
            checkForComodification();
            AbstractC35368d.Companion.m142477c(i11, this.length);
            addAtInternal(this.offset + i11, e11);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i11, @NotNull Collection<? extends E> elements) {
            C35645f0.m144276p(elements, "elements");
            checkIsMutable();
            checkForComodification();
            AbstractC35368d.Companion.m142477c(i11, this.length);
            int size = elements.size();
            addAllInternal(this.offset + i11, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @NotNull
        public Object[] toArray() {
            checkForComodification();
            E[] eArr = this.backing;
            int i11 = this.offset;
            return C35407q.m143033l1(eArr, i11, this.length + i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.builders.ListBuilder$a */
    public static final class C35348a {
        public /* synthetic */ C35348a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35348a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
    /* renamed from: kotlin.collections.builders.ListBuilder$b */
    public static final class C35349b<E> implements ListIterator<E>, InterfaceC39457f {

        /* renamed from: a */
        @NotNull
        public final ListBuilder<E> f133398a;

        /* renamed from: b */
        public int f133399b;

        /* renamed from: c */
        public int f133400c;

        /* renamed from: d */
        public int f133401d;

        public C35349b(@NotNull ListBuilder<E> list, int i11) {
            C35645f0.m144276p(list, "list");
            this.f133398a = list;
            this.f133399b = i11;
            this.f133400c = -1;
            this.f133401d = ((AbstractList) list).modCount;
        }

        /* renamed from: a */
        private final void m142429a() {
            if (((AbstractList) this.f133398a).modCount != this.f133401d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f133399b < ((ListBuilder) this.f133398a).length;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f133399b > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f133399b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f133399b - 1;
        }

        @Override // java.util.ListIterator
        public void add(E e11) {
            m142429a();
            ListBuilder<E> listBuilder = this.f133398a;
            int i11 = this.f133399b;
            this.f133399b = i11 + 1;
            listBuilder.add(i11, e11);
            this.f133400c = -1;
            this.f133401d = ((AbstractList) this.f133398a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            m142429a();
            if (this.f133399b < ((ListBuilder) this.f133398a).length) {
                int i11 = this.f133399b;
                this.f133399b = i11 + 1;
                this.f133400c = i11;
                return (E) ((ListBuilder) this.f133398a).backing[this.f133400c];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public E previous() {
            m142429a();
            int i11 = this.f133399b;
            if (i11 > 0) {
                int i12 = i11 - 1;
                this.f133399b = i12;
                this.f133400c = i12;
                return (E) ((ListBuilder) this.f133398a).backing[this.f133400c];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            m142429a();
            int i11 = this.f133400c;
            if (i11 != -1) {
                this.f133398a.removeAt(i11);
                this.f133399b = this.f133400c;
                this.f133400c = -1;
                this.f133401d = ((AbstractList) this.f133398a).modCount;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }

        @Override // java.util.ListIterator
        public void set(E e11) {
            m142429a();
            int i11 = this.f133400c;
            if (i11 != -1) {
                this.f133398a.set(i11, e11);
                return;
            }
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
    }

    public ListBuilder() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int retainOrRemoveAllInternal(int i11, int i12, Collection<? extends E> collection, boolean z11) {
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i11 + i13;
            if (collection.contains(this.backing[i15]) == z11) {
                E[] eArr = this.backing;
                i13++;
                eArr[i14 + i11] = eArr[i15];
                i14++;
            } else {
                i13++;
            }
        }
        int i16 = i12 - i14;
        E[] eArr2 = this.backing;
        C35407q.m142834B0(eArr2, eArr2, i11 + i14, i12 + i11, this.length);
        E[] eArr3 = this.backing;
        int i17 = this.length;
        C35360b.m142455g(eArr3, i17 - i16, i17);
        if (i16 > 0) {
            registerModification();
        }
        this.length -= i16;
        return i16;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e11) {
        checkIsMutable();
        addAtInternal(this.length, e11);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        checkIsMutable();
        int size = elements.size();
        addAllInternal(this.length, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i11 = 0; i11 < this.length; i11++) {
            if (C35645f0.m144267g(this.backing[i11], obj)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        C35645f0.m144276p(array, "array");
        int length = array.length;
        int i11 = this.length;
        if (length >= i11) {
            C35407q.m142834B0(this.backing, array, 0, 0, i11);
            return (T[]) C35378g0.m142520o(this.length, array);
        }
        T[] tArr = (T[]) Arrays.copyOfRange(this.backing, 0, i11, array.getClass());
        C35645f0.m144275o(tArr, "copyOfRange(...)");
        return tArr;
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        Empty = listBuilder;
    }

    public ListBuilder(int i11) {
        this.backing = (E[]) C35360b.m142452d(i11);
    }

    private final void checkIsMutable() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean contentEquals(List<?> list) {
        return C35360b.m142456h(this.backing, 0, this.length, list);
    }

    private final void ensureCapacityInternal(int i11) {
        if (i11 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.backing;
        if (i11 > eArr.length) {
            this.backing = (E[]) C35360b.m142453e(this.backing, AbstractC35368d.Companion.m142479e(eArr.length, i11));
        }
    }

    private final void ensureExtraCapacity(int i11) {
        ensureCapacityInternal(this.length + i11);
    }

    private final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeRangeInternal(int i11, int i12) {
        if (i12 > 0) {
            registerModification();
        }
        E[] eArr = this.backing;
        C35407q.m142834B0(eArr, eArr, i11, i11 + i12, this.length);
        E[] eArr2 = this.backing;
        int i13 = this.length;
        C35360b.m142455g(eArr2, i13 - i12, i13);
        this.length -= i12;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@Nullable Object obj) {
        if (obj != this) {
            return (obj instanceof List) && contentEquals((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i11) {
        AbstractC35368d.Companion.m142476b(i11, this.length);
        return this.backing[i11];
    }

    @Override // kotlin.collections.AbstractC35380h
    public int getSize() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return C35360b.m142457i(this.backing, 0, this.length);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i11 = this.length - 1; i11 >= 0; i11--) {
            if (C35645f0.m144267g(this.backing[i11], obj)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int i11) {
        AbstractC35368d.Companion.m142477c(i11, this.length);
        return new C35349b(this, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        checkIsMutable();
        return retainOrRemoveAllInternal(0, this.length, elements, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<?> elements) {
        C35645f0.m144276p(elements, "elements");
        checkIsMutable();
        return retainOrRemoveAllInternal(0, this.length, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public List<E> subList(int i11, int i12) {
        AbstractC35368d.Companion.m142478d(i11, i12, this.length);
        return new BuilderSubList(this.backing, i11, i12 - i11, null, this);
    }

    @Override // java.util.AbstractCollection
    @NotNull
    public String toString() {
        return C35360b.m142458j(this.backing, 0, this.length, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addAllInternal(int i11, Collection<? extends E> collection, int i12) {
        registerModification();
        insertAtInternal(i11, i12);
        Iterator<? extends E> it = collection.iterator();
        for (int i13 = 0; i13 < i12; i13++) {
            this.backing[i11 + i13] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addAtInternal(int i11, E e11) {
        registerModification();
        insertAtInternal(i11, 1);
        this.backing[i11] = e11;
    }

    private final void insertAtInternal(int i11, int i12) {
        ensureExtraCapacity(i12);
        E[] eArr = this.backing;
        C35407q.m142834B0(eArr, eArr, i11 + i12, i11, this.length);
        this.length += i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final E removeAtInternal(int i11) {
        registerModification();
        E[] eArr = this.backing;
        E e11 = eArr[i11];
        C35407q.m142834B0(eArr, eArr, i11, i11 + 1, this.length);
        C35360b.m142454f(this.backing, this.length - 1);
        this.length--;
        return e11;
    }

    @Override // kotlin.collections.AbstractC35380h, java.util.AbstractList, java.util.List
    public void add(int i11, E e11) {
        checkIsMutable();
        AbstractC35368d.Companion.m142477c(i11, this.length);
        addAtInternal(i11, e11);
    }

    @NotNull
    public final List<E> build() {
        checkIsMutable();
        this.isReadOnly = true;
        if (this.length > 0) {
            return this;
        }
        return Empty;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        checkIsMutable();
        removeRangeInternal(0, this.length);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        checkIsMutable();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        if (iIndexOf >= 0) {
            return true;
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC35380h
    public E removeAt(int i11) {
        checkIsMutable();
        AbstractC35368d.Companion.m142476b(i11, this.length);
        return removeAtInternal(i11);
    }

    @Override // kotlin.collections.AbstractC35380h, java.util.AbstractList, java.util.List
    public E set(int i11, E e11) {
        checkIsMutable();
        AbstractC35368d.Companion.m142476b(i11, this.length);
        E[] eArr = this.backing;
        E e12 = eArr[i11];
        eArr[i11] = e11;
        return e12;
    }

    public /* synthetic */ ListBuilder(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 10 : i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i11, @NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        checkIsMutable();
        AbstractC35368d.Companion.m142477c(i11, this.length);
        int size = elements.size();
        addAllInternal(i11, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return C35407q.m143033l1(this.backing, 0, this.length);
    }
}
