package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.InterfaceC35673t0;
import r50.InterfaceC39455d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIndexBasedArrayIterator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndexBasedArrayIterator.kt\nandroidx/collection/IndexBasedArrayIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class IndexBasedArrayIterator<T> implements Iterator<T>, InterfaceC39455d {
    private boolean canRemove;
    private int index;
    private int size;

    public abstract T elementAt(int i11);

    public abstract void removeAt(int i11);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.size;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.canRemove) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i11 = this.index - 1;
        this.index = i11;
        removeAt(i11);
        this.size--;
        this.canRemove = false;
    }

    public IndexBasedArrayIterator(int i11) {
        this.size = i11;
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            T tElementAt = elementAt(this.index);
            this.index++;
            this.canRemove = true;
            return tElementAt;
        }
        throw new NoSuchElementException();
    }
}
