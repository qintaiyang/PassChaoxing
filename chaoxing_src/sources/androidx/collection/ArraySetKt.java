package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ArraySetKt {
    public static final int ARRAY_SET_BASE_SIZE = 4;

    public static final <E> void addAllInternal(@NotNull ArraySet<E> arraySet, @NotNull ArraySet<? extends E> array) {
        C35645f0.m144276p(arraySet, "<this>");
        C35645f0.m144276p(array, "array");
        int i11 = array.get_size$collection();
        arraySet.ensureCapacity(arraySet.get_size$collection() + i11);
        if (arraySet.get_size$collection() != 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                arraySet.add(array.valueAt(i12));
            }
            return;
        }
        if (i11 > 0) {
            C35407q.m142876I0(array.getHashes$collection(), arraySet.getHashes$collection(), 0, 0, i11, 6, null);
            C35407q.m142888K0(array.getArray$collection(), arraySet.getArray$collection(), 0, 0, i11, 6, null);
            if (arraySet.get_size$collection() != 0) {
                throw new ConcurrentModificationException();
            }
            arraySet.set_size$collection(i11);
        }
    }

    @NotNull
    public static final <T> ArraySet<T> arraySetOf() {
        return new ArraySet<>(0, 1, null);
    }

    public static final <E> boolean removeAllInternal(@NotNull ArraySet<E> arraySet, @NotNull ArraySet<? extends E> array) {
        C35645f0.m144276p(arraySet, "<this>");
        C35645f0.m144276p(array, "array");
        int i11 = array.get_size$collection();
        int i12 = arraySet.get_size$collection();
        for (int i13 = 0; i13 < i11; i13++) {
            arraySet.remove(array.valueAt(i13));
        }
        return i12 != arraySet.get_size$collection();
    }

    public static final <E> boolean addInternal(@NotNull ArraySet<E> arraySet, E e11) {
        int i11;
        int iIndexOf;
        C35645f0.m144276p(arraySet, "<this>");
        int i12 = arraySet.get_size$collection();
        if (e11 == null) {
            iIndexOf = indexOfNull(arraySet);
            i11 = 0;
        } else {
            int iHashCode = e11.hashCode();
            i11 = iHashCode;
            iIndexOf = indexOf(arraySet, e11, iHashCode);
        }
        if (iIndexOf >= 0) {
            return false;
        }
        int i13 = ~iIndexOf;
        if (i12 >= arraySet.getHashes$collection().length) {
            int i14 = 8;
            if (i12 >= 8) {
                i14 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i14 = 4;
            }
            int[] hashes$collection = arraySet.getHashes$collection();
            Object[] array$collection = arraySet.getArray$collection();
            allocArrays(arraySet, i14);
            if (i12 != arraySet.get_size$collection()) {
                throw new ConcurrentModificationException();
            }
            if (!(arraySet.getHashes$collection().length == 0)) {
                C35407q.m142876I0(hashes$collection, arraySet.getHashes$collection(), 0, 0, hashes$collection.length, 6, null);
                C35407q.m142888K0(array$collection, arraySet.getArray$collection(), 0, 0, array$collection.length, 6, null);
            }
        }
        if (i13 < i12) {
            int i15 = i13 + 1;
            C35407q.m143115z0(arraySet.getHashes$collection(), arraySet.getHashes$collection(), i15, i13, i12);
            C35407q.m142834B0(arraySet.getArray$collection(), arraySet.getArray$collection(), i15, i13, i12);
        }
        if (i12 != arraySet.get_size$collection() || i13 >= arraySet.getHashes$collection().length) {
            throw new ConcurrentModificationException();
        }
        arraySet.getHashes$collection()[i13] = i11;
        arraySet.getArray$collection()[i13] = e11;
        arraySet.set_size$collection(arraySet.get_size$collection() + 1);
        return true;
    }

    public static final <E> void allocArrays(@NotNull ArraySet<E> arraySet, int i11) {
        C35645f0.m144276p(arraySet, "<this>");
        arraySet.setHashes$collection(new int[i11]);
        arraySet.setArray$collection(new Object[i11]);
    }

    @NotNull
    public static final <T> ArraySet<T> arraySetOf(@NotNull T... values) {
        C35645f0.m144276p(values, "values");
        ArraySet<T> arraySet = new ArraySet<>(values.length);
        for (T t11 : values) {
            arraySet.add(t11);
        }
        return arraySet;
    }

    public static final <E> int binarySearchInternal(@NotNull ArraySet<E> arraySet, int i11) {
        C35645f0.m144276p(arraySet, "<this>");
        try {
            return ContainerHelpersKt.binarySearch(arraySet.getHashes$collection(), arraySet.get_size$collection(), i11);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> void clearInternal(@NotNull ArraySet<E> arraySet) {
        C35645f0.m144276p(arraySet, "<this>");
        if (arraySet.get_size$collection() != 0) {
            arraySet.setHashes$collection(ContainerHelpersKt.EMPTY_INTS);
            arraySet.setArray$collection(ContainerHelpersKt.EMPTY_OBJECTS);
            arraySet.set_size$collection(0);
        }
        if (arraySet.get_size$collection() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean containsAllInternal(@NotNull ArraySet<E> arraySet, @NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(arraySet, "<this>");
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            if (!arraySet.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static final <E> boolean containsInternal(@NotNull ArraySet<E> arraySet, E e11) {
        C35645f0.m144276p(arraySet, "<this>");
        return arraySet.indexOf(e11) >= 0;
    }

    public static final <E> void ensureCapacityInternal(@NotNull ArraySet<E> arraySet, int i11) {
        C35645f0.m144276p(arraySet, "<this>");
        int i12 = arraySet.get_size$collection();
        if (arraySet.getHashes$collection().length < i11) {
            int[] hashes$collection = arraySet.getHashes$collection();
            Object[] array$collection = arraySet.getArray$collection();
            allocArrays(arraySet, i11);
            if (arraySet.get_size$collection() > 0) {
                C35407q.m142876I0(hashes$collection, arraySet.getHashes$collection(), 0, 0, arraySet.get_size$collection(), 6, null);
                C35407q.m142888K0(array$collection, arraySet.getArray$collection(), 0, 0, arraySet.get_size$collection(), 6, null);
            }
        }
        if (arraySet.get_size$collection() != i12) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean equalsInternal(@NotNull ArraySet<E> arraySet, @Nullable Object obj) {
        C35645f0.m144276p(arraySet, "<this>");
        if (arraySet == obj) {
            return true;
        }
        if (!(obj instanceof Set) || arraySet.size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int i11 = arraySet.get_size$collection();
            for (int i12 = 0; i12 < i11; i12++) {
                if (!((Set) obj).contains(arraySet.valueAt(i12))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static final <E> int hashCodeInternal(@NotNull ArraySet<E> arraySet) {
        C35645f0.m144276p(arraySet, "<this>");
        int[] hashes$collection = arraySet.getHashes$collection();
        int i11 = arraySet.get_size$collection();
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 += hashes$collection[i13];
        }
        return i12;
    }

    public static final <E> int indexOf(@NotNull ArraySet<E> arraySet, @Nullable Object obj, int i11) {
        C35645f0.m144276p(arraySet, "<this>");
        int i12 = arraySet.get_size$collection();
        if (i12 == 0) {
            return -1;
        }
        int iBinarySearchInternal = binarySearchInternal(arraySet, i11);
        if (iBinarySearchInternal < 0 || C35645f0.m144267g(obj, arraySet.getArray$collection()[iBinarySearchInternal])) {
            return iBinarySearchInternal;
        }
        int i13 = iBinarySearchInternal + 1;
        while (i13 < i12 && arraySet.getHashes$collection()[i13] == i11) {
            if (C35645f0.m144267g(obj, arraySet.getArray$collection()[i13])) {
                return i13;
            }
            i13++;
        }
        for (int i14 = iBinarySearchInternal - 1; i14 >= 0 && arraySet.getHashes$collection()[i14] == i11; i14--) {
            if (C35645f0.m144267g(obj, arraySet.getArray$collection()[i14])) {
                return i14;
            }
        }
        return ~i13;
    }

    public static final <E> int indexOfInternal(@NotNull ArraySet<E> arraySet, @Nullable Object obj) {
        C35645f0.m144276p(arraySet, "<this>");
        return obj == null ? indexOfNull(arraySet) : indexOf(arraySet, obj, obj.hashCode());
    }

    public static final <E> int indexOfNull(@NotNull ArraySet<E> arraySet) {
        C35645f0.m144276p(arraySet, "<this>");
        return indexOf(arraySet, null, 0);
    }

    public static final <E> boolean isEmptyInternal(@NotNull ArraySet<E> arraySet) {
        C35645f0.m144276p(arraySet, "<this>");
        return arraySet.get_size$collection() <= 0;
    }

    public static final <E> E removeAtInternal(@NotNull ArraySet<E> arraySet, int i11) {
        int i12;
        Object[] objArr;
        C35645f0.m144276p(arraySet, "<this>");
        int i13 = arraySet.get_size$collection();
        E e11 = (E) arraySet.getArray$collection()[i11];
        if (i13 <= 1) {
            arraySet.clear();
            return e11;
        }
        int i14 = i13 - 1;
        if (arraySet.getHashes$collection().length <= 8 || arraySet.get_size$collection() >= arraySet.getHashes$collection().length / 3) {
            if (i11 < i14) {
                int i15 = i11 + 1;
                C35407q.m143115z0(arraySet.getHashes$collection(), arraySet.getHashes$collection(), i11, i15, i13);
                C35407q.m142834B0(arraySet.getArray$collection(), arraySet.getArray$collection(), i11, i15, i13);
            }
            arraySet.getArray$collection()[i14] = null;
        } else {
            int i16 = arraySet.get_size$collection() > 8 ? arraySet.get_size$collection() + (arraySet.get_size$collection() >> 1) : 8;
            int[] hashes$collection = arraySet.getHashes$collection();
            Object[] array$collection = arraySet.getArray$collection();
            allocArrays(arraySet, i16);
            if (i11 > 0) {
                C35407q.m142876I0(hashes$collection, arraySet.getHashes$collection(), 0, 0, i11, 6, null);
                objArr = array$collection;
                C35407q.m142888K0(objArr, arraySet.getArray$collection(), 0, 0, i11, 6, null);
                i12 = i11;
            } else {
                i12 = i11;
                objArr = array$collection;
            }
            if (i12 < i14) {
                int i17 = i12 + 1;
                C35407q.m143115z0(hashes$collection, arraySet.getHashes$collection(), i12, i17, i13);
                C35407q.m142834B0(objArr, arraySet.getArray$collection(), i12, i17, i13);
            }
        }
        if (i13 != arraySet.get_size$collection()) {
            throw new ConcurrentModificationException();
        }
        arraySet.set_size$collection(i14);
        return e11;
    }

    public static final <E> boolean removeInternal(@NotNull ArraySet<E> arraySet, E e11) {
        C35645f0.m144276p(arraySet, "<this>");
        int iIndexOf = arraySet.indexOf(e11);
        if (iIndexOf < 0) {
            return false;
        }
        arraySet.removeAt(iIndexOf);
        return true;
    }

    public static final <E> boolean retainAllInternal(@NotNull ArraySet<E> arraySet, @NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(arraySet, "<this>");
        C35645f0.m144276p(elements, "elements");
        boolean z11 = false;
        for (int i11 = arraySet.get_size$collection() - 1; -1 < i11; i11--) {
            if (!C35411r0.m143284a2(elements, arraySet.getArray$collection()[i11])) {
                arraySet.removeAt(i11);
                z11 = true;
            }
        }
        return z11;
    }

    @NotNull
    public static final <E> String toStringInternal(@NotNull ArraySet<E> arraySet) {
        C35645f0.m144276p(arraySet, "<this>");
        if (arraySet.isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(arraySet.get_size$collection() * 14);
        sb2.append('{');
        int i11 = arraySet.get_size$collection();
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            E eValueAt = arraySet.valueAt(i12);
            if (eValueAt != arraySet) {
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

    public static final <E> E valueAtInternal(@NotNull ArraySet<E> arraySet, int i11) {
        C35645f0.m144276p(arraySet, "<this>");
        return (E) arraySet.getArray$collection()[i11];
    }

    public static final <E> boolean removeAllInternal(@NotNull ArraySet<E> arraySet, @NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(arraySet, "<this>");
        C35645f0.m144276p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= arraySet.remove(it.next());
        }
        return zRemove;
    }

    public static final <E> boolean addAllInternal(@NotNull ArraySet<E> arraySet, @NotNull Collection<? extends E> elements) {
        C35645f0.m144276p(arraySet, "<this>");
        C35645f0.m144276p(elements, "elements");
        arraySet.ensureCapacity(arraySet.get_size$collection() + elements.size());
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= arraySet.add(it.next());
        }
        return zAdd;
    }
}
