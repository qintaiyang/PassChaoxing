package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.subscribers.C34875e;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableSampleTimed<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final long f130282b;

    /* renamed from: c */
    public final TimeUnit f130283c;

    /* renamed from: d */
    public final AbstractC34354h0 f130284d;

    /* renamed from: e */
    public final boolean f130285e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SampleTimedEmitLast<T> extends SampleTimedSubscriber<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        final AtomicInteger wip;

        @Override // java.lang.Runnable
        public void run() {
            if (this.wip.incrementAndGet() == 2) {
                emit();
                if (this.wip.decrementAndGet() == 0) {
                    this.downstream.onComplete();
                }
            }
        }

        public SampleTimedEmitLast(Subscriber<? super T> subscriber, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            super(subscriber, j11, timeUnit, abstractC34354h0);
            this.wip = new AtomicInteger(1);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        public void complete() {
            emit();
            if (this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SampleTimedNoLast<T> extends SampleTimedSubscriber<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        public void complete() {
            this.downstream.onComplete();
        }

        public SampleTimedNoLast(Subscriber<? super T> subscriber, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            super(subscriber, j11, timeUnit, abstractC34354h0);
        }

        @Override // java.lang.Runnable
        public void run() {
            emit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class SampleTimedSubscriber<T> extends AtomicReference<T> implements InterfaceC34831o<T>, Subscription, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        final Subscriber<? super T> downstream;
        final long period;
        final AbstractC34354h0 scheduler;
        final TimeUnit unit;
        Subscription upstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicLong requested = new AtomicLong();
        final SequentialDisposable timer = new SequentialDisposable();

        public abstract void complete();

        public void emit() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.requested.get() != 0) {
                    this.downstream.onNext(andSet);
                    C34806b.m138458e(this.requested, 1L);
                } else {
                    cancel();
                    this.downstream.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        public SampleTimedSubscriber(Subscriber<? super T> subscriber, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.downstream = subscriber;
            this.period = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        public void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                SequentialDisposable sequentialDisposable = this.timer;
                AbstractC34354h0 abstractC34354h0 = this.scheduler;
                long j11 = this.period;
                sequentialDisposable.replace(abstractC34354h0.mo137968h(this, j11, j11, this.unit));
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            cancelTimer();
            this.upstream.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            cancelTimer();
            complete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            cancelTimer();
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            lazySet(t11);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        C34875e c34875e = new C34875e(subscriber);
        if (this.f130285e) {
            this.f130373a.subscribe((InterfaceC34831o) new SampleTimedEmitLast(c34875e, this.f130282b, this.f130283c, this.f130284d));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new SampleTimedNoLast(c34875e, this.f130282b, this.f130283c, this.f130284d));
        }
    }

    public FlowableSampleTimed(AbstractC34821j<T> abstractC34821j, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        super(abstractC34821j);
        this.f130282b = j11;
        this.f130283c = timeUnit;
        this.f130284d = abstractC34354h0;
        this.f130285e = z11;
    }
}
