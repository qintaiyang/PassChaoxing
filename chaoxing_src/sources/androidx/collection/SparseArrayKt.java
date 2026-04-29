package androidx.collection;

import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.collections.AbstractC35366c1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SparseArrayKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.collection.SparseArrayKt$valueIterator$1 */
    public static final class C09891<T> implements Iterator<T>, InterfaceC39452a {
        final /* synthetic */ SparseArrayCompat<T> $this_valueIterator;
        private int index;

        public C09891(SparseArrayCompat<T> sparseArrayCompat) {
            this.$this_valueIterator = sparseArrayCompat;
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
            SparseArrayCompat<T> sparseArrayCompat = this.$this_valueIterator;
            int i11 = this.index;
            this.index = i11 + 1;
            return sparseArrayCompat.valueAt(i11);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i11) {
            this.index = i11;
        }
    }

    public static final <T> boolean contains(@NotNull SparseArrayCompat<T> sparseArrayCompat, int i11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return sparseArrayCompat.containsKey(i11);
    }

    public static final <T> void forEach(@NotNull SparseArrayCompat<T> sparseArrayCompat, @NotNull InterfaceC39214p<? super Integer, ? super T, C35487h2> action) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        C35645f0.m144276p(action, "action");
        int size = sparseArrayCompat.size();
        for (int i11 = 0; i11 < size; i11++) {
            action.invoke(Integer.valueOf(sparseArrayCompat.keyAt(i11)), sparseArrayCompat.valueAt(i11));
        }
    }

    public static final <T> T getOrDefault(@NotNull SparseArrayCompat<T> sparseArrayCompat, int i11, T t11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return sparseArrayCompat.get(i11, t11);
    }

    public static final <T> T getOrElse(@NotNull SparseArrayCompat<T> sparseArrayCompat, int i11, @NotNull InterfaceC39199a<? extends T> defaultValue) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        T t11 = sparseArrayCompat.get(i11);
        return t11 == null ? defaultValue.invoke() : t11;
    }

    public static final <T> int getSize(@NotNull SparseArrayCompat<T> sparseArrayCompat) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return sparseArrayCompat.size();
    }

    public static final <T> boolean isNotEmpty(@NotNull SparseArrayCompat<T> sparseArrayCompat) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return !sparseArrayCompat.isEmpty();
    }

    @NotNull
    public static final <T> AbstractC35366c1 keyIterator(@NotNull final SparseArrayCompat<T> sparseArrayCompat) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return new AbstractC35366c1() { // from class: androidx.collection.SparseArrayKt.keyIterator.1
            private int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseArrayCompat.size();
            }

            @Override // kotlin.collections.AbstractC35366c1
            public int nextInt() {
                SparseArrayCompat<T> sparseArrayCompat2 = sparseArrayCompat;
                int i11 = this.index;
                this.index = i11 + 1;
                return sparseArrayCompat2.keyAt(i11);
            }

            public final void setIndex(int i11) {
                this.index = i11;
            }
        };
    }

    @NotNull
    public static final <T> SparseArrayCompat<T> plus(@NotNull SparseArrayCompat<T> sparseArrayCompat, @NotNull SparseArrayCompat<T> other) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        C35645f0.m144276p(other, "other");
        SparseArrayCompat<T> sparseArrayCompat2 = new SparseArrayCompat<>(sparseArrayCompat.size() + other.size());
        sparseArrayCompat2.putAll(sparseArrayCompat);
        sparseArrayCompat2.putAll(other);
        return sparseArrayCompat2;
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean remove(SparseArrayCompat sparseArrayCompat, int i11, Object obj) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return sparseArrayCompat.remove(i11, obj);
    }

    public static final <T> void set(@NotNull SparseArrayCompat<T> sparseArrayCompat, int i11, T t11) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        sparseArrayCompat.put(i11, t11);
    }

    @NotNull
    public static final <T> Iterator<T> valueIterator(@NotNull SparseArrayCompat<T> sparseArrayCompat) {
        C35645f0.m144276p(sparseArrayCompat, "<this>");
        return new C09891(sparseArrayCompat);
    }
}
