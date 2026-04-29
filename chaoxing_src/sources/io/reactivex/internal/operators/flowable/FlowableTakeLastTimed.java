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
public final class FlowableTakeLastTimed<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final long f130317b;

    /* renamed from: c */
    public final long f130318c;

    /* renamed from: d */
    public final TimeUnit f130319d;

    /* renamed from: e */
    public final AbstractC34354h0 f130320e;

    /* renamed from: f */
    public final int f130321f;

    /* renamed from: g */
    public final boolean f130322g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TakeLastTimedSubscriber<T> extends AtomicInteger implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = -5677354903406201275L;
        volatile boolean cancelled;
        final long count;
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

        public boolean checkTerminated(boolean z11, Subscriber<? super T> subscriber, boolean z12) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (z12) {
                if (!z11) {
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
            if (!z11) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            trim(this.scheduler.mo137965e(this.unit), this.queue);
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.delayError) {
                trim(this.scheduler.mo137965e(this.unit), this.queue);
            }
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            C34772a<Object> c34772a = this.queue;
            long jMo137965e = this.scheduler.mo137965e(this.unit);
            c34772a.offer(Long.valueOf(jMo137965e), t11);
            trim(jMo137965e, c34772a);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public void trim(long j11, C34772a<Object> c34772a) {
            long j12 = this.time;
            long j13 = this.count;
            boolean z11 = j13 == Long.MAX_VALUE;
            while (!c34772a.isEmpty()) {
                if (((Long) c34772a.peek()).longValue() >= j11 - j12 && (z11 || (c34772a.m138406m() >> 1) <= j13)) {
                    return;
                }
                c34772a.poll();
                c34772a.poll();
            }
        }

        public TakeLastTimedSubscriber(Subscriber<? super T> subscriber, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, boolean z11) {
            this.downstream = subscriber;
            this.count = j11;
            this.time = j12;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
            this.queue = new C34772a<>(i11);
            this.delayError = z11;
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.downstream;
                C34772a<Object> c34772a = this.queue;
                boolean z12 = this.delayError;
                int iAddAndGet = 1;
                do {
                    if (this.done) {
                        if (!checkTerminated(c34772a.isEmpty(), subscriber, z12)) {
                            long j11 = this.requested.get();
                            long j12 = 0;
                            while (true) {
                                if (c34772a.peek() == null) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (!checkTerminated(z11, subscriber, z12)) {
                                    if (j11 == j12) {
                                        if (j12 != 0) {
                                            C34806b.m138458e(this.requested, j12);
                                        }
                                    } else {
                                        c34772a.poll();
                                        subscriber.onNext(c34772a.poll());
                                        j12++;
                                    }
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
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
        this.f130373a.subscribe((InterfaceC34831o) new TakeLastTimedSubscriber(subscriber, this.f130317b, this.f130318c, this.f130319d, this.f130320e, this.f130321f, this.f130322g));
    }

    public FlowableTakeLastTimed(AbstractC34821j<T> abstractC34821j, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, boolean z11) {
        super(abstractC34821j);
        this.f130317b = j11;
        this.f130318c = j12;
        this.f130319d = timeUnit;
        this.f130320e = abstractC34354h0;
        this.f130321f = i11;
        this.f130322g = z11;
    }
}
