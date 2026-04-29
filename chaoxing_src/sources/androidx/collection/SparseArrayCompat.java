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
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSparseArrayCompat.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n+ 2 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n1#1,273:1\n275#2,9:274\n288#2,5:283\n296#2,5:288\n304#2,8:293\n320#2,9:301\n353#2,40:310\n396#2,2:350\n353#2,47:352\n403#2,3:399\n353#2,40:402\n407#2:442\n412#2,4:443\n419#2:447\n423#2,4:448\n431#2,8:452\n443#2,5:460\n451#2,4:465\n459#2,9:469\n472#2:478\n477#2:479\n459#2,9:480\n482#2,8:489\n493#2,17:497\n513#2,21:514\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n*L\n130#1:274,9\n135#1:283,5\n144#1:288,5\n152#1:293,8\n163#1:301,9\n169#1:310,40\n176#1:350,2\n176#1:352,47\n186#1:399,3\n186#1:402,40\n186#1:442\n191#1:443,4\n205#1:447\n212#1:448,4\n218#1:452,8\n224#1:460,5\n234#1:465,4\n246#1:469,9\n249#1:478\n252#1:479\n252#1:480,9\n257#1:489,8\n263#1:497,17\n271#1:514,21\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SparseArrayCompat<E> implements Cloneable {

    @InterfaceC38922g
    public /* synthetic */ boolean garbage;

    @InterfaceC38922g
    public /* synthetic */ int[] keys;

    @InterfaceC38922g
    public /* synthetic */ int size;

    @InterfaceC38922g
    public /* synthetic */ Object[] values;

    @InterfaceC38926k
    public SparseArrayCompat() {
        this(0, 1, null);
    }

    @Nullable
    public E get(int i11) {
        return (E) SparseArrayCompatKt.commonGet(this, i11);
    }

    public void remove(int i11) {
        SparseArrayCompatKt.commonRemove(this, i11);
    }

    @Nullable
    public E replace(int i11, E e11) {
        int iIndexOfKey = indexOfKey(i11);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = this.values;
        E e12 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e11;
        return e12;
    }

    @InterfaceC38926k
    public SparseArrayCompat(int i11) {
        if (i11 == 0) {
            this.keys = ContainerHelpersKt.EMPTY_INTS;
            this.values = ContainerHelpersKt.EMPTY_OBJECTS;
        } else {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i11);
            this.keys = new int[iIdealIntArraySize];
            this.values = new Object[iIdealIntArraySize];
        }
    }

    public void append(int i11, E e11) {
        int i12 = this.size;
        if (i12 != 0 && i11 <= this.keys[i12 - 1]) {
            put(i11, e11);
            return;
        }
        if (this.garbage && i12 >= this.keys.length) {
            SparseArrayCompatKt.m1534gc(this);
        }
        int i13 = this.size;
        if (i13 >= this.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i13 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
            C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i13] = i11;
        this.values[i13] = e11;
        this.size = i13 + 1;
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
    public SparseArrayCompat<E> m170229clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C35645f0.m144274n(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        SparseArrayCompat<E> sparseArrayCompat = (SparseArrayCompat) objClone;
        sparseArrayCompat.keys = (int[]) this.keys.clone();
        sparseArrayCompat.values = (Object[]) this.values.clone();
        return sparseArrayCompat;
    }

    public boolean containsValue(E e11) {
        if (this.garbage) {
            SparseArrayCompatKt.m1534gc(this);
        }
        int i11 = this.size;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                i12 = -1;
                break;
            }
            if (this.values[i12] == e11) {
                break;
            }
            i12++;
        }
        return i12 >= 0;
    }

    public E get(int i11, E e11) {
        return (E) SparseArrayCompatKt.commonGet(this, i11, e11);
    }

    public int indexOfKey(int i11) {
        if (this.garbage) {
            SparseArrayCompatKt.m1534gc(this);
        }
        return ContainerHelpersKt.binarySearch(this.keys, this.size, i11);
    }

    public int indexOfValue(E e11) {
        if (this.garbage) {
            SparseArrayCompatKt.m1534gc(this);
        }
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.values[i12] == e11) {
                return i12;
            }
        }
        return -1;
    }

    public int keyAt(int i11) {
        if (this.garbage) {
            SparseArrayCompatKt.m1534gc(this);
        }
        return this.keys[i11];
    }

    public void put(int i11, E e11) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, i11);
        if (iBinarySearch >= 0) {
            this.values[iBinarySearch] = e11;
            return;
        }
        int i12 = ~iBinarySearch;
        if (i12 < this.size && this.values[i12] == SparseArrayCompatKt.DELETED) {
            this.keys[i12] = i11;
            this.values[i12] = e11;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            SparseArrayCompatKt.m1534gc(this);
            i12 = ~ContainerHelpersKt.binarySearch(this.keys, this.size, i11);
        }
        int i13 = this.size;
        if (i13 >= this.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i13 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
            C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i14 = this.size;
        if (i14 - i12 != 0) {
            int[] iArr = this.keys;
            int i15 = i12 + 1;
            C35407q.m143115z0(iArr, iArr, i15, i12, i14);
            Object[] objArr = this.values;
            C35407q.m142834B0(objArr, objArr, i15, i12, this.size);
        }
        this.keys[i12] = i11;
        this.values[i12] = e11;
        this.size++;
    }

    public void putAll(@NotNull SparseArrayCompat<? extends E> other) {
        C35645f0.m144276p(other, "other");
        int size = other.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = other.keyAt(i11);
            E eValueAt = other.valueAt(i11);
            int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, iKeyAt);
            if (iBinarySearch >= 0) {
                this.values[iBinarySearch] = eValueAt;
            } else {
                int i12 = ~iBinarySearch;
                if (i12 >= this.size || this.values[i12] != SparseArrayCompatKt.DELETED) {
                    if (this.garbage && this.size >= this.keys.length) {
                        SparseArrayCompatKt.m1534gc(this);
                        i12 = ~ContainerHelpersKt.binarySearch(this.keys, this.size, iKeyAt);
                    }
                    int i13 = this.size;
                    if (i13 >= this.keys.length) {
                        int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i13 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
                        C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
                        this.keys = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
                        C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
                        this.values = objArrCopyOf;
                    }
                    int i14 = this.size;
                    if (i14 - i12 != 0) {
                        int[] iArr = this.keys;
                        int i15 = i12 + 1;
                        C35407q.m143115z0(iArr, iArr, i15, i12, i14);
                        Object[] objArr = this.values;
                        C35407q.m142834B0(objArr, objArr, i15, i12, this.size);
                    }
                    this.keys[i12] = iKeyAt;
                    this.values[i12] = eValueAt;
                    this.size++;
                } else {
                    this.keys[i12] = iKeyAt;
                    this.values[i12] = eValueAt;
                }
            }
        }
    }

    public boolean remove(int i11, @Nullable Object obj) {
        int iIndexOfKey = indexOfKey(i11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(obj, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public void removeAt(int i11) {
        if (this.values[i11] != SparseArrayCompatKt.DELETED) {
            this.values[i11] = SparseArrayCompatKt.DELETED;
            this.garbage = true;
        }
    }

    public void removeAtRange(int i11, int i12) {
        int iMin = Math.min(i12, i11 + i12);
        while (i11 < iMin) {
            removeAt(i11);
            i11++;
        }
    }

    public void setValueAt(int i11, E e11) {
        if (this.garbage) {
            SparseArrayCompatKt.m1534gc(this);
        }
        this.values[i11] = e11;
    }

    public int size() {
        if (this.garbage) {
            SparseArrayCompatKt.m1534gc(this);
        }
        return this.size;
    }

    public E valueAt(int i11) {
        if (this.garbage) {
            SparseArrayCompatKt.m1534gc(this);
        }
        return (E) this.values[i11];
    }

    public boolean containsKey(int i11) {
        if (indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    @InterfaceC35700o(message = "Alias for remove(int).", replaceWith = @InterfaceC36765z0(expression = "remove(key)", imports = {}))
    public void delete(int i11) {
        remove(i11);
    }

    @InterfaceC38925j(name = "getIsEmpty")
    public final boolean getIsEmpty() {
        return isEmpty();
    }

    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Nullable
    public E putIfAbsent(int i11, E e11) {
        E e12 = (E) SparseArrayCompatKt.commonGet(this, i11);
        if (e12 == null) {
            int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, i11);
            if (iBinarySearch >= 0) {
                this.values[iBinarySearch] = e11;
                return e12;
            }
            int i12 = ~iBinarySearch;
            if (i12 < this.size && this.values[i12] == SparseArrayCompatKt.DELETED) {
                this.keys[i12] = i11;
                this.values[i12] = e11;
                return e12;
            }
            if (this.garbage && this.size >= this.keys.length) {
                SparseArrayCompatKt.m1534gc(this);
                i12 = ~ContainerHelpersKt.binarySearch(this.keys, this.size, i11);
            }
            int i13 = this.size;
            if (i13 >= this.keys.length) {
                int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i13 + 1);
                int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
                C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
                this.keys = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
                C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
                this.values = objArrCopyOf;
            }
            int i14 = this.size;
            if (i14 - i12 != 0) {
                int[] iArr = this.keys;
                int i15 = i12 + 1;
                C35407q.m143115z0(iArr, iArr, i15, i12, i14);
                Object[] objArr = this.values;
                C35407q.m142834B0(objArr, objArr, i15, i12, this.size);
            }
            this.keys[i12] = i11;
            this.values[i12] = e11;
            this.size++;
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
            if (eValueAt != this) {
                sb2.append(eValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C35645f0.m144275o(string, "buffer.toString()");
        return string;
    }

    public boolean replace(int i11, E e11, E e12) {
        int iIndexOfKey = indexOfKey(i11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(this.values[iIndexOfKey], e11)) {
            return false;
        }
        this.values[iIndexOfKey] = e12;
        return true;
    }

    public /* synthetic */ SparseArrayCompat(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 10 : i11);
    }
}
