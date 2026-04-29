package io.reactivex.internal.queue;

import io.reactivex.internal.util.C34816l;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p40.InterfaceC38910f;
import t40.InterfaceC40190n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements InterfaceC40190n<E> {
    private static final Integer MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;
    final AtomicLong consumerIndex;
    final int lookAheadStep;
    final int mask;
    final AtomicLong producerIndex;
    long producerLookAhead;

    public int calcElementOffset(long j11, int i11) {
        return ((int) j11) & i11;
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(E e11) {
        if (e11 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i11 = this.mask;
        long j11 = this.producerIndex.get();
        int iCalcElementOffset = calcElementOffset(j11, i11);
        if (j11 >= this.producerLookAhead) {
            long j12 = this.lookAheadStep + j11;
            if (lvElement(calcElementOffset(j12, i11)) == null) {
                this.producerLookAhead = j12;
            } else if (lvElement(iCalcElementOffset) != null) {
                return false;
            }
        }
        soElement(iCalcElementOffset, e11);
        soProducerIndex(j11 + 1);
        return true;
    }

    public int calcElementOffset(long j11) {
        return this.mask & ((int) j11);
    }

    @Override // t40.InterfaceC40191o
    public boolean isEmpty() {
        return this.producerIndex.get() == this.consumerIndex.get();
    }

    @Override // t40.InterfaceC40190n, t40.InterfaceC40191o
    @InterfaceC38910f
    public E poll() {
        long j11 = this.consumerIndex.get();
        int iCalcElementOffset = calcElementOffset(j11);
        E eLvElement = lvElement(iCalcElementOffset);
        if (eLvElement == null) {
            return null;
        }
        soConsumerIndex(j11 + 1);
        soElement(iCalcElementOffset, null);
        return eLvElement;
    }

    public void soConsumerIndex(long j11) {
        this.consumerIndex.lazySet(j11);
    }

    public void soProducerIndex(long j11) {
        this.producerIndex.lazySet(j11);
    }

    public SpscArrayQueue(int i11) {
        super(C34816l.m138488b(i11));
        this.mask = length() - 1;
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
        this.lookAheadStep = Math.min(i11 / 4, MAX_LOOK_AHEAD_STEP.intValue());
    }

    @Override // t40.InterfaceC40191o
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public E lvElement(int i11) {
        return get(i11);
    }

    public void soElement(int i11, E e11) {
        lazySet(i11, e11);
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(E e11, E e12) {
        return offer(e11) && offer(e12);
    }
}
