package p336rx.internal.util.atomic;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7124f<E> extends AbstractC7120b<E> {
    @Override // java.util.Queue
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e10);
        m23685c().soNext(linkedQueueNode);
        m23689h(linkedQueueNode);
        return true;
    }

    public C7124f() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        m23689h(linkedQueueNode);
        m23688f(linkedQueueNode);
        linkedQueueNode.soNext(null);
    }

    @Override // java.util.Queue
    public E peek() {
        LinkedQueueNode<E> linkedQueueNodeLvNext = m23684a().lvNext();
        if (linkedQueueNodeLvNext != null) {
            return linkedQueueNodeLvNext.lpValue();
        }
        return null;
    }

    @Override // java.util.Queue
    public E poll() {
        LinkedQueueNode<E> linkedQueueNodeLvNext = m23684a().lvNext();
        if (linkedQueueNodeLvNext != null) {
            E andNullValue = linkedQueueNodeLvNext.getAndNullValue();
            m23688f(linkedQueueNodeLvNext);
            return andNullValue;
        }
        return null;
    }
}
