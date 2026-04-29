package p336rx.internal.producers;

import d90.C5747g0;
import d90.C5761n0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.internal.operators.C6946a;
import p336rx.internal.util.atomic.C7124f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class QueuedValueProducer<T> extends AtomicLong implements InterfaceC6888g {
    static final Object NULL_SENTINEL = new Object();
    private static final long serialVersionUID = 7277121710709137047L;
    final AbstractC7140l<? super T> child;
    final Queue<Object> queue;
    final AtomicInteger wip;

    public QueuedValueProducer(AbstractC7140l<? super T> abstractC7140l) {
        this(abstractC7140l, C5761n0.m19315f() ? new C5747g0() : new C7124f());
    }

    public boolean offer(T t9) {
        if (t9 == null) {
            if (!this.queue.offer(NULL_SENTINEL)) {
                return false;
            }
        } else if (!this.queue.offer(t9)) {
            return false;
        }
        drain();
        return true;
    }

    public QueuedValueProducer(AbstractC7140l<? super T> abstractC7140l, Queue<Object> queue) {
        this.child = abstractC7140l;
        this.queue = queue;
        this.wip = new AtomicInteger();
    }

    private void drain() {
        Object objPoll;
        if (this.wip.getAndIncrement() == 0) {
            AbstractC7140l<? super T> abstractC7140l = this.child;
            Queue<Object> queue = this.queue;
            while (!abstractC7140l.isUnsubscribed()) {
                this.wip.lazySet(1);
                long j9 = get();
                long j10 = 0;
                while (j9 != 0 && (objPoll = queue.poll()) != null) {
                    try {
                        if (objPoll == NULL_SENTINEL) {
                            abstractC7140l.onNext(null);
                        } else {
                            abstractC7140l.onNext(objPoll);
                        }
                        if (abstractC7140l.isUnsubscribed()) {
                            return;
                        }
                        j9--;
                        j10++;
                    } catch (Throwable th) {
                        if (objPoll == NULL_SENTINEL) {
                            objPoll = null;
                        }
                        C6847a.m22958g(th, abstractC7140l, objPoll);
                        return;
                    }
                }
                if (j10 != 0 && get() != Long.MAX_VALUE) {
                    addAndGet(-j10);
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // p336rx.InterfaceC6888g
    public void request(long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j9 > 0) {
            C6946a.m23293b(this, j9);
            drain();
        }
    }
}
