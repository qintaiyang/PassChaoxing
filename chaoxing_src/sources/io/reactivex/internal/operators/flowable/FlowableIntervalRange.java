package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.C34791l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableIntervalRange extends AbstractC34821j<Long> {

    /* renamed from: a */
    public final AbstractC34354h0 f130182a;

    /* renamed from: b */
    public final long f130183b;

    /* renamed from: c */
    public final long f130184c;

    /* renamed from: d */
    public final long f130185d;

    /* renamed from: e */
    public final long f130186e;

    /* renamed from: f */
    public final TimeUnit f130187f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class IntervalRangeSubscriber extends AtomicLong implements Subscription, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        long count;
        final Subscriber<? super Long> downstream;
        final long end;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicReference<InterfaceC34340b> resource = new AtomicReference<>();

        public IntervalRangeSubscriber(Subscriber<? super Long> subscriber, long j11, long j12) {
            this.downstream = subscriber;
            this.count = j11;
            this.end = j12;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.dispose(this.resource);
        }

        public void setResource(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.resource, interfaceC34340b);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this, j11);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC34340b interfaceC34340b = this.resource.get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper) {
                long j11 = get();
                if (j11 != 0) {
                    long j12 = this.count;
                    this.downstream.onNext(Long.valueOf(j12));
                    if (j12 == this.end) {
                        if (this.resource.get() != disposableHelper) {
                            this.downstream.onComplete();
                        }
                        DisposableHelper.dispose(this.resource);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    this.count = j12 + 1;
                    if (j11 != Long.MAX_VALUE) {
                        decrementAndGet();
                    }
                } else {
                    this.downstream.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
                    DisposableHelper.dispose(this.resource);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super Long> subscriber) {
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(subscriber, this.f130183b, this.f130184c);
        subscriber.onSubscribe(intervalRangeSubscriber);
        AbstractC34354h0 abstractC34354h0 = this.f130182a;
        if (!(abstractC34354h0 instanceof C34791l)) {
            intervalRangeSubscriber.setResource(abstractC34354h0.mo137968h(intervalRangeSubscriber, this.f130185d, this.f130186e, this.f130187f));
            return;
        }
        AbstractC34354h0.c cVarMo137964d = abstractC34354h0.mo137964d();
        intervalRangeSubscriber.setResource(cVarMo137964d);
        cVarMo137964d.schedulePeriodically(intervalRangeSubscriber, this.f130185d, this.f130186e, this.f130187f);
    }

    public FlowableIntervalRange(long j11, long j12, long j13, long j14, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f130185d = j13;
        this.f130186e = j14;
        this.f130187f = timeUnit;
        this.f130182a = abstractC34354h0;
        this.f130183b = j11;
        this.f130184c = j12;
    }
}
