package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38910f;
import t40.InterfaceC40188l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34516j0<T> extends AbstractC34488a<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.j0$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC40188l<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f130489a;

        /* renamed from: b */
        public Subscription f130490b;

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return true;
        }

        @Override // t40.InterfaceC40191o
        public boolean offer(T t11) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() {
            return null;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130490b.cancel();
        }

        @Override // t40.InterfaceC40191o
        public boolean offer(T t11, T t12) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130489a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130489a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130490b, subscription)) {
                this.f130490b = subscription;
                this.f130489a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return i11 & 2;
        }

        public a(Subscriber<? super T> subscriber) {
            this.f130489a = subscriber;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber));
    }

    public C34516j0(AbstractC34821j<T> abstractC34821j) {
        super(abstractC34821j);
    }
}
