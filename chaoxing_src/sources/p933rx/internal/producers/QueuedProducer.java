package p933rx.internal.producers;

import d90.C32482g0;
import d90.C32496n0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.internal.operators.C39729a;
import p933rx.internal.util.atomic.C39907f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class QueuedProducer<T> extends AtomicLong implements InterfaceC39671g, InterfaceC39631f<T> {
    static final Object NULL_SENTINEL = new Object();
    private static final long serialVersionUID = 7277121710709137047L;
    final AbstractC39923l<? super T> child;
    volatile boolean done;
    Throwable error;
    final Queue<Object> queue;
    final AtomicInteger wip;

    public QueuedProducer(AbstractC39923l<? super T> abstractC39923l) {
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

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.done = true;
        drain();
    }

    public QueuedProducer(AbstractC39923l<? super T> abstractC39923l, Queue<Object> queue) {
        this.child = abstractC39923l;
        this.queue = queue;
        this.wip = new AtomicInteger();
    }

    private boolean checkTerminated(boolean z11, boolean z12) {
        if (this.child.isUnsubscribed()) {
            return true;
        }
        if (!z11) {
            return false;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            this.queue.clear();
            this.child.onError(th2);
            return true;
        }
        if (!z12) {
            return false;
        }
        this.child.onCompleted();
        return true;
    }

    private void drain() {
        if (this.wip.getAndIncrement() == 0) {
            AbstractC39923l<? super T> abstractC39923l = this.child;
            Queue<Object> queue = this.queue;
            while (!checkTerminated(this.done, queue.isEmpty())) {
                this.wip.lazySet(1);
                long j11 = get();
                long j12 = 0;
                while (j11 != 0) {
                    boolean z11 = this.done;
                    Object objPoll = queue.poll();
                    if (checkTerminated(z11, objPoll == null)) {
                        return;
                    }
                    if (objPoll == null) {
                        break;
                    }
                    try {
                        if (objPoll == NULL_SENTINEL) {
                            abstractC39923l.onNext(null);
                        } else {
                            abstractC39923l.onNext(objPoll);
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

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.error = th2;
        this.done = true;
        drain();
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

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        if (!offer(t11)) {
            onError(new MissingBackpressureException());
        }
    }
}
