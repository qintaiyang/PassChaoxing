package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.collections.AbstractC35370d1;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p563f2.C32947a;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLongSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n1#1,606:1\n256#1,6:607\n256#1,6:613\n328#1,18:619\n328#1,18:637\n328#1,18:655\n328#1,18:673\n328#1,18:691\n328#1,18:709\n328#1,18:727\n328#1,18:745\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n243#1:607,6\n248#1:613,6\n360#1:619,18\n410#1:637,18\n425#1:655,18\n437#1:673,18\n451#1:691,18\n459#1:709,18\n467#1:727,18\n505#1:745,18\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LongSparseArrayKt {

    @NotNull
    private static final Object DELETED = new Object();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.collection.LongSparseArrayKt$valueIterator$1 */
    public static final class C09791<T> implements Iterator<T>, InterfaceC39452a {
        final /* synthetic */ LongSparseArray<T> $this_valueIterator;
        private int index;

        public C09791(LongSparseArray<T> longSparseArray) {
            this.$this_valueIterator = longSparseArray;
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.$this_valueIterator.size();
        }

        @Override // java.util.Iterator
        public T next() {
            LongSparseArray<T> longSparseArray = this.$this_valueIterator;
            int i11 = this.index;
            this.index = i11 + 1;
            return longSparseArray.valueAt(i11);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i11) {
            this.index = i11;
        }
    }

    @Nullable
    public static final <E> E commonGet(@NotNull LongSparseArray<E> longSparseArray, long j11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j11);
        if (iBinarySearch < 0 || longSparseArray.values[iBinarySearch] == DELETED) {
            return null;
        }
        return (E) longSparseArray.values[iBinarySearch];
    }

    public static final <E> void commonRemove(@NotNull LongSparseArray<E> longSparseArray, long j11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j11);
        if (iBinarySearch < 0 || longSparseArray.values[iBinarySearch] == DELETED) {
            return;
        }
        longSparseArray.values[iBinarySearch] = DELETED;
        longSparseArray.garbage = true;
    }

    @Nullable
    public static final <E> E commonReplace(@NotNull LongSparseArray<E> longSparseArray, long j11, E e11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int iIndexOfKey = longSparseArray.indexOfKey(j11);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = longSparseArray.values;
        E e12 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e11;
        return e12;
    }

    public static final <E> void commonAppend(@NotNull LongSparseArray<E> longSparseArray, long j11, E e11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int i11 = longSparseArray.size;
        if (i11 != 0 && j11 <= longSparseArray.keys[i11 - 1]) {
            longSparseArray.put(j11, e11);
            return;
        }
        if (longSparseArray.garbage) {
            long[] jArr = longSparseArray.keys;
            if (i11 >= jArr.length) {
                Object[] objArr = longSparseArray.values;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != DELETED) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                longSparseArray.garbage = false;
                longSparseArray.size = i12;
            }
        }
        int i14 = longSparseArray.size;
        if (i14 >= longSparseArray.keys.length) {
            int iIdealLongArraySize = ContainerHelpersKt.idealLongArraySize(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(longSparseArray.keys, iIdealLongArraySize);
            C35645f0.m144275o(jArrCopyOf, "copyOf(this, newSize)");
            longSparseArray.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(longSparseArray.values, iIdealLongArraySize);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            longSparseArray.values = objArrCopyOf;
        }
        longSparseArray.keys[i14] = j11;
        longSparseArray.values[i14] = e11;
        longSparseArray.size = i14 + 1;
    }

    public static final <E> void commonClear(@NotNull LongSparseArray<E> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int i11 = longSparseArray.size;
        Object[] objArr = longSparseArray.values;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        longSparseArray.size = 0;
        longSparseArray.garbage = false;
    }

    public static final <E> boolean commonContainsKey(@NotNull LongSparseArray<E> longSparseArray, long j11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return longSparseArray.indexOfKey(j11) >= 0;
    }

    public static final <E> boolean commonContainsValue(@NotNull LongSparseArray<E> longSparseArray, E e11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return longSparseArray.indexOfValue(e11) >= 0;
    }

    public static final <E> void commonGc(@NotNull LongSparseArray<E> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int i11 = longSparseArray.size;
        long[] jArr = longSparseArray.keys;
        Object[] objArr = longSparseArray.values;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != DELETED) {
                if (i13 != i12) {
                    jArr[i12] = jArr[i13];
                    objArr[i12] = obj;
                    objArr[i13] = null;
                }
                i12++;
            }
        }
        longSparseArray.garbage = false;
        longSparseArray.size = i12;
    }

    public static final <T extends E, E> T commonGetInternal(@NotNull LongSparseArray<E> longSparseArray, long j11, T t11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j11);
        return (iBinarySearch < 0 || longSparseArray.values[iBinarySearch] == DELETED) ? t11 : (T) longSparseArray.values[iBinarySearch];
    }

    public static final <E> int commonIndexOfKey(@NotNull LongSparseArray<E> longSparseArray, long j11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        if (longSparseArray.garbage) {
            int i11 = longSparseArray.size;
            long[] jArr = longSparseArray.keys;
            Object[] objArr = longSparseArray.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != DELETED) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            longSparseArray.garbage = false;
            longSparseArray.size = i12;
        }
        return ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j11);
    }

    public static final <E> int commonIndexOfValue(@NotNull LongSparseArray<E> longSparseArray, E e11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        if (longSparseArray.garbage) {
            int i11 = longSparseArray.size;
            long[] jArr = longSparseArray.keys;
            Object[] objArr = longSparseArray.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != DELETED) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            longSparseArray.garbage = false;
            longSparseArray.size = i12;
        }
        int i14 = longSparseArray.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (longSparseArray.values[i15] == e11) {
                return i15;
            }
        }
        return -1;
    }

    public static final <E> boolean commonIsEmpty(@NotNull LongSparseArray<E> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return longSparseArray.size() == 0;
    }

    public static final <E> long commonKeyAt(@NotNull LongSparseArray<E> longSparseArray, int i11) {
        int i12;
        C35645f0.m144276p(longSparseArray, "<this>");
        if (i11 < 0 || i11 >= (i12 = longSparseArray.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
        }
        if (longSparseArray.garbage) {
            long[] jArr = longSparseArray.keys;
            Object[] objArr = longSparseArray.values;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != DELETED) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            longSparseArray.garbage = false;
            longSparseArray.size = i13;
        }
        return longSparseArray.keys[i11];
    }

    public static final <E> void commonPut(@NotNull LongSparseArray<E> longSparseArray, long j11, E e11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j11);
        if (iBinarySearch >= 0) {
            longSparseArray.values[iBinarySearch] = e11;
            return;
        }
        int i11 = ~iBinarySearch;
        if (i11 < longSparseArray.size && longSparseArray.values[i11] == DELETED) {
            longSparseArray.keys[i11] = j11;
            longSparseArray.values[i11] = e11;
            return;
        }
        if (longSparseArray.garbage) {
            int i12 = longSparseArray.size;
            long[] jArr = longSparseArray.keys;
            if (i12 >= jArr.length) {
                Object[] objArr = longSparseArray.values;
                int i13 = 0;
                for (int i14 = 0; i14 < i12; i14++) {
                    Object obj = objArr[i14];
                    if (obj != DELETED) {
                        if (i14 != i13) {
                            jArr[i13] = jArr[i14];
                            objArr[i13] = obj;
                            objArr[i14] = null;
                        }
                        i13++;
                    }
                }
                longSparseArray.garbage = false;
                longSparseArray.size = i13;
                i11 = ~ContainerHelpersKt.binarySearch(longSparseArray.keys, i13, j11);
            }
        }
        int i15 = longSparseArray.size;
        if (i15 >= longSparseArray.keys.length) {
            int iIdealLongArraySize = ContainerHelpersKt.idealLongArraySize(i15 + 1);
            long[] jArrCopyOf = Arrays.copyOf(longSparseArray.keys, iIdealLongArraySize);
            C35645f0.m144275o(jArrCopyOf, "copyOf(this, newSize)");
            longSparseArray.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(longSparseArray.values, iIdealLongArraySize);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            longSparseArray.values = objArrCopyOf;
        }
        int i16 = longSparseArray.size;
        if (i16 - i11 != 0) {
            long[] jArr2 = longSparseArray.keys;
            int i17 = i11 + 1;
            C35407q.m142828A0(jArr2, jArr2, i17, i11, i16);
            Object[] objArr2 = longSparseArray.values;
            C35407q.m142834B0(objArr2, objArr2, i17, i11, longSparseArray.size);
        }
        longSparseArray.keys[i11] = j11;
        longSparseArray.values[i11] = e11;
        longSparseArray.size++;
    }

    public static final <E> void commonPutAll(@NotNull LongSparseArray<E> longSparseArray, @NotNull LongSparseArray<? extends E> other) {
        C35645f0.m144276p(longSparseArray, "<this>");
        C35645f0.m144276p(other, "other");
        int size = other.size();
        for (int i11 = 0; i11 < size; i11++) {
            longSparseArray.put(other.keyAt(i11), other.valueAt(i11));
        }
    }

    @Nullable
    public static final <E> E commonPutIfAbsent(@NotNull LongSparseArray<E> longSparseArray, long j11, E e11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        E e12 = longSparseArray.get(j11);
        if (e12 == null) {
            longSparseArray.put(j11, e11);
        }
        return e12;
    }

    public static final <E> void commonRemoveAt(@NotNull LongSparseArray<E> longSparseArray, int i11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        if (longSparseArray.values[i11] != DELETED) {
            longSparseArray.values[i11] = DELETED;
            longSparseArray.garbage = true;
        }
    }

    public static final <E> void commonSetValueAt(@NotNull LongSparseArray<E> longSparseArray, int i11, E e11) {
        int i12;
        C35645f0.m144276p(longSparseArray, "<this>");
        if (i11 < 0 || i11 >= (i12 = longSparseArray.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
        }
        if (longSparseArray.garbage) {
            long[] jArr = longSparseArray.keys;
            Object[] objArr = longSparseArray.values;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != DELETED) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            longSparseArray.garbage = false;
            longSparseArray.size = i13;
        }
        longSparseArray.values[i11] = e11;
    }

    public static final <E> int commonSize(@NotNull LongSparseArray<E> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        if (longSparseArray.garbage) {
            int i11 = longSparseArray.size;
            long[] jArr = longSparseArray.keys;
            Object[] objArr = longSparseArray.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != DELETED) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            longSparseArray.garbage = false;
            longSparseArray.size = i12;
        }
        return longSparseArray.size;
    }

    @NotNull
    public static final <E> String commonToString(@NotNull LongSparseArray<E> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        if (longSparseArray.size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(longSparseArray.size * 28);
        sb2.append('{');
        int i11 = longSparseArray.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            sb2.append(longSparseArray.keyAt(i12));
            sb2.append(C32947a.f126952h);
            E eValueAt = longSparseArray.valueAt(i12);
            if (eValueAt != sb2) {
                sb2.append(eValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final <E> E commonValueAt(@NotNull LongSparseArray<E> longSparseArray, int i11) {
        int i12;
        C35645f0.m144276p(longSparseArray, "<this>");
        if (i11 < 0 || i11 >= (i12 = longSparseArray.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
        }
        if (longSparseArray.garbage) {
            long[] jArr = longSparseArray.keys;
            Object[] objArr = longSparseArray.values;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != DELETED) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            longSparseArray.garbage = false;
            longSparseArray.size = i13;
        }
        return (E) longSparseArray.values[i11];
    }

    public static final <T> boolean contains(@NotNull LongSparseArray<T> longSparseArray, long j11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return longSparseArray.containsKey(j11);
    }

    public static final <T> void forEach(@NotNull LongSparseArray<T> longSparseArray, @NotNull InterfaceC39214p<? super Long, ? super T, C35487h2> action) {
        C35645f0.m144276p(longSparseArray, "<this>");
        C35645f0.m144276p(action, "action");
        int size = longSparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            action.invoke(Long.valueOf(longSparseArray.keyAt(i11)), longSparseArray.valueAt(i11));
        }
    }

    public static final <T> T getOrDefault(@NotNull LongSparseArray<T> longSparseArray, long j11, T t11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return longSparseArray.get(j11, t11);
    }

    public static final <T> T getOrElse(@NotNull LongSparseArray<T> longSparseArray, long j11, @NotNull InterfaceC39199a<? extends T> defaultValue) {
        C35645f0.m144276p(longSparseArray, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        T t11 = longSparseArray.get(j11);
        return t11 == null ? defaultValue.invoke() : t11;
    }

    public static final <T> int getSize(@NotNull LongSparseArray<T> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return longSparseArray.size();
    }

    public static final <T> boolean isNotEmpty(@NotNull LongSparseArray<T> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return !longSparseArray.isEmpty();
    }

    @NotNull
    public static final <T> AbstractC35370d1 keyIterator(@NotNull final LongSparseArray<T> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return new AbstractC35370d1() { // from class: androidx.collection.LongSparseArrayKt.keyIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < longSparseArray.size();
            }

            @Override // kotlin.collections.AbstractC35370d1
            public long nextLong() {
                LongSparseArray<T> longSparseArray2 = longSparseArray;
                int i11 = this.index;
                this.index = i11 + 1;
                return longSparseArray2.keyAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    @NotNull
    public static final <T> LongSparseArray<T> plus(@NotNull LongSparseArray<T> longSparseArray, @NotNull LongSparseArray<T> other) {
        C35645f0.m144276p(longSparseArray, "<this>");
        C35645f0.m144276p(other, "other");
        LongSparseArray<T> longSparseArray2 = new LongSparseArray<>(longSparseArray.size() + other.size());
        longSparseArray2.putAll(longSparseArray);
        longSparseArray2.putAll(other);
        return longSparseArray2;
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean remove(LongSparseArray longSparseArray, long j11, Object obj) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return longSparseArray.remove(j11, obj);
    }

    public static final <T> void set(@NotNull LongSparseArray<T> longSparseArray, long j11, T t11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        longSparseArray.put(j11, t11);
    }

    @NotNull
    public static final <T> Iterator<T> valueIterator(@NotNull LongSparseArray<T> longSparseArray) {
        C35645f0.m144276p(longSparseArray, "<this>");
        return new C09791(longSparseArray);
    }

    public static final <E> E commonGet(@NotNull LongSparseArray<E> longSparseArray, long j11, E e11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j11);
        return (iBinarySearch < 0 || longSparseArray.values[iBinarySearch] == DELETED) ? e11 : (E) longSparseArray.values[iBinarySearch];
    }

    public static final <E> boolean commonReplace(@NotNull LongSparseArray<E> longSparseArray, long j11, E e11, E e12) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int iIndexOfKey = longSparseArray.indexOfKey(j11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(longSparseArray.values[iIndexOfKey], e11)) {
            return false;
        }
        longSparseArray.values[iIndexOfKey] = e12;
        return true;
    }

    public static final <E> boolean commonRemove(@NotNull LongSparseArray<E> longSparseArray, long j11, E e11) {
        C35645f0.m144276p(longSparseArray, "<this>");
        int iIndexOfKey = longSparseArray.indexOfKey(j11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(e11, longSparseArray.valueAt(iIndexOfKey))) {
            return false;
        }
        longSparseArray.removeAt(iIndexOfKey);
        return true;
    }

    public static /* synthetic */ void getSize$annotations(LongSparseArray longSparseArray) {
    }
}
