package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34493b1<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final long f130386b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.b1$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f130387a;

        /* renamed from: b */
        public long f130388b;

        /* renamed from: c */
        public Subscription f130389c;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130389c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130387a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130387a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            long j11 = this.f130388b;
            if (j11 != 0) {
                this.f130388b = j11 - 1;
            } else {
                this.f130387a.onNext(t11);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130389c, subscription)) {
                long j11 = this.f130388b;
                this.f130389c = subscription;
                this.f130387a.onSubscribe(this);
                subscription.request(j11);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130389c.request(j11);
        }

        public a(Subscriber<? super T> subscriber, long j11) {
            this.f130387a = subscriber;
            this.f130388b = j11;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, this.f130386b));
    }

    public C34493b1(AbstractC34821j<T> abstractC34821j, long j11) {
        super(abstractC34821j);
        this.f130386b = j11;
    }
}
