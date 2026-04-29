package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34504f0<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final Future<? extends T> f130437a;

    /* renamed from: b */
    public final long f130438b;

    /* renamed from: c */
    public final TimeUnit f130439c;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(subscriber);
        subscriber.onSubscribe(deferredScalarSubscription);
        try {
            TimeUnit timeUnit = this.f130439c;
            T t11 = timeUnit != null ? this.f130437a.get(this.f130438b, timeUnit) : this.f130437a.get();
            if (t11 == null) {
                subscriber.onError(new NullPointerException("The future returned null"));
            } else {
                deferredScalarSubscription.complete(t11);
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            if (deferredScalarSubscription.isCancelled()) {
                return;
            }
            subscriber.onError(th2);
        }
    }

    public C34504f0(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        this.f130437a = future;
        this.f130438b = j11;
        this.f130439c = timeUnit;
    }
}
