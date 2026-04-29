package androidx.test.espresso.core.internal.deps.guava.collect;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {
    private Object nextOrNull;

    public abstract Object computeNext(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.nextOrNull != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t11 = (T) this.nextOrNull;
        if (t11 == null) {
            throw new NoSuchElementException();
        }
        this.nextOrNull = computeNext(t11);
        return t11;
    }

    public AbstractSequentialIterator(Object obj) {
        this.nextOrNull = obj;
    }
}
