package p933rx.internal.producers;

import d90.C32482g0;
import d90.C32496n0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.internal.operators.C39729a;
import p933rx.internal.util.atomic.C39907f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class QueuedValueProducer<T> extends AtomicLong implements InterfaceC39671g {
    static final Object NULL_SENTINEL = new Object();
    private static final long serialVersionUID = 7277121710709137047L;
    final AbstractC39923l<? super T> child;
    final Queue<Object> queue;
    final AtomicInteger wip;

    public QueuedValueProducer(AbstractC39923l<? super T> abstractC39923l) {
        this(abstractC39923l, C32496n0.m132333f() ? new C32482g0() : new C39907f());
    }

    public boolean offer(T t11) {
        if (t11 == null) {
            if (!this.queue.offer(NULL_SENTINEL)) {
                return false;
            }
        } else if (!this.queue.offer(t11)) {
            return false;
        }
        drain();
        return true;
    }

    public QueuedValueProducer(AbstractC39923l<? super T> abstractC39923l, Queue<Object> queue) {
        this.child = abstractC39923l;
        this.queue = queue;
        this.wip = new AtomicInteger();
    }

    private void drain() {
        Object objPoll;
        if (this.wip.getAndIncrement() == 0) {
            AbstractC39923l<? super T> abstractC39923l = this.child;
            Queue<Object> queue = this.queue;
            while (!abstractC39923l.isUnsubscribed()) {
                this.wip.lazySet(1);
                long j11 = get();
                long j12 = 0;
                while (j11 != 0 && (objPoll = queue.poll()) != null) {
                    try {
                        if (objPoll == NULL_SENTINEL) {
                            abstractC39923l.onNext(null);
                        } else {
                            abstractC39923l.onNext(objPoll);
                        }
                        if (abstractC39923l.isUnsubscribed()) {
                            return;
                        }
                        j11--;
                        j12++;
                    } catch (Throwable th2) {
                        if (objPoll == NULL_SENTINEL) {
                            objPoll = null;
                        }
                        C39630a.m161404g(th2, abstractC39923l, objPoll);
                        return;
                    }
                }
                if (j12 != 0 && get() != Long.MAX_VALUE) {
                    addAndGet(-j12);
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // p933rx.InterfaceC39671g
    public void request(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j11 > 0) {
            C39729a.m161739b(this, j11);
            drain();
        }
    }
}
