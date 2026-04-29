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
public final class FlowableInterval extends AbstractC34821j<Long> {

    /* renamed from: a */
    public final AbstractC34354h0 f130178a;

    /* renamed from: b */
    public final long f130179b;

    /* renamed from: c */
    public final long f130180c;

    /* renamed from: d */
    public final TimeUnit f130181d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class IntervalSubscriber extends AtomicLong implements Subscription, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        long count;
        final Subscriber<? super Long> downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicReference<InterfaceC34340b> resource = new AtomicReference<>();

        public IntervalSubscriber(Subscriber<? super Long> subscriber) {
            this.downstream = subscriber;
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
            if (this.resource.get() != DisposableHelper.DISPOSED) {
                if (get() != 0) {
                    Subscriber<? super Long> subscriber = this.downstream;
                    long j11 = this.count;
                    this.count = j11 + 1;
                    subscriber.onNext(Long.valueOf(j11));
                    C34806b.m138458e(this, 1L);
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
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(subscriber);
        subscriber.onSubscribe(intervalSubscriber);
        AbstractC34354h0 abstractC34354h0 = this.f130178a;
        if (!(abstractC34354h0 instanceof C34791l)) {
            intervalSubscriber.setResource(abstractC34354h0.mo137968h(intervalSubscriber, this.f130179b, this.f130180c, this.f130181d));
            return;
        }
        AbstractC34354h0.c cVarMo137964d = abstractC34354h0.mo137964d();
        intervalSubscriber.setResource(cVarMo137964d);
        cVarMo137964d.schedulePeriodically(intervalSubscriber, this.f130179b, this.f130180c, this.f130181d);
    }

    public FlowableInterval(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f130179b = j11;
        this.f130180c = j12;
        this.f130181d = timeUnit;
        this.f130178a = abstractC34354h0;
    }
}
