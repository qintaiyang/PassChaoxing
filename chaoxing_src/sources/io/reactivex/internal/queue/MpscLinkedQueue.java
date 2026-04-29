package io.reactivex.internal.queue;

import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38910f;
import t40.InterfaceC40190n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MpscLinkedQueue<T> implements InterfaceC40190n<T> {

    /* renamed from: a */
    public final AtomicReference<LinkedQueueNode<T>> f131900a = new AtomicReference<>();

    /* renamed from: b */
    public final AtomicReference<LinkedQueueNode<T>> f131901b = new AtomicReference<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
        private static final long serialVersionUID = 2404266111789071508L;
        private E value;

        public LinkedQueueNode() {
        }

        public LinkedQueueNode(E e11) {
            spValue(e11);
        }

        public E lpValue() {
            return this.value;
        }

        public void spValue(E e11) {
            this.value = e11;
        }

        public E getAndNullValue() {
            E eLpValue = lpValue();
            spValue(null);
            return eLpValue;
        }

        public LinkedQueueNode<E> lvNext() {
            return get();
        }

        public void soNext(LinkedQueueNode<E> linkedQueueNode) {
            lazySet(linkedQueueNode);
        }
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(T t11) {
        if (t11 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>(t11);
        m138390e(linkedQueueNode).soNext(linkedQueueNode);
        return true;
    }

    /* renamed from: a */
    public LinkedQueueNode<T> m138386a() {
        return this.f131901b.get();
    }

    /* renamed from: b */
    public LinkedQueueNode<T> m138387b() {
        return this.f131901b.get();
    }

    /* renamed from: c */
    public LinkedQueueNode<T> m138388c() {
        return this.f131900a.get();
    }

    /* renamed from: d */
    public void m138389d(LinkedQueueNode<T> linkedQueueNode) {
        this.f131901b.lazySet(linkedQueueNode);
    }

    /* renamed from: e */
    public LinkedQueueNode<T> m138390e(LinkedQueueNode<T> linkedQueueNode) {
        return this.f131900a.getAndSet(linkedQueueNode);
    }

    public MpscLinkedQueue() {
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>();
        m138389d(linkedQueueNode);
        m138390e(linkedQueueNode);
    }

    @Override // t40.InterfaceC40191o
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // t40.InterfaceC40191o
    public boolean isEmpty() {
        if (m138387b() == m138388c()) {
            return true;
        }
        return false;
    }

    @Override // t40.InterfaceC40190n, t40.InterfaceC40191o
    @InterfaceC38910f
    public T poll() {
        LinkedQueueNode<T> linkedQueueNodeLvNext;
        LinkedQueueNode<T> linkedQueueNodeM138386a = m138386a();
        LinkedQueueNode<T> linkedQueueNodeLvNext2 = linkedQueueNodeM138386a.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            T andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
            m138389d(linkedQueueNodeLvNext2);
            return andNullValue;
        }
        if (linkedQueueNodeM138386a != m138388c()) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM138386a.lvNext();
            } while (linkedQueueNodeLvNext == null);
            T andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
            m138389d(linkedQueueNodeLvNext);
            return andNullValue2;
        }
        return null;
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(T t11, T t12) {
        offer(t11);
        offer(t12);
        return true;
    }
}
