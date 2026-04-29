package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableConcatWithCompletable<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC34351g f130104b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatWithSubscriber<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34831o<T>, InterfaceC34337d, Subscription {
        private static final long serialVersionUID = -7346385463600070225L;
        final Subscriber<? super T> downstream;
        boolean inCompletable;
        InterfaceC34351g other;
        Subscription upstream;

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            DisposableHelper.dispose(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.inCompletable) {
                this.downstream.onComplete();
                return;
            }
            this.inCompletable = true;
            this.upstream = SubscriptionHelper.CANCELLED;
            InterfaceC34351g interfaceC34351g = this.other;
            this.other = null;
            interfaceC34351g.mo137903d(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.upstream.request(j11);
        }

        public ConcatWithSubscriber(Subscriber<? super T> subscriber, InterfaceC34351g interfaceC34351g) {
            this.downstream = subscriber;
            this.other = interfaceC34351g;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new ConcatWithSubscriber(subscriber, this.f130104b));
    }

    public FlowableConcatWithCompletable(AbstractC34821j<T> abstractC34821j, InterfaceC34351g interfaceC34351g) {
        super(abstractC34821j);
        this.f130104b = interfaceC34351g;
    }
}
