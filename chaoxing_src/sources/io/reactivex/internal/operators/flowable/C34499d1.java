package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34499d1<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final Publisher<? extends T> f130418b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.d1$a */
    public static final class a<T> implements InterfaceC34831o<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f130419a;

        /* renamed from: b */
        public final Publisher<? extends T> f130420b;

        /* renamed from: d */
        public boolean f130422d = true;

        /* renamed from: c */
        public final SubscriptionArbiter f130421c = new SubscriptionArbiter(false);

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.f130422d) {
                this.f130419a.onComplete();
            } else {
                this.f130422d = false;
                this.f130420b.subscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130419a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130422d) {
                this.f130422d = false;
            }
            this.f130419a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.f130421c.setSubscription(subscription);
        }

        public a(Subscriber<? super T> subscriber, Publisher<? extends T> publisher) {
            this.f130419a = subscriber;
            this.f130420b = publisher;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        a aVar = new a(subscriber, this.f130418b);
        subscriber.onSubscribe(aVar.f130421c);
        this.f130373a.subscribe((InterfaceC34831o) aVar);
    }

    public C34499d1(AbstractC34821j<T> abstractC34821j, Publisher<? extends T> publisher) {
        super(abstractC34821j);
        this.f130418b = publisher;
    }
}
