package p336rx.internal.util.atomic;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7121c<E> extends AbstractC7120b<E> {
    @Override // java.util.Queue
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e10);
        m23690i(linkedQueueNode).soNext(linkedQueueNode);
        return true;
    }

    public C7121c() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        m23688f(linkedQueueNode);
        m23690i(linkedQueueNode);
    }

    @Override // java.util.Queue
    public E peek() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM23684a = m23684a();
        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNodeM23684a.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            return linkedQueueNodeLvNext2.lpValue();
        }
        if (linkedQueueNodeM23684a != m23687e()) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM23684a.lvNext();
            } while (linkedQueueNodeLvNext == null);
            return linkedQueueNodeLvNext.lpValue();
        }
        return null;
    }

    @Override // java.util.Queue
    public E poll() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM23684a = m23684a();
        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNodeM23684a.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            E andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
            m23688f(linkedQueueNodeLvNext2);
            return andNullValue;
        }
        if (linkedQueueNodeM23684a != m23687e()) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM23684a.lvNext();
            } while (linkedQueueNodeLvNext == null);
            E andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
            m23688f(linkedQueueNodeLvNext);
            return andNullValue2;
        }
        return null;
    }
}
