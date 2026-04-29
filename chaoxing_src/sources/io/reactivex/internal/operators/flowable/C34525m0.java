package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34525m0<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final Publisher<T> f130563a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.m0$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130564a;

        /* renamed from: b */
        public Subscription f130565b;

        /* renamed from: c */
        public T f130566c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130565b.cancel();
            this.f130565b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130565b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130565b = SubscriptionHelper.CANCELLED;
            T t11 = this.f130566c;
            if (t11 == null) {
                this.f130564a.onComplete();
            } else {
                this.f130566c = null;
                this.f130564a.onSuccess(t11);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130565b = SubscriptionHelper.CANCELLED;
            this.f130566c = null;
            this.f130564a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f130566c = t11;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130565b, subscription)) {
                this.f130565b = subscription;
                this.f130564a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t) {
            this.f130564a = interfaceC34876t;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130563a.subscribe(new a(interfaceC34876t));
    }

    public C34525m0(Publisher<T> publisher) {
        this.f130563a = publisher;
    }
}
