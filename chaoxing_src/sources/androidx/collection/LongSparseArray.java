package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Arrays;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38926k;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLongSparseArray.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n+ 2 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n1#1,255:1\n243#2:256\n256#2,6:257\n248#2,14:263\n267#2,8:277\n267#2,8:285\n278#2,9:293\n291#2,5:302\n299#2,8:307\n315#2,9:315\n349#2,12:324\n328#2,18:336\n363#2,26:354\n392#2,5:380\n400#2,5:385\n409#2,2:390\n328#2,18:392\n412#2:410\n416#2:411\n420#2,6:412\n328#2,18:418\n427#2:436\n432#2,6:437\n328#2,18:443\n441#2:461\n446#2,6:462\n328#2,18:468\n453#2,2:486\n458#2,2:488\n328#2,18:490\n461#2:508\n466#2,2:509\n328#2,18:511\n469#2,6:529\n479#2:535\n484#2:536\n489#2,8:537\n500#2,6:545\n328#2,18:551\n507#2,10:569\n520#2,21:579\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n*L\n93#1:256\n93#1:257,6\n100#1:263,14\n106#1:277,8\n111#1:285,8\n120#1:293,9\n125#1:302,5\n134#1:307,8\n145#1:315,9\n151#1:324,12\n151#1:336,18\n151#1:354,26\n157#1:380,5\n168#1:385,5\n173#1:390,2\n173#1:392,18\n173#1:410\n180#1:411\n192#1:412,6\n192#1:418,18\n192#1:436\n204#1:437,6\n204#1:443,18\n204#1:461\n212#1:462,6\n212#1:468,18\n212#1:486,2\n219#1:488,2\n219#1:490,18\n219#1:508\n228#1:509,2\n228#1:511,18\n228#1:529,6\n231#1:535\n234#1:536\n239#1:537,8\n245#1:545,6\n245#1:551,18\n245#1:569,10\n253#1:579,21\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class LongSparseArray<E> implements Cloneable {

    @InterfaceC38922g
    public /* synthetic */ boolean garbage;

    @InterfaceC38922g
    public /* synthetic */ long[] keys;

    @InterfaceC38922g
    public /* synthetic */ int size;

    @InterfaceC38922g
    public /* synthetic */ Object[] values;

    @InterfaceC38926k
    public LongSparseArray() {
        this(0, 1, null);
    }

    @Nullable
    public E get(long j11) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, j11);
        if (iBinarySearch < 0 || this.values[iBinarySearch] == LongSparseArrayKt.DELETED) {
            return null;
        }
        return (E) this.values[iBinarySearch];
    }

    public void remove(long j11) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, j11);
        if (iBinarySearch < 0 || this.values[iBinarySearch] == LongSparseArrayKt.DELETED) {
            return;
        }
        this.values[iBinarySearch] = LongSparseArrayKt.DELETED;
        this.garbage = true;
    }

    @Nullable
    public E replace(long j11, E e11) {
        int iIndexOfKey = indexOfKey(j11);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = this.values;
        E e12 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e11;
        return e12;
    }

    @InterfaceC38926k
    public LongSparseArray(int i11) {
        if (i11 == 0) {
            this.keys = ContainerHelpersKt.EMPTY_LONGS;
            this.values = ContainerHelpersKt.EMPTY_OBJECTS;
        } else {
            int iIdealLongArraySize = ContainerHelpersKt.idealLongArraySize(i11);
            this.keys = new long[iIdealLongArraySize];
            this.values = new Object[iIdealLongArraySize];
        }
    }

    public void append(long j11, E e11) {
        int i11 = this.size;
        if (i11 != 0 && j11 <= this.keys[i11 - 1]) {
            put(j11, e11);
            return;
        }
        if (this.garbage) {
            long[] jArr = this.keys;
            if (i11 >= jArr.length) {
                Object[] objArr = this.values;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != LongSparseArrayKt.DELETED) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.garbage = false;
                this.size = i12;
            }
        }
        int i14 = this.size;
        if (i14 >= this.keys.length) {
            int iIdealLongArraySize = ContainerHelpersKt.idealLongArraySize(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.keys, iIdealLongArraySize);
            C35645f0.m144275o(jArrCopyOf, "copyOf(this, newSize)");
            this.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealLongArraySize);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i14] = j11;
        this.values[i14] = e11;
        this.size = i14 + 1;
    }

    public void clear() {
        int i11 = this.size;
        Object[] objArr = this.values;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    @NotNull
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LongSparseArray<E> m170228clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C35645f0.m144274n(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        LongSparseArray<E> longSparseArray = (LongSparseArray) objClone;
        longSparseArray.keys = (long[]) this.keys.clone();
        longSparseArray.values = (Object[]) this.values.clone();
        return longSparseArray;
    }

    @InterfaceC35700o(message = "Alias for `remove(key)`.", replaceWith = @InterfaceC36765z0(expression = "remove(key)", imports = {}))
    public void delete(long j11) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, j11);
        if (iBinarySearch < 0 || this.values[iBinarySearch] == LongSparseArrayKt.DELETED) {
            return;
        }
        this.values[iBinarySearch] = LongSparseArrayKt.DELETED;
        this.garbage = true;
    }

    public int indexOfKey(long j11) {
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != LongSparseArrayKt.DELETED) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        return ContainerHelpersKt.binarySearch(this.keys, this.size, j11);
    }

    public int indexOfValue(E e11) {
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != LongSparseArrayKt.DELETED) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        int i14 = this.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.values[i15] == e11) {
                return i15;
            }
        }
        return -1;
    }

    public long keyAt(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
        }
        if (this.garbage) {
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != LongSparseArrayKt.DELETED) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            this.garbage = false;
            this.size = i13;
        }
        return this.keys[i11];
    }

    public void put(long j11, E e11) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, j11);
        if (iBinarySearch >= 0) {
            this.values[iBinarySearch] = e11;
            return;
        }
        int i11 = ~iBinarySearch;
        if (i11 < this.size && this.values[i11] == LongSparseArrayKt.DELETED) {
            this.keys[i11] = j11;
            this.values[i11] = e11;
            return;
        }
        if (this.garbage) {
            int i12 = this.size;
            long[] jArr = this.keys;
            if (i12 >= jArr.length) {
                Object[] objArr = this.values;
                int i13 = 0;
                for (int i14 = 0; i14 < i12; i14++) {
                    Object obj = objArr[i14];
                    if (obj != LongSparseArrayKt.DELETED) {
                        if (i14 != i13) {
                            jArr[i13] = jArr[i14];
                            objArr[i13] = obj;
                            objArr[i14] = null;
                        }
                        i13++;
                    }
                }
                this.garbage = false;
                this.size = i13;
                i11 = ~ContainerHelpersKt.binarySearch(this.keys, i13, j11);
            }
        }
        int i15 = this.size;
        if (i15 >= this.keys.length) {
            int iIdealLongArraySize = ContainerHelpersKt.idealLongArraySize(i15 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.keys, iIdealLongArraySize);
            C35645f0.m144275o(jArrCopyOf, "copyOf(this, newSize)");
            this.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealLongArraySize);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i16 = this.size;
        if (i16 - i11 != 0) {
            long[] jArr2 = this.keys;
            int i17 = i11 + 1;
            C35407q.m142828A0(jArr2, jArr2, i17, i11, i16);
            Object[] objArr2 = this.values;
            C35407q.m142834B0(objArr2, objArr2, i17, i11, this.size);
        }
        this.keys[i11] = j11;
        this.values[i11] = e11;
        this.size++;
    }

    public void putAll(@NotNull LongSparseArray<? extends E> other) {
        C35645f0.m144276p(other, "other");
        int size = other.size();
        for (int i11 = 0; i11 < size; i11++) {
            put(other.keyAt(i11), other.valueAt(i11));
        }
    }

    public void removeAt(int i11) {
        if (this.values[i11] != LongSparseArrayKt.DELETED) {
            this.values[i11] = LongSparseArrayKt.DELETED;
            this.garbage = true;
        }
    }

    public void setValueAt(int i11, E e11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
        }
        if (this.garbage) {
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != LongSparseArrayKt.DELETED) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            this.garbage = false;
            this.size = i13;
        }
        this.values[i11] = e11;
    }

    public int size() {
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != LongSparseArrayKt.DELETED) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        return this.size;
    }

    public E valueAt(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
        }
        if (this.garbage) {
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != LongSparseArrayKt.DELETED) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            this.garbage = false;
            this.size = i13;
        }
        return (E) this.values[i11];
    }

    public boolean containsKey(long j11) {
        if (indexOfKey(j11) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(E e11) {
        if (indexOfValue(e11) >= 0) {
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Nullable
    public E putIfAbsent(long j11, E e11) {
        E e12 = get(j11);
        if (e12 == null) {
            put(j11, e11);
        }
        return e12;
    }

    @NotNull
    public String toString() {
        if (size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append('{');
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            sb2.append(keyAt(i12));
            sb2.append(C32947a.f126952h);
            E eValueAt = valueAt(i12);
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

    public E get(long j11, E e11) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, j11);
        return (iBinarySearch < 0 || this.values[iBinarySearch] == LongSparseArrayKt.DELETED) ? e11 : (E) this.values[iBinarySearch];
    }

    public boolean replace(long j11, E e11, E e12) {
        int iIndexOfKey = indexOfKey(j11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(this.values[iIndexOfKey], e11)) {
            return false;
        }
        this.values[iIndexOfKey] = e12;
        return true;
    }

    public boolean remove(long j11, E e11) {
        int iIndexOfKey = indexOfKey(j11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(e11, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public /* synthetic */ LongSparseArray(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 10 : i11);
    }
}
