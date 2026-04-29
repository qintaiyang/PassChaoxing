package androidx.core.util;

import android.util.SparseLongArray;
import kotlin.C35487h2;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.AbstractC35370d1;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSparseLongArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseLongArray.kt\nandroidx/core/util/SparseLongArrayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n75#1,4:95\n1#2:94\n*S KotlinDebug\n*F\n+ 1 SparseLongArray.kt\nandroidx/core/util/SparseLongArrayKt\n*L\n71#1:95,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SparseLongArrayKt {
    @NotNull
    public static final AbstractC35366c1 keyIterator(@NotNull final SparseLongArray sparseLongArray) {
        return new AbstractC35366c1() { // from class: androidx.core.util.SparseLongArrayKt.keyIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseLongArray.size();
            }

            @Override // kotlin.collections.AbstractC35366c1
            public int nextInt() {
                SparseLongArray sparseLongArray2 = sparseLongArray;
                int i11 = this.index;
                this.index = i11 + 1;
                return sparseLongArray2.keyAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    @NotNull
    public static final SparseLongArray plus(@NotNull SparseLongArray sparseLongArray, @NotNull SparseLongArray sparseLongArray2) {
        SparseLongArray sparseLongArray3 = new SparseLongArray(sparseLongArray.size() + sparseLongArray2.size());
        putAll(sparseLongArray3, sparseLongArray);
        putAll(sparseLongArray3, sparseLongArray2);
        return sparseLongArray3;
    }

    @NotNull
    public static final AbstractC35370d1 valueIterator(@NotNull final SparseLongArray sparseLongArray) {
        return new AbstractC35370d1() { // from class: androidx.core.util.SparseLongArrayKt.valueIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseLongArray.size();
            }

            @Override // kotlin.collections.AbstractC35370d1
            public long nextLong() {
                SparseLongArray sparseLongArray2 = sparseLongArray;
                int i11 = this.index;
                this.index = i11 + 1;
                return sparseLongArray2.valueAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    public static final boolean contains(@NotNull SparseLongArray sparseLongArray, int i11) {
        if (sparseLongArray.indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean containsKey(@NotNull SparseLongArray sparseLongArray, int i11) {
        if (sparseLongArray.indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean containsValue(@NotNull SparseLongArray sparseLongArray, long j11) {
        if (sparseLongArray.indexOfValue(j11) >= 0) {
            return true;
        }
        return false;
    }

    public static final void forEach(@NotNull SparseLongArray sparseLongArray, @NotNull InterfaceC39214p<? super Integer, ? super Long, C35487h2> interfaceC39214p) {
        int size = sparseLongArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC39214p.invoke(Integer.valueOf(sparseLongArray.keyAt(i11)), Long.valueOf(sparseLongArray.valueAt(i11)));
        }
    }

    public static final long getOrDefault(@NotNull SparseLongArray sparseLongArray, int i11, long j11) {
        return sparseLongArray.get(i11, j11);
    }

    public static final long getOrElse(@NotNull SparseLongArray sparseLongArray, int i11, @NotNull InterfaceC39199a<Long> interfaceC39199a) {
        int iIndexOfKey = sparseLongArray.indexOfKey(i11);
        if (iIndexOfKey >= 0) {
            return sparseLongArray.valueAt(iIndexOfKey);
        }
        return interfaceC39199a.invoke().longValue();
    }

    public static final int getSize(@NotNull SparseLongArray sparseLongArray) {
        return sparseLongArray.size();
    }

    public static final boolean isEmpty(@NotNull SparseLongArray sparseLongArray) {
        if (sparseLongArray.size() == 0) {
            return true;
        }
        return false;
    }

    public static final boolean isNotEmpty(@NotNull SparseLongArray sparseLongArray) {
        if (sparseLongArray.size() != 0) {
            return true;
        }
        return false;
    }

    public static final void putAll(@NotNull SparseLongArray sparseLongArray, @NotNull SparseLongArray sparseLongArray2) {
        int size = sparseLongArray2.size();
        for (int i11 = 0; i11 < size; i11++) {
            sparseLongArray.put(sparseLongArray2.keyAt(i11), sparseLongArray2.valueAt(i11));
        }
    }

    public static final boolean remove(@NotNull SparseLongArray sparseLongArray, int i11, long j11) {
        int iIndexOfKey = sparseLongArray.indexOfKey(i11);
        if (iIndexOfKey >= 0 && j11 == sparseLongArray.valueAt(iIndexOfKey)) {
            sparseLongArray.removeAt(iIndexOfKey);
            return true;
        }
        return false;
    }

    public static final void set(@NotNull SparseLongArray sparseLongArray, int i11, long j11) {
        sparseLongArray.put(i11, j11);
    }
}
