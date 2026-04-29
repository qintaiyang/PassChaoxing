package d90;

import androidx.test.espresso.core.internal.deps.guava.util.concurrent.C2264a;
import p933rx.internal.util.InterfaceC39920m;
import p933rx.internal.util.atomic.LinkedQueueNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C32497o<E> extends AbstractC32469a<E> {
    /* renamed from: i */
    public LinkedQueueNode<E> m132334i(LinkedQueueNode<E> linkedQueueNode) {
        while (true) {
            LinkedQueueNode<E> linkedQueueNode2 = this.f125641q;
            LinkedQueueNode<E> linkedQueueNode3 = linkedQueueNode;
            if (C2264a.m2185a(C32496n0.f125761a, this, AbstractC32477e.f125640r, linkedQueueNode2, linkedQueueNode3)) {
                return linkedQueueNode2;
            }
            linkedQueueNode = linkedQueueNode3;
        }
    }

    @Override // java.util.Queue
    public boolean offer(E e11) {
        if (e11 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e11);
        m132334i(linkedQueueNode).soNext(linkedQueueNode);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNode = this.f125575I;
        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNode.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            return linkedQueueNodeLvNext2.lpValue();
        }
        if (linkedQueueNode == m132292c()) {
            return null;
        }
        do {
            linkedQueueNodeLvNext = linkedQueueNode.lvNext();
        } while (linkedQueueNodeLvNext == null);
        return linkedQueueNodeLvNext.lpValue();
    }

    public C32497o() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        this.f125575I = linkedQueueNode;
        m132334i(linkedQueueNode);
    }

    @Override // java.util.Queue
    public E poll() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM132288e = m132288e();
        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNodeM132288e.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            E andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
            m132290h(linkedQueueNodeLvNext2);
            return andNullValue;
        }
        if (linkedQueueNodeM132288e != m132292c()) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM132288e.lvNext();
            } while (linkedQueueNodeLvNext == null);
            E andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
            this.f125575I = linkedQueueNodeLvNext;
            return andNullValue2;
        }
        return null;
    }
}
