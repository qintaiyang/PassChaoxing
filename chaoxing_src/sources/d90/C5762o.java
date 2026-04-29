package d90;

import androidx.test.espresso.core.internal.deps.guava.util.concurrent.C2069a;
import p336rx.internal.util.InterfaceC7137m;
import p336rx.internal.util.atomic.LinkedQueueNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5762o<E> extends AbstractC5734a<E> {
    /* renamed from: i */
    public LinkedQueueNode<E> m19316i(LinkedQueueNode<E> linkedQueueNode) {
        while (true) {
            LinkedQueueNode<E> linkedQueueNode2 = this.f17866q;
            LinkedQueueNode<E> linkedQueueNode3 = linkedQueueNode;
            if (C2069a.m1249a(C5761n0.f17986a, this, AbstractC5742e.f17865r, linkedQueueNode2, linkedQueueNode3)) {
                return linkedQueueNode2;
            }
            linkedQueueNode = linkedQueueNode3;
        }
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e10);
        m19316i(linkedQueueNode).soNext(linkedQueueNode);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNode = this.f17800I;
        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNode.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            return linkedQueueNodeLvNext2.lpValue();
        }
        if (linkedQueueNode == m19274c()) {
            return null;
        }
        do {
            linkedQueueNodeLvNext = linkedQueueNode.lvNext();
        } while (linkedQueueNodeLvNext == null);
        return linkedQueueNodeLvNext.lpValue();
    }

    public C5762o() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        this.f17800I = linkedQueueNode;
        m19316i(linkedQueueNode);
    }

    @Override // java.util.Queue
    public E poll() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM19270e = m19270e();
        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNodeM19270e.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            E andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
            m19272h(linkedQueueNodeLvNext2);
            return andNullValue;
        }
        if (linkedQueueNodeM19270e != m19274c()) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM19270e.lvNext();
            } while (linkedQueueNodeLvNext == null);
            E andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
            this.f17800I = linkedQueueNodeLvNext;
            return andNullValue2;
        }
        return null;
    }
}
