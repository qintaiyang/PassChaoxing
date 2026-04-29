package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34536s<T> extends AbstractC34488a<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.s$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public Subscriber<? super T> f130606a;

        /* renamed from: b */
        public Subscription f130607b;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription subscription = this.f130607b;
            this.f130607b = EmptyComponent.INSTANCE;
            this.f130606a = EmptyComponent.asSubscriber();
            subscription.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Subscriber<? super T> subscriber = this.f130606a;
            this.f130607b = EmptyComponent.INSTANCE;
            this.f130606a = EmptyComponent.asSubscriber();
            subscriber.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            Subscriber<? super T> subscriber = this.f130606a;
            this.f130607b = EmptyComponent.INSTANCE;
            this.f130606a = EmptyComponent.asSubscriber();
            subscriber.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f130606a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130607b, subscription)) {
                this.f130607b = subscription;
                this.f130606a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130607b.request(j11);
        }

        public a(Subscriber<? super T> subscriber) {
            this.f130606a = subscriber;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber));
    }

    public C34536s(AbstractC34821j<T> abstractC34821j) {
        super(abstractC34821j);
    }
}
