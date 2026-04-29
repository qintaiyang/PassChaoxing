package androidx.core.util;

import android.util.SparseArray;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.collections.AbstractC35366c1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n1#1,94:1\n76#1,4:95\n*S KotlinDebug\n*F\n+ 1 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n72#1:95,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SparseArrayKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.core.util.SparseArrayKt$valueIterator$1 */
    public static final class C13341<T> implements Iterator<T>, InterfaceC39452a {
        final /* synthetic */ SparseArray<T> $this_valueIterator;
        private int index;

        public C13341(SparseArray<T> sparseArray) {
            this.$this_valueIterator = sparseArray;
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
            SparseArray<T> sparseArray = this.$this_valueIterator;
            int i11 = this.index;
            this.index = i11 + 1;
            return sparseArray.valueAt(i11);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i11) {
            this.index = i11;
        }
    }

    @NotNull
    public static final <T> AbstractC35366c1 keyIterator(@NotNull final SparseArray<T> sparseArray) {
        return new AbstractC35366c1() { // from class: androidx.core.util.SparseArrayKt.keyIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseArray.size();
            }

            @Override // kotlin.collections.AbstractC35366c1
            public int nextInt() {
                SparseArray<T> sparseArray2 = sparseArray;
                int i11 = this.index;
                this.index = i11 + 1;
                return sparseArray2.keyAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    @NotNull
    public static final <T> SparseArray<T> plus(@NotNull SparseArray<T> sparseArray, @NotNull SparseArray<T> sparseArray2) {
        SparseArray<T> sparseArray3 = new SparseArray<>(sparseArray.size() + sparseArray2.size());
        putAll(sparseArray3, sparseArray);
        putAll(sparseArray3, sparseArray2);
        return sparseArray3;
    }

    @NotNull
    public static final <T> Iterator<T> valueIterator(@NotNull SparseArray<T> sparseArray) {
        return new C13341(sparseArray);
    }

    public static final <T> boolean contains(@NotNull SparseArray<T> sparseArray, int i11) {
        if (sparseArray.indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean containsKey(@NotNull SparseArray<T> sparseArray, int i11) {
        if (sparseArray.indexOfKey(i11) >= 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean containsValue(@NotNull SparseArray<T> sparseArray, T t11) {
        if (sparseArray.indexOfValue(t11) >= 0) {
            return true;
        }
        return false;
    }

    public static final <T> void forEach(@NotNull SparseArray<T> sparseArray, @NotNull InterfaceC39214p<? super Integer, ? super T, C35487h2> interfaceC39214p) {
        int size = sparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC39214p.invoke(Integer.valueOf(sparseArray.keyAt(i11)), sparseArray.valueAt(i11));
        }
    }

    public static final <T> T getOrDefault(@NotNull SparseArray<T> sparseArray, int i11, T t11) {
        T t12 = sparseArray.get(i11);
        if (t12 == null) {
            return t11;
        }
        return t12;
    }

    public static final <T> T getOrElse(@NotNull SparseArray<T> sparseArray, int i11, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        T t11 = sparseArray.get(i11);
        if (t11 == null) {
            return interfaceC39199a.invoke();
        }
        return t11;
    }

    public static final <T> int getSize(@NotNull SparseArray<T> sparseArray) {
        return sparseArray.size();
    }

    public static final <T> boolean isEmpty(@NotNull SparseArray<T> sparseArray) {
        if (sparseArray.size() == 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean isNotEmpty(@NotNull SparseArray<T> sparseArray) {
        if (sparseArray.size() != 0) {
            return true;
        }
        return false;
    }

    public static final <T> void putAll(@NotNull SparseArray<T> sparseArray, @NotNull SparseArray<T> sparseArray2) {
        int size = sparseArray2.size();
        for (int i11 = 0; i11 < size; i11++) {
            sparseArray.put(sparseArray2.keyAt(i11), sparseArray2.valueAt(i11));
        }
    }

    public static final <T> boolean remove(@NotNull SparseArray<T> sparseArray, int i11, T t11) {
        int iIndexOfKey = sparseArray.indexOfKey(i11);
        if (iIndexOfKey >= 0 && C35645f0.m144267g(t11, sparseArray.valueAt(iIndexOfKey))) {
            sparseArray.removeAt(iIndexOfKey);
            return true;
        }
        return false;
    }

    public static final <T> void set(@NotNull SparseArray<T> sparseArray, int i11, T t11) {
        sparseArray.put(i11, t11);
    }
}
