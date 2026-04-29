package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableConcatWithSingle<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC34832o0<? extends T> f130106b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements InterfaceC34826l0<T> {
        private static final long serialVersionUID = -7346385463600070225L;
        InterfaceC34832o0<? extends T> other;
        final AtomicReference<InterfaceC34340b> otherDisposable;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.upstream = SubscriptionHelper.CANCELLED;
            InterfaceC34832o0<? extends T> interfaceC34832o0 = this.other;
            this.other = null;
            interfaceC34832o0.mo138075d(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.produced++;
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.otherDisposable, interfaceC34340b);
        }

        public ConcatWithSubscriber(Subscriber<? super T> subscriber, InterfaceC34832o0<? extends T> interfaceC34832o0) {
            super(subscriber);
            this.other = interfaceC34832o0;
            this.otherDisposable = new AtomicReference<>();
        }

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            DisposableHelper.dispose(this.otherDisposable);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            complete(t11);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new ConcatWithSubscriber(subscriber, this.f130106b));
    }

    public FlowableConcatWithSingle(AbstractC34821j<T> abstractC34821j, InterfaceC34832o0<? extends T> interfaceC34832o0) {
        super(abstractC34821j);
        this.f130106b = interfaceC34832o0;
    }
}
