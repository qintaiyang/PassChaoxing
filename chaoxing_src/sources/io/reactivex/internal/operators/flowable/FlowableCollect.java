package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39427b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableCollect<T, U> extends AbstractC34488a<T, U> {

    /* renamed from: b */
    public final Callable<? extends U> f130085b;

    /* renamed from: c */
    public final InterfaceC39427b<? super U, ? super T> f130086c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CollectSubscriber<T, U> extends DeferredScalarSubscription<U> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = -3589550218733891694L;
        final InterfaceC39427b<? super U, ? super T> collector;
        boolean done;

        /* renamed from: u */
        final U f130087u;
        Subscription upstream;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            complete(this.f130087u);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                this.downstream.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            try {
                this.collector.accept(this.f130087u, t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public CollectSubscriber(Subscriber<? super U> subscriber, U u11, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
            super(subscriber);
            this.collector = interfaceC39427b;
            this.f130087u = u11;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super U> subscriber) {
        try {
            this.f130373a.subscribe((InterfaceC34831o) new CollectSubscriber(subscriber, C34394a.m138170g(this.f130085b.call(), "The initial value supplied is null"), this.f130086c));
        } catch (Throwable th2) {
            EmptySubscription.error(th2, subscriber);
        }
    }

    public FlowableCollect(AbstractC34821j<T> abstractC34821j, Callable<? extends U> callable, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
        super(abstractC34821j);
        this.f130085b = callable;
        this.f130086c = interfaceC39427b;
    }
}
