package androidx.core.util;

import android.util.LongSparseArray;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.collections.AbstractC35370d1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLongSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.kt\nandroidx/core/util/LongSparseArrayKt\n*L\n1#1,99:1\n77#1,4:100\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.kt\nandroidx/core/util/LongSparseArrayKt\n*L\n73#1:100,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LongSparseArrayKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.core.util.LongSparseArrayKt$valueIterator$1 */
    public static final class C13271<T> implements Iterator<T>, InterfaceC39452a {
        final /* synthetic */ LongSparseArray<T> $this_valueIterator;
        private int index;

        public C13271(LongSparseArray<T> longSparseArray) {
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

    @NotNull
    public static final <T> AbstractC35370d1 keyIterator(@NotNull final LongSparseArray<T> longSparseArray) {
        return new AbstractC35370d1() { // from class: androidx.core.util.LongSparseArrayKt.keyIterator.1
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
    public static final <T> LongSparseArray<T> plus(@NotNull LongSparseArray<T> longSparseArray, @NotNull LongSparseArray<T> longSparseArray2) {
        LongSparseArray<T> longSparseArray3 = new LongSparseArray<>(longSparseArray.size() + longSparseArray2.size());
        putAll(longSparseArray3, longSparseArray);
        putAll(longSparseArray3, longSparseArray2);
        return longSparseArray3;
    }

    @NotNull
    public static final <T> Iterator<T> valueIterator(@NotNull LongSparseArray<T> longSparseArray) {
        return new C13271(longSparseArray);
    }

    public static final <T> boolean contains(@NotNull LongSparseArray<T> longSparseArray, long j11) {
        if (longSparseArray.indexOfKey(j11) >= 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean containsKey(@NotNull LongSparseArray<T> longSparseArray, long j11) {
        if (longSparseArray.indexOfKey(j11) >= 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean containsValue(@NotNull LongSparseArray<T> longSparseArray, T t11) {
        if (longSparseArray.indexOfValue(t11) >= 0) {
            return true;
        }
        return false;
    }

    public static final <T> void forEach(@NotNull LongSparseArray<T> longSparseArray, @NotNull InterfaceC39214p<? super Long, ? super T, C35487h2> interfaceC39214p) {
        int size = longSparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC39214p.invoke(Long.valueOf(longSparseArray.keyAt(i11)), longSparseArray.valueAt(i11));
        }
    }

    public static final <T> T getOrDefault(@NotNull LongSparseArray<T> longSparseArray, long j11, T t11) {
        T t12 = longSparseArray.get(j11);
        if (t12 == null) {
            return t11;
        }
        return t12;
    }

    public static final <T> T getOrElse(@NotNull LongSparseArray<T> longSparseArray, long j11, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        T t11 = longSparseArray.get(j11);
        if (t11 == null) {
            return interfaceC39199a.invoke();
        }
        return t11;
    }

    public static final <T> int getSize(@NotNull LongSparseArray<T> longSparseArray) {
        return longSparseArray.size();
    }

    public static final <T> boolean isEmpty(@NotNull LongSparseArray<T> longSparseArray) {
        if (longSparseArray.size() == 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean isNotEmpty(@NotNull LongSparseArray<T> longSparseArray) {
        if (longSparseArray.size() != 0) {
            return true;
        }
        return false;
    }

    public static final <T> void putAll(@NotNull LongSparseArray<T> longSparseArray, @NotNull LongSparseArray<T> longSparseArray2) {
        int size = longSparseArray2.size();
        for (int i11 = 0; i11 < size; i11++) {
            longSparseArray.put(longSparseArray2.keyAt(i11), longSparseArray2.valueAt(i11));
        }
    }

    public static final <T> boolean remove(@NotNull LongSparseArray<T> longSparseArray, long j11, T t11) {
        int iIndexOfKey = longSparseArray.indexOfKey(j11);
        if (iIndexOfKey >= 0 && C35645f0.m144267g(t11, longSparseArray.valueAt(iIndexOfKey))) {
            longSparseArray.removeAt(iIndexOfKey);
            return true;
        }
        return false;
    }

    public static final <T> void set(@NotNull LongSparseArray<T> longSparseArray, long j11, T t11) {
        longSparseArray.put(j11, t11);
    }
}
