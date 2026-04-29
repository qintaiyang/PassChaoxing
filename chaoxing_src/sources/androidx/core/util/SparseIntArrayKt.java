package androidx.core.util;

import android.util.SparseIntArray;
import kotlin.C35487h2;
import kotlin.collections.AbstractC35366c1;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSparseIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseIntArray.kt\nandroidx/core/util/SparseIntArrayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n75#1,4:95\n1#2:94\n*S KotlinDebug\n*F\n+ 1 SparseIntArray.kt\nandroidx/core/util/SparseIntArrayKt\n*L\n71#1:95,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SparseIntArrayKt {
    @NotNull
    public static final AbstractC35366c1 keyIterator(@NotNull final SparseIntArray sparseIntArray) {
        return new AbstractC35366c1() { // from class: androidx.core.util.SparseIntArrayKt.keyIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseIntArray.size();
            }

            @Override // kotlin.collections.AbstractC35366c1
            public int nextInt() {
                SparseIntArray sparseIntArray2 = sparseIntArray;
                int i11 = this.index;
                this.index = i11 + 1;
                return sparseIntArray2.keyAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    @NotNull
    public static final SparseIntArray plus(@NotNull SparseIntArray sparseIntArray, @NotNull SparseIntArray sparseIntArray2) {
        SparseIntArray sparseIntArray3 = new SparseIntArray(sparseIntArray.size() + sparseIntArray2.size());
        putAll(sparseIntArray3, sparseIntArray);
        putAll(sparseIntArray3, sparseIntArray2);
        return sparseIntArray3;
    }

    @NotNull
    public static final AbstractC35366c1 valueIterator(@NotNull final SparseIntArray sparseIntArray) {
        return new AbstractC35366c1() { // from class: androidx.core.util.SparseIntArrayKt.valueIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseIntArray.size();
            }

            @Override // kotlin.collections.AbstractC35366c1
            public int nextInt() {
                SparseIntArray sparseIntArray2 = sparseIntArray;
                int i11 = this.index;
                this.index = i11 + 1;
                return sparseIntArray2.valueAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    public static final boolean contains(@NotNull SparseIntArray sparseIntArray, int i11) {
        if (sparseIntArray.indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean containsKey(@NotNull SparseIntArray sparseIntArray, int i11) {
        if (sparseIntArray.indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean containsValue(@NotNull SparseIntArray sparseIntArray, int i11) {
        if (sparseIntArray.indexOfValue(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final void forEach(@NotNull SparseIntArray sparseIntArray, @NotNull InterfaceC39214p<? super Integer, ? super Integer, C35487h2> interfaceC39214p) {
        int size = sparseIntArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC39214p.invoke(Integer.valueOf(sparseIntArray.keyAt(i11)), Integer.valueOf(sparseIntArray.valueAt(i11)));
        }
    }

    public static final int getOrDefault(@NotNull SparseIntArray sparseIntArray, int i11, int i12) {
        return sparseIntArray.get(i11, i12);
    }

    public static final int getOrElse(@NotNull SparseIntArray sparseIntArray, int i11, @NotNull InterfaceC39199a<Integer> interfaceC39199a) {
        int iIndexOfKey = sparseIntArray.indexOfKey(i11);
        if (iIndexOfKey >= 0) {
            return sparseIntArray.valueAt(iIndexOfKey);
        }
        return interfaceC39199a.invoke().intValue();
    }

    public static final int getSize(@NotNull SparseIntArray sparseIntArray) {
        return sparseIntArray.size();
    }

    public static final boolean isEmpty(@NotNull SparseIntArray sparseIntArray) {
        if (sparseIntArray.size() == 0) {
            return true;
        }
        return false;
    }

    public static final boolean isNotEmpty(@NotNull SparseIntArray sparseIntArray) {
        if (sparseIntArray.size() != 0) {
            return true;
        }
        return false;
    }

    public static final void putAll(@NotNull SparseIntArray sparseIntArray, @NotNull SparseIntArray sparseIntArray2) {
        int size = sparseIntArray2.size();
        for (int i11 = 0; i11 < size; i11++) {
            sparseIntArray.put(sparseIntArray2.keyAt(i11), sparseIntArray2.valueAt(i11));
        }
    }

    public static final boolean remove(@NotNull SparseIntArray sparseIntArray, int i11, int i12) {
        int iIndexOfKey = sparseIntArray.indexOfKey(i11);
        if (iIndexOfKey >= 0 && i12 == sparseIntArray.valueAt(iIndexOfKey)) {
            sparseIntArray.removeAt(iIndexOfKey);
            return true;
        }
        return false;
    }

    public static final void set(@NotNull SparseIntArray sparseIntArray, int i11, int i12) {
        sparseIntArray.put(i11, i12);
    }
}
