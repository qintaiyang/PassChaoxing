package p933rx.internal.util.atomic;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39903b<E> extends AbstractQueue<E> {

    /* renamed from: a */
    public final AtomicReference<LinkedQueueNode<E>> f145504a = new AtomicReference<>();

    /* renamed from: b */
    public final AtomicReference<LinkedQueueNode<E>> f145505b = new AtomicReference<>();

    /* renamed from: a */
    public final LinkedQueueNode<E> m162130a() {
        return this.f145505b.get();
    }

    /* renamed from: c */
    public final LinkedQueueNode<E> m162131c() {
        return this.f145504a.get();
    }

    /* renamed from: d */
    public final LinkedQueueNode<E> m162132d() {
        return this.f145505b.get();
    }

    /* renamed from: e */
    public final LinkedQueueNode<E> m162133e() {
        return this.f145504a.get();
    }

    /* renamed from: f */
    public final void m162134f(LinkedQueueNode<E> linkedQueueNode) {
        this.f145505b.lazySet(linkedQueueNode);
    }

    /* renamed from: h */
    public final void m162135h(LinkedQueueNode<E> linkedQueueNode) {
        this.f145504a.lazySet(linkedQueueNode);
    }

    /* renamed from: i */
    public final LinkedQueueNode<E> m162136i(LinkedQueueNode<E> linkedQueueNode) {
        return this.f145504a.getAndSet(linkedQueueNode);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (m162132d() == m162133e()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM162132d = m162132d();
        LinkedQueueNode<E> linkedQueueNodeM162133e = m162133e();
        int i11 = 0;
        while (linkedQueueNodeM162132d != linkedQueueNodeM162133e && i11 < Integer.MAX_VALUE) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM162132d.lvNext();
            } while (linkedQueueNodeLvNext == null);
            i11++;
            linkedQueueNodeM162132d = linkedQueueNodeLvNext;
        }
        return i11;
    }
}
