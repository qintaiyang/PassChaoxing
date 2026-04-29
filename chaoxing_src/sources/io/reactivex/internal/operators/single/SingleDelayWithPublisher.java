package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.C34409o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleDelayWithPublisher<T, U> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131748a;

    /* renamed from: b */
    public final Publisher<U> f131749b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OtherSubscriber<T, U> extends AtomicReference<InterfaceC34340b> implements InterfaceC34831o<U>, InterfaceC34340b {
        private static final long serialVersionUID = -8565274649390031272L;
        boolean done;
        final InterfaceC34826l0<? super T> downstream;
        final InterfaceC34832o0<T> source;
        Subscription upstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.cancel();
            DisposableHelper.dispose(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.source.mo138075d(new C34409o(this, this.downstream));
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
        public void onNext(U u11) {
            this.upstream.cancel();
            onComplete();
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public OtherSubscriber(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC34832o0<T> interfaceC34832o0) {
            this.downstream = interfaceC34826l0;
            this.source = interfaceC34832o0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131749b.subscribe(new OtherSubscriber(interfaceC34826l0, this.f131748a));
    }

    public SingleDelayWithPublisher(InterfaceC34832o0<T> interfaceC34832o0, Publisher<U> publisher) {
        this.f131748a = interfaceC34832o0;
        this.f131749b = publisher;
    }
}
