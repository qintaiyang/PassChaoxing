package p933rx.internal.util.atomic;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39907f<E> extends AbstractC39903b<E> {
    @Override // java.util.Queue
    public boolean offer(E e11) {
        if (e11 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e11);
        m162131c().soNext(linkedQueueNode);
        m162135h(linkedQueueNode);
        return true;
    }

    public C39907f() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        m162135h(linkedQueueNode);
        m162134f(linkedQueueNode);
        linkedQueueNode.soNext(null);
    }

    @Override // java.util.Queue
    public E peek() {
        LinkedQueueNode<E> linkedQueueNodeLvNext = m162130a().lvNext();
        if (linkedQueueNodeLvNext != null) {
            return linkedQueueNodeLvNext.lpValue();
        }
        return null;
    }

    @Override // java.util.Queue
    public E poll() {
        LinkedQueueNode<E> linkedQueueNodeLvNext = m162130a().lvNext();
        if (linkedQueueNodeLvNext != null) {
            E andNullValue = linkedQueueNodeLvNext.getAndNullValue();
            m162134f(linkedQueueNodeLvNext);
            return andNullValue;
        }
        return null;
    }
}
