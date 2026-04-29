package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.processors.AbstractC34858a;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.C34875e;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableRetryWhen<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super AbstractC34821j<Throwable>, ? extends Publisher<?>> f130277b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RetryWhenSubscriber<T> extends FlowableRepeatWhen.WhenSourceSubscriber<T, Throwable> {
        private static final long serialVersionUID = -2680129890138081029L;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.receiver.cancel();
            this.downstream.onComplete();
        }

        public RetryWhenSubscriber(Subscriber<? super T> subscriber, AbstractC34858a<Throwable> abstractC34858a, Subscription subscription) {
            super(subscriber, abstractC34858a, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            again(th2);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        C34875e c34875e = new C34875e(subscriber);
        AbstractC34858a<T> abstractC34858aM138661k = UnicastProcessor.m138652n(8).m138661k();
        try {
            Publisher publisher = (Publisher) C34394a.m138170g(this.f130277b.apply(abstractC34858aM138661k), "handler returned a null Publisher");
            FlowableRepeatWhen.WhenReceiver whenReceiver = new FlowableRepeatWhen.WhenReceiver(this.f130373a);
            RetryWhenSubscriber retryWhenSubscriber = new RetryWhenSubscriber(c34875e, abstractC34858aM138661k, whenReceiver);
            whenReceiver.subscriber = retryWhenSubscriber;
            subscriber.onSubscribe(retryWhenSubscriber);
            publisher.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptySubscription.error(th2, subscriber);
        }
    }

    public FlowableRetryWhen(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super AbstractC34821j<Throwable>, ? extends Publisher<?>> interfaceC39440o) {
        super(abstractC34821j);
        this.f130277b = interfaceC39440o;
    }
}
