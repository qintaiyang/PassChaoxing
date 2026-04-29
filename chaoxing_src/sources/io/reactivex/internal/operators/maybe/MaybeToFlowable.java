package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.reactivestreams.Subscriber;
import t40.InterfaceC40182f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeToFlowable<T> extends AbstractC34821j<T> implements InterfaceC40182f<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130766a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MaybeToFlowableSubscriber<T> extends DeferredScalarSubscription<T> implements InterfaceC34876t<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        InterfaceC34340b upstream;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public MaybeToFlowableSubscriber(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            complete(t11);
        }
    }

    @Override // t40.InterfaceC40182f
    public InterfaceC34879w<T> source() {
        return this.f130766a;
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130766a.subscribe(new MaybeToFlowableSubscriber(subscriber));
    }

    public MaybeToFlowable(InterfaceC34879w<T> interfaceC34879w) {
        this.f130766a = interfaceC34879w;
    }
}
