package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableSkipLastTimed<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final long f130303b;

    /* renamed from: c */
    public final TimeUnit f130304c;

    /* renamed from: d */
    public final AbstractC34354h0 f130305d;

    /* renamed from: e */
    public final int f130306e;

    /* renamed from: f */
    public final boolean f130307f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SkipLastTimedSubscriber<T> extends AtomicInteger implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = -5677354903406201275L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final Subscriber<? super T> downstream;
        Throwable error;
        final C34772a<Object> queue;
        final AtomicLong requested = new AtomicLong();
        final AbstractC34354h0 scheduler;
        final long time;
        final TimeUnit unit;
        Subscription upstream;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public boolean checkTerminated(boolean z11, boolean z12, Subscriber<? super T> subscriber, boolean z13) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (!z11) {
                return false;
            }
            if (z13) {
                if (!z12) {
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    subscriber.onError(th2);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                this.queue.clear();
                subscriber.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        public void drain() {
            long j11;
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super T> subscriber = this.downstream;
            C34772a<Object> c34772a = this.queue;
            boolean z11 = this.delayError;
            TimeUnit timeUnit = this.unit;
            AbstractC34354h0 abstractC34354h0 = this.scheduler;
            long j12 = this.time;
            int iAddAndGet = 1;
            do {
                long j13 = this.requested.get();
                long j14 = 0;
                while (true) {
                    if (j14 == j13) {
                        j11 = 0;
                        break;
                    }
                    boolean z12 = this.done;
                    Long l11 = (Long) c34772a.peek();
                    boolean z13 = l11 == null;
                    boolean z14 = (z13 || l11.longValue() <= abstractC34354h0.mo137965e(timeUnit) - j12) ? z13 : true;
                    j11 = 0;
                    if (checkTerminated(z12, z14, subscriber, z11)) {
                        return;
                    }
                    if (z14) {
                        break;
                    }
                    c34772a.poll();
                    subscriber.onNext(c34772a.poll());
                    j14++;
                }
                if (j14 != j11) {
                    C34806b.m138458e(this.requested, j14);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.queue.offer(Long.valueOf(this.scheduler.mo137965e(this.unit)), t11);
            drain();
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public SkipLastTimedSubscriber(Subscriber<? super T> subscriber, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, boolean z11) {
            this.downstream = subscriber;
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
            this.queue = new C34772a<>(i11);
            this.delayError = z11;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                drain();
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new SkipLastTimedSubscriber(subscriber, this.f130303b, this.f130304c, this.f130305d, this.f130306e, this.f130307f));
    }

    public FlowableSkipLastTimed(AbstractC34821j<T> abstractC34821j, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, boolean z11) {
        super(abstractC34821j);
        this.f130303b = j11;
        this.f130304c = timeUnit;
        this.f130305d = abstractC34354h0;
        this.f130306e = i11;
        this.f130307f = z11;
    }
}
