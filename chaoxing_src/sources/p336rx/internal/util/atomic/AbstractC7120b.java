package p336rx.internal.util.atomic;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7120b<E> extends AbstractQueue<E> {

    /* renamed from: a */
    public final AtomicReference<LinkedQueueNode<E>> f22280a = new AtomicReference<>();

    /* renamed from: b */
    public final AtomicReference<LinkedQueueNode<E>> f22281b = new AtomicReference<>();

    /* renamed from: a */
    public final LinkedQueueNode<E> m23684a() {
        return this.f22281b.get();
    }

    /* renamed from: c */
    public final LinkedQueueNode<E> m23685c() {
        return this.f22280a.get();
    }

    /* renamed from: d */
    public final LinkedQueueNode<E> m23686d() {
        return this.f22281b.get();
    }

    /* renamed from: e */
    public final LinkedQueueNode<E> m23687e() {
        return this.f22280a.get();
    }

    /* renamed from: f */
    public final void m23688f(LinkedQueueNode<E> linkedQueueNode) {
        this.f22281b.lazySet(linkedQueueNode);
    }

    /* renamed from: h */
    public final void m23689h(LinkedQueueNode<E> linkedQueueNode) {
        this.f22280a.lazySet(linkedQueueNode);
    }

    /* renamed from: i */
    public final LinkedQueueNode<E> m23690i(LinkedQueueNode<E> linkedQueueNode) {
        return this.f22280a.getAndSet(linkedQueueNode);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (m23686d() == m23687e()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM23686d = m23686d();
        LinkedQueueNode<E> linkedQueueNodeM23687e = m23687e();
        int i9 = 0;
        while (linkedQueueNodeM23686d != linkedQueueNodeM23687e && i9 < Integer.MAX_VALUE) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM23686d.lvNext();
            } while (linkedQueueNodeLvNext == null);
            i9++;
            linkedQueueNodeM23686d = linkedQueueNodeLvNext;
        }
        return i9;
    }
}
