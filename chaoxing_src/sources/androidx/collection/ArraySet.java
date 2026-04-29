package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;
import r50.InterfaceC39453b;
import r50.InterfaceC39459h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nArraySet.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArraySet.jvm.kt\nandroidx/collection/ArraySet\n+ 2 ArraySet.kt\nandroidx/collection/ArraySetKt\n*L\n1#1,300:1\n304#2,10:301\n317#2,14:311\n334#2:325\n339#2:326\n345#2:327\n350#2:328\n355#2,61:329\n420#2,17:390\n440#2,6:407\n450#2,60:413\n518#2,9:473\n531#2,22:482\n557#2,7:504\n568#2,19:511\n591#2,6:530\n601#2,6:536\n611#2,5:542\n620#2,8:547\n*S KotlinDebug\n*F\n+ 1 ArraySet.jvm.kt\nandroidx/collection/ArraySet\n*L\n98#1:301,10\n108#1:311,14\n118#1:325\n128#1:326\n138#1:327\n145#1:328\n157#1:329,61\n167#1:390,17\n177#1:407,6\n188#1:413,60\n197#1:473,9\n224#1:482,22\n231#1:504,7\n240#1:511,19\n267#1:530,6\n276#1:536,6\n286#1:542,5\n297#1:547,8\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ArraySet<E> implements Collection<E>, Set<E>, InterfaceC39453b, InterfaceC39459h {
    private int _size;

    @NotNull
    private Object[] array;

    @NotNull
    private int[] hashes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class ElementIterator extends IndexBasedArrayIterator<E> {
        public ElementIterator() {
            super(ArraySet.this.get_size$collection());
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        public E elementAt(int i11) {
            return ArraySet.this.valueAt(i11);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        public void removeAt(int i11) {
            ArraySet.this.removeAt(i11);
        }
    }

    @InterfaceC38926k
    public ArraySet() {
        this(0, 1, null);
    }

    public final void addAll(@NotNull ArraySet<? extends E> array) {
        C35645f0.m144276p(array, "array");
        int i11 = array.get_size$collection();
        ensureCapacity(get_size$collection() + i11);
        if (get_size$collection() != 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                add(array.valueAt(i12));
            }
            return;
        }
        if (i11 > 0) {
            C35407q.m142876I0(array.getHashes$collection(), getHashes$collection(), 0, 0, i11, 6, null);
            C35407q.m142888K0(array.getArray$collection(), getArray$collection(), 0, 0, i11, 6, null);
            if (get_size$collection() != 0) {
                throw new ConcurrentModificationException();
            }
            set_size$collection(i11);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int i11 = get_size$collection();
            for (int i12 = 0; i12 < i11; i12++) {
                if (!((Set) obj).contains(valueAt(i12))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final boolean removeAll(@NotNull ArraySet<? extends E> array) {
        C35645f0.m144276p(array, "array");
        int i11 = array.get_size$collection();
        int i12 = get_size$collection();
        for (int i13 = 0; i13 < i11; i13++) {
            remove(array.valueAt(i13));
        }
        return i12 != get_size$collection();
    }

    @Override // java.util.Collection, java.util.Set
    @NotNull
    public final Object[] toArray() {
        return C35407q.m143033l1(this.array, 0, this._size);
    }

    @InterfaceC38926k
    public ArraySet(int i11) {
        this.hashes = ContainerHelpersKt.EMPTY_INTS;
        this.array = ContainerHelpersKt.EMPTY_OBJECTS;
        if (i11 > 0) {
            ArraySetKt.allocArrays(this, i11);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e11) {
        int i11;
        int iIndexOf;
        int i12 = get_size$collection();
        if (e11 == null) {
            iIndexOf = ArraySetKt.indexOfNull(this);
            i11 = 0;
        } else {
            int iHashCode = e11.hashCode();
            i11 = iHashCode;
            iIndexOf = ArraySetKt.indexOf(this, e11, iHashCode);
        }
        if (iIndexOf >= 0) {
            return false;
        }
        int i13 = ~iIndexOf;
        if (i12 >= getHashes$collection().length) {
            int i14 = 8;
            if (i12 >= 8) {
                i14 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i14 = 4;
            }
            int[] hashes$collection = getHashes$collection();
            Object[] array$collection = getArray$collection();
            ArraySetKt.allocArrays(this, i14);
            if (i12 != get_size$collection()) {
                throw new ConcurrentModificationException();
            }
            if (!(getHashes$collection().length == 0)) {
                C35407q.m142876I0(hashes$collection, getHashes$collection(), 0, 0, hashes$collection.length, 6, null);
                C35407q.m142888K0(array$collection, getArray$collection(), 0, 0, array$collection.length, 6, null);
            }
        }
        if (i13 < i12) {
            int i15 = i13 + 1;
            C35407q.m143115z0(getHashes$collection(), getHashes$collection(), i15, i13, i12);
            C35407q.m142834B0(getArray$collection(), getArray$collection(), i15, i13, i12);
        }
        if (i12 != get_size$collection() || i13 >= getHashes$collection().length) {
            throw new ConcurrentModificationException();
        }
        getHashes$collection()[i13] = i11;
        getArray$collection()[i13] = e11;
        set_size$collection(get_size$collection() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final Object[] getArray$collection() {
        return this.array;
    }

    @NotNull
    public final int[] getHashes$collection() {
        return this.hashes;
    }

    public int getSize() {
        return this._size;
    }

    public final int get_size$collection() {
        return this._size;
    }

    public final int indexOf(@Nullable Object obj) {
        return obj == null ? ArraySetKt.indexOfNull(this) : ArraySetKt.indexOf(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<E> iterator() {
        return new ElementIterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        C35645f0.m144276p(elements, "elements");
        boolean z11 = false;
        for (int i11 = get_size$collection() - 1; -1 < i11; i11--) {
            if (!C35411r0.m143284a2(elements, getArray$collection()[i11])) {
                removeAt(i11);
                z11 = true;
            }
        }
        return z11;
    }

    public final void setArray$collection(@NotNull Object[] objArr) {
        C35645f0.m144276p(objArr, "<set-?>");
        this.array = objArr;
    }

    public final void setHashes$collection(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<set-?>");
        this.hashes = iArr;
    }

    public final void set_size$collection(int i11) {
        this._size = i11;
    }

    @Override // java.util.Collection, java.util.Set
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        C35645f0.m144276p(array, "array");
        T[] result = (T[]) ArraySetJvmUtil.resizeForToArray(array, this._size);
        C35407q.m142834B0(this.array, result, 0, 0, this._size);
        C35645f0.m144275o(result, "result");
        return result;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (get_size$collection() != 0) {
            setHashes$collection(ContainerHelpersKt.EMPTY_INTS);
            setArray$collection(ContainerHelpersKt.EMPTY_OBJECTS);
            set_size$collection(0);
        }
        if (get_size$collection() == 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final void ensureCapacity(int i11) {
        int i12 = get_size$collection();
        if (getHashes$collection().length < i11) {
            int[] hashes$collection = getHashes$collection();
            Object[] array$collection = getArray$collection();
            ArraySetKt.allocArrays(this, i11);
            if (get_size$collection() > 0) {
                C35407q.m142876I0(hashes$collection, getHashes$collection(), 0, 0, get_size$collection(), 6, null);
                C35407q.m142888K0(array$collection, getArray$collection(), 0, 0, get_size$collection(), 6, null);
            }
        }
        if (get_size$collection() == i12) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] hashes$collection = getHashes$collection();
        int i11 = get_size$collection();
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 += hashes$collection[i13];
        }
        return i12;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (get_size$collection() <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
            return true;
        }
        return false;
    }

    public final E removeAt(int i11) {
        int i12;
        Object[] objArr;
        int i13 = get_size$collection();
        E e11 = (E) getArray$collection()[i11];
        if (i13 <= 1) {
            clear();
            return e11;
        }
        int i14 = i13 - 1;
        int i15 = 8;
        if (getHashes$collection().length > 8 && get_size$collection() < getHashes$collection().length / 3) {
            if (get_size$collection() > 8) {
                i15 = get_size$collection() + (get_size$collection() >> 1);
            }
            int[] hashes$collection = getHashes$collection();
            Object[] array$collection = getArray$collection();
            ArraySetKt.allocArrays(this, i15);
            if (i11 > 0) {
                C35407q.m142876I0(hashes$collection, getHashes$collection(), 0, 0, i11, 6, null);
                objArr = array$collection;
                C35407q.m142888K0(objArr, getArray$collection(), 0, 0, i11, 6, null);
                i12 = i11;
            } else {
                i12 = i11;
                objArr = array$collection;
            }
            if (i12 < i14) {
                int i16 = i12 + 1;
                C35407q.m143115z0(hashes$collection, getHashes$collection(), i12, i16, i13);
                C35407q.m142834B0(objArr, getArray$collection(), i12, i16, i13);
            }
        } else {
            if (i11 < i14) {
                int i17 = i11 + 1;
                C35407q.m143115z0(getHashes$collection(), getHashes$collection(), i11, i17, i13);
                C35407q.m142834B0(getArray$collection(), getArray$collection(), i11, i17, i13);
            }
            getArray$collection()[i14] = null;
        }
        if (i13 == get_size$collection()) {
            set_size$collection(i14);
            return e11;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }

    @NotNull
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(get_size$collection() * 14);
        sb2.append('{');
        int i11 = get_size$collection();
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            E eValueAt = valueAt(i12);
            if (eValueAt != this) {
                sb2.append(eValueAt);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public final E valueAt(int i11) {
        return (E) getArray$collection()[i11];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    public /* synthetic */ ArraySet(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public ArraySet(@Nullable ArraySet<? extends E> arraySet) {
        this(0);
        if (arraySet != null) {
            addAll((ArraySet) arraySet);
        }
    }

    public ArraySet(@Nullable Collection<? extends E> collection) {
        this(0);
        if (collection != null) {
            addAll(collection);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(elements, "elements");
        ensureCapacity(get_size$collection() + elements.size());
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArraySet(@Nullable E[] eArr) {
        this(0);
        if (eArr != null) {
            Iterator itM144289a = C35648h.m144289a(eArr);
            while (itM144289a.hasNext()) {
                add(itM144289a.next());
            }
        }
    }
}
