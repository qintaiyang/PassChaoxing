package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Arrays;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSparseArrayCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n1#1,535:1\n244#1,6:536\n244#1,6:542\n353#1,40:548\n353#1,40:588\n459#1,9:628\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n255#1:536,6\n260#1:542,6\n397#1:548,40\n405#1:588,40\n477#1:628,9\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SparseArrayCompatKt {

    @NotNull
    private static final Object DELETED = new Object();

    @Nullable
    public static final <E> E commonGet(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11) {
        E e11;
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
        if (iBinarySearch < 0 || (e11 = (E) sparseArrayCompat.values[iBinarySearch]) == DELETED) {
            return null;
        }
        return e11;
    }

    public static final <E> void commonRemove(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
        if (iBinarySearch >= 0) {
            Object[] objArr = sparseArrayCompat.values;
            Object obj = objArr[iBinarySearch];
            Object obj2 = DELETED;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                sparseArrayCompat.garbage = true;
            }
        }
    }

    @Nullable
    public static final <E> E commonReplace(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, E e11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int iIndexOfKey = sparseArrayCompat.indexOfKey(i11);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = sparseArrayCompat.values;
        E e12 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e11;
        return e12;
    }

    public static final <E> void commonAppend(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, E e11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int i12 = sparseArrayCompat.size;
        if (i12 != 0 && i11 <= sparseArrayCompat.keys[i12 - 1]) {
            sparseArrayCompat.put(i11, e11);
            return;
        }
        if (sparseArrayCompat.garbage && i12 >= sparseArrayCompat.keys.length) {
            m1534gc(sparseArrayCompat);
        }
        int i13 = sparseArrayCompat.size;
        if (i13 >= sparseArrayCompat.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i13 + 1);
            int[] iArrCopyOf = Arrays.copyOf(sparseArrayCompat.keys, iIdealIntArraySize);
            C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
            sparseArrayCompat.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(sparseArrayCompat.values, iIdealIntArraySize);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            sparseArrayCompat.values = objArrCopyOf;
        }
        sparseArrayCompat.keys[i13] = i11;
        sparseArrayCompat.values[i13] = e11;
        sparseArrayCompat.size = i13 + 1;
    }

    public static final <E> void commonClear(@NotNull SparseArrayCompat<E> sparseArrayCompat) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int i11 = sparseArrayCompat.size;
        Object[] objArr = sparseArrayCompat.values;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        sparseArrayCompat.size = 0;
        sparseArrayCompat.garbage = false;
    }

    public static final <E> boolean commonContainsKey(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return sparseArrayCompat.indexOfKey(i11) >= 0;
    }

    public static final <E> boolean commonContainsValue(@NotNull SparseArrayCompat<E> sparseArrayCompat, E e11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.garbage) {
            m1534gc(sparseArrayCompat);
        }
        int i11 = sparseArrayCompat.size;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                i12 = -1;
                break;
            }
            if (sparseArrayCompat.values[i12] == e11) {
                break;
            }
            i12++;
        }
        return i12 >= 0;
    }

    public static final <E> int commonIndexOfKey(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.garbage) {
            m1534gc(sparseArrayCompat);
        }
        return ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
    }

    public static final <E> int commonIndexOfValue(@NotNull SparseArrayCompat<E> sparseArrayCompat, E e11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.garbage) {
            m1534gc(sparseArrayCompat);
        }
        int i11 = sparseArrayCompat.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (sparseArrayCompat.values[i12] == e11) {
                return i12;
            }
        }
        return -1;
    }

    public static final <E> boolean commonIsEmpty(@NotNull SparseArrayCompat<E> sparseArrayCompat) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return sparseArrayCompat.size() == 0;
    }

    public static final <E> int commonKeyAt(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.garbage) {
            m1534gc(sparseArrayCompat);
        }
        return sparseArrayCompat.keys[i11];
    }

    public static final <E> void commonPut(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, E e11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
        if (iBinarySearch >= 0) {
            sparseArrayCompat.values[iBinarySearch] = e11;
            return;
        }
        int i12 = ~iBinarySearch;
        if (i12 < sparseArrayCompat.size && sparseArrayCompat.values[i12] == DELETED) {
            sparseArrayCompat.keys[i12] = i11;
            sparseArrayCompat.values[i12] = e11;
            return;
        }
        if (sparseArrayCompat.garbage && sparseArrayCompat.size >= sparseArrayCompat.keys.length) {
            m1534gc(sparseArrayCompat);
            i12 = ~ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
        }
        int i13 = sparseArrayCompat.size;
        if (i13 >= sparseArrayCompat.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i13 + 1);
            int[] iArrCopyOf = Arrays.copyOf(sparseArrayCompat.keys, iIdealIntArraySize);
            C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
            sparseArrayCompat.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(sparseArrayCompat.values, iIdealIntArraySize);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            sparseArrayCompat.values = objArrCopyOf;
        }
        int i14 = sparseArrayCompat.size;
        if (i14 - i12 != 0) {
            int[] iArr = sparseArrayCompat.keys;
            int i15 = i12 + 1;
            C35407q.m143115z0(iArr, iArr, i15, i12, i14);
            Object[] objArr = sparseArrayCompat.values;
            C35407q.m142834B0(objArr, objArr, i15, i12, sparseArrayCompat.size);
        }
        sparseArrayCompat.keys[i12] = i11;
        sparseArrayCompat.values[i12] = e11;
        sparseArrayCompat.size++;
    }

    public static final <E> void commonPutAll(@NotNull SparseArrayCompat<E> sparseArrayCompat, @NotNull SparseArrayCompat<? extends E> other) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        C35645f0.m144276p(other, "other");
        int size = other.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = other.keyAt(i11);
            E eValueAt = other.valueAt(i11);
            int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, iKeyAt);
            if (iBinarySearch >= 0) {
                sparseArrayCompat.values[iBinarySearch] = eValueAt;
            } else {
                int i12 = ~iBinarySearch;
                if (i12 >= sparseArrayCompat.size || sparseArrayCompat.values[i12] != DELETED) {
                    if (sparseArrayCompat.garbage && sparseArrayCompat.size >= sparseArrayCompat.keys.length) {
                        m1534gc(sparseArrayCompat);
                        i12 = ~ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, iKeyAt);
                    }
                    int i13 = sparseArrayCompat.size;
                    if (i13 >= sparseArrayCompat.keys.length) {
                        int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i13 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(sparseArrayCompat.keys, iIdealIntArraySize);
                        C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
                        sparseArrayCompat.keys = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(sparseArrayCompat.values, iIdealIntArraySize);
                        C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
                        sparseArrayCompat.values = objArrCopyOf;
                    }
                    int i14 = sparseArrayCompat.size;
                    if (i14 - i12 != 0) {
                        int[] iArr = sparseArrayCompat.keys;
                        int i15 = i12 + 1;
                        C35407q.m143115z0(iArr, iArr, i15, i12, i14);
                        Object[] objArr = sparseArrayCompat.values;
                        C35407q.m142834B0(objArr, objArr, i15, i12, sparseArrayCompat.size);
                    }
                    sparseArrayCompat.keys[i12] = iKeyAt;
                    sparseArrayCompat.values[i12] = eValueAt;
                    sparseArrayCompat.size++;
                } else {
                    sparseArrayCompat.keys[i12] = iKeyAt;
                    sparseArrayCompat.values[i12] = eValueAt;
                }
            }
        }
    }

    @Nullable
    public static final <E> E commonPutIfAbsent(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, E e11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        E e12 = (E) commonGet(sparseArrayCompat, i11);
        if (e12 == null) {
            int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
            if (iBinarySearch >= 0) {
                sparseArrayCompat.values[iBinarySearch] = e11;
                return e12;
            }
            int i12 = ~iBinarySearch;
            if (i12 < sparseArrayCompat.size && sparseArrayCompat.values[i12] == DELETED) {
                sparseArrayCompat.keys[i12] = i11;
                sparseArrayCompat.values[i12] = e11;
                return e12;
            }
            if (sparseArrayCompat.garbage && sparseArrayCompat.size >= sparseArrayCompat.keys.length) {
                m1534gc(sparseArrayCompat);
                i12 = ~ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
            }
            int i13 = sparseArrayCompat.size;
            if (i13 >= sparseArrayCompat.keys.length) {
                int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i13 + 1);
                int[] iArrCopyOf = Arrays.copyOf(sparseArrayCompat.keys, iIdealIntArraySize);
                C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
                sparseArrayCompat.keys = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(sparseArrayCompat.values, iIdealIntArraySize);
                C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
                sparseArrayCompat.values = objArrCopyOf;
            }
            int i14 = sparseArrayCompat.size;
            if (i14 - i12 != 0) {
                int[] iArr = sparseArrayCompat.keys;
                int i15 = i12 + 1;
                C35407q.m143115z0(iArr, iArr, i15, i12, i14);
                Object[] objArr = sparseArrayCompat.values;
                C35407q.m142834B0(objArr, objArr, i15, i12, sparseArrayCompat.size);
            }
            sparseArrayCompat.keys[i12] = i11;
            sparseArrayCompat.values[i12] = e11;
            sparseArrayCompat.size++;
        }
        return e12;
    }

    public static final <E> void commonRemoveAt(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.values[i11] != DELETED) {
            sparseArrayCompat.values[i11] = DELETED;
            sparseArrayCompat.garbage = true;
        }
    }

    public static final <E> void commonRemoveAtRange(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, int i12) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int iMin = Math.min(i12, i11 + i12);
        while (i11 < iMin) {
            sparseArrayCompat.removeAt(i11);
            i11++;
        }
    }

    public static final <E> void commonSetValueAt(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, E e11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.garbage) {
            m1534gc(sparseArrayCompat);
        }
        sparseArrayCompat.values[i11] = e11;
    }

    public static final <E> int commonSize(@NotNull SparseArrayCompat<E> sparseArrayCompat) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.garbage) {
            m1534gc(sparseArrayCompat);
        }
        return sparseArrayCompat.size;
    }

    @NotNull
    public static final <E> String commonToString(@NotNull SparseArrayCompat<E> sparseArrayCompat) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(sparseArrayCompat.size * 28);
        sb2.append('{');
        int i11 = sparseArrayCompat.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            sb2.append(sparseArrayCompat.keyAt(i12));
            sb2.append(C32947a.f126952h);
            E eValueAt = sparseArrayCompat.valueAt(i12);
            if (eValueAt != sparseArrayCompat) {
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

    public static final <E> E commonValueAt(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        if (sparseArrayCompat.garbage) {
            m1534gc(sparseArrayCompat);
        }
        return (E) sparseArrayCompat.values[i11];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gc */
    public static final <E> void m1534gc(SparseArrayCompat<E> sparseArrayCompat) {
        int i11 = sparseArrayCompat.size;
        int[] iArr = sparseArrayCompat.keys;
        Object[] objArr = sparseArrayCompat.values;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != DELETED) {
                if (i13 != i12) {
                    iArr[i12] = iArr[i13];
                    objArr[i12] = obj;
                    objArr[i13] = null;
                }
                i12++;
            }
        }
        sparseArrayCompat.garbage = false;
        sparseArrayCompat.size = i12;
    }

    private static final <E, T extends E> T internalGet(SparseArrayCompat<E> sparseArrayCompat, int i11, T t11) {
        T t12;
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
        return (iBinarySearch < 0 || (t12 = (T) sparseArrayCompat.values[iBinarySearch]) == DELETED) ? t11 : t12;
    }

    public static final <E> E commonGet(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, E e11) {
        E e12;
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i11);
        return (iBinarySearch < 0 || (e12 = (E) sparseArrayCompat.values[iBinarySearch]) == DELETED) ? e11 : e12;
    }

    public static final <E> boolean commonReplace(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, E e11, E e12) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int iIndexOfKey = sparseArrayCompat.indexOfKey(i11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(sparseArrayCompat.values[iIndexOfKey], e11)) {
            return false;
        }
        sparseArrayCompat.values[iIndexOfKey] = e12;
        return true;
    }

    public static final <E> boolean commonRemove(@NotNull SparseArrayCompat<E> sparseArrayCompat, int i11, @Nullable Object obj) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        int iIndexOfKey = sparseArrayCompat.indexOfKey(i11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(obj, sparseArrayCompat.valueAt(iIndexOfKey))) {
            return false;
        }
        sparseArrayCompat.removeAt(iIndexOfKey);
        return true;
    }
}
