package androidx.core.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TreeIterator<T> implements Iterator<T>, InterfaceC39452a {

    @NotNull
    private final InterfaceC39210l<T, Iterator<T>> getChildIterator;

    @NotNull
    private Iterator<? extends T> iterator;

    @NotNull
    private final List<Iterator<T>> stack = new ArrayList();

    private final void prepareNextIterator(T t11) {
        Iterator<T> itInvoke = this.getChildIterator.invoke(t11);
        if (itInvoke != null && itInvoke.hasNext()) {
            this.stack.add(this.iterator);
            this.iterator = itInvoke;
        } else {
            while (!this.iterator.hasNext() && !this.stack.isEmpty()) {
                this.iterator = (Iterator) C35411r0.m143385u3(this.stack);
                C35396m0.m142720Q0(this.stack);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        T next = this.iterator.next();
        prepareNextIterator(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TreeIterator(@NotNull Iterator<? extends T> it, @NotNull InterfaceC39210l<? super T, ? extends Iterator<? extends T>> interfaceC39210l) {
        this.getChildIterator = interfaceC39210l;
        this.iterator = it;
    }
}
