package androidx.core.util;

import android.util.SparseBooleanArray;
import kotlin.C35487h2;
import kotlin.collections.AbstractC35365c0;
import kotlin.collections.AbstractC35366c1;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSparseBooleanArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseBooleanArray.kt\nandroidx/core/util/SparseBooleanArrayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n77#1,4:97\n1#2:96\n*S KotlinDebug\n*F\n+ 1 SparseBooleanArray.kt\nandroidx/core/util/SparseBooleanArrayKt\n*L\n73#1:97,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SparseBooleanArrayKt {
    @NotNull
    public static final AbstractC35366c1 keyIterator(@NotNull final SparseBooleanArray sparseBooleanArray) {
        return new AbstractC35366c1() { // from class: androidx.core.util.SparseBooleanArrayKt.keyIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseBooleanArray.size();
            }

            @Override // kotlin.collections.AbstractC35366c1
            public int nextInt() {
                SparseBooleanArray sparseBooleanArray2 = sparseBooleanArray;
                int i11 = this.index;
                this.index = i11 + 1;
                return sparseBooleanArray2.keyAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    @NotNull
    public static final SparseBooleanArray plus(@NotNull SparseBooleanArray sparseBooleanArray, @NotNull SparseBooleanArray sparseBooleanArray2) {
        SparseBooleanArray sparseBooleanArray3 = new SparseBooleanArray(sparseBooleanArray.size() + sparseBooleanArray2.size());
        putAll(sparseBooleanArray3, sparseBooleanArray);
        putAll(sparseBooleanArray3, sparseBooleanArray2);
        return sparseBooleanArray3;
    }

    @NotNull
    public static final AbstractC35365c0 valueIterator(@NotNull final SparseBooleanArray sparseBooleanArray) {
        return new AbstractC35365c0() { // from class: androidx.core.util.SparseBooleanArrayKt.valueIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseBooleanArray.size();
            }

            @Override // kotlin.collections.AbstractC35365c0
            public boolean nextBoolean() {
                SparseBooleanArray sparseBooleanArray2 = sparseBooleanArray;
                int i11 = this.index;
                this.index = i11 + 1;
                return sparseBooleanArray2.valueAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    public static final boolean contains(@NotNull SparseBooleanArray sparseBooleanArray, int i11) {
        if (sparseBooleanArray.indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean containsKey(@NotNull SparseBooleanArray sparseBooleanArray, int i11) {
        if (sparseBooleanArray.indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean containsValue(@NotNull SparseBooleanArray sparseBooleanArray, boolean z11) {
        if (sparseBooleanArray.indexOfValue(z11) >= 0) {
            return true;
        }
        return false;
    }

    public static final void forEach(@NotNull SparseBooleanArray sparseBooleanArray, @NotNull InterfaceC39214p<? super Integer, ? super Boolean, C35487h2> interfaceC39214p) {
        int size = sparseBooleanArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC39214p.invoke(Integer.valueOf(sparseBooleanArray.keyAt(i11)), Boolean.valueOf(sparseBooleanArray.valueAt(i11)));
        }
    }

    public static final boolean getOrDefault(@NotNull SparseBooleanArray sparseBooleanArray, int i11, boolean z11) {
        return sparseBooleanArray.get(i11, z11);
    }

    public static final boolean getOrElse(@NotNull SparseBooleanArray sparseBooleanArray, int i11, @NotNull InterfaceC39199a<Boolean> interfaceC39199a) {
        int iIndexOfKey = sparseBooleanArray.indexOfKey(i11);
        if (iIndexOfKey >= 0) {
            return sparseBooleanArray.valueAt(iIndexOfKey);
        }
        return interfaceC39199a.invoke().booleanValue();
    }

    public static final int getSize(@NotNull SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray.size();
    }

    public static final boolean isEmpty(@NotNull SparseBooleanArray sparseBooleanArray) {
        if (sparseBooleanArray.size() == 0) {
            return true;
        }
        return false;
    }

    public static final boolean isNotEmpty(@NotNull SparseBooleanArray sparseBooleanArray) {
        if (sparseBooleanArray.size() != 0) {
            return true;
        }
        return false;
    }

    public static final void putAll(@NotNull SparseBooleanArray sparseBooleanArray, @NotNull SparseBooleanArray sparseBooleanArray2) {
        int size = sparseBooleanArray2.size();
        for (int i11 = 0; i11 < size; i11++) {
            sparseBooleanArray.put(sparseBooleanArray2.keyAt(i11), sparseBooleanArray2.valueAt(i11));
        }
    }

    public static final boolean remove(@NotNull SparseBooleanArray sparseBooleanArray, int i11, boolean z11) {
        int iIndexOfKey = sparseBooleanArray.indexOfKey(i11);
        if (iIndexOfKey >= 0 && z11 == sparseBooleanArray.valueAt(iIndexOfKey)) {
            sparseBooleanArray.delete(i11);
            return true;
        }
        return false;
    }

    public static final void set(@NotNull SparseBooleanArray sparseBooleanArray, int i11, boolean z11) {
        sparseBooleanArray.put(i11, z11);
    }
}
