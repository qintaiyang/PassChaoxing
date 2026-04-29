package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34692n0<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f131420a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.n0$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131421a;

        /* renamed from: b */
        public Subscription f131422b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131422b.cancel();
            this.f131422b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131422b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f131421a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f131421a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f131421a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131422b, subscription)) {
                this.f131422b = subscription;
                this.f131421a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.f131421a = interfaceC34352g0;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131420a.subscribe(new a(interfaceC34352g0));
    }

    public C34692n0(Publisher<? extends T> publisher) {
        this.f131420a = publisher;
    }
}
