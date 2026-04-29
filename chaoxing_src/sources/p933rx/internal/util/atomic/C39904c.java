package p933rx.internal.util.atomic;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39904c<E> extends AbstractC39903b<E> {
    @Override // java.util.Queue
    public boolean offer(E e11) {
        if (e11 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e11);
        m162136i(linkedQueueNode).soNext(linkedQueueNode);
        return true;
    }

    public C39904c() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        m162134f(linkedQueueNode);
        m162136i(linkedQueueNode);
    }

    @Override // java.util.Queue
    public E peek() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM162130a = m162130a();
        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNodeM162130a.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            return linkedQueueNodeLvNext2.lpValue();
        }
        if (linkedQueueNodeM162130a != m162133e()) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM162130a.lvNext();
            } while (linkedQueueNodeLvNext == null);
            return linkedQueueNodeLvNext.lpValue();
        }
        return null;
    }

    @Override // java.util.Queue
    public E poll() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM162130a = m162130a();
        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNodeM162130a.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            E andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
            m162134f(linkedQueueNodeLvNext2);
            return andNullValue;
        }
        if (linkedQueueNodeM162130a != m162133e()) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM162130a.lvNext();
            } while (linkedQueueNodeLvNext == null);
            E andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
            m162134f(linkedQueueNodeLvNext);
            return andNullValue2;
        }
        return null;
    }
}
