package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableOnBackpressureDrop<T> extends AbstractC34488a<T, T> implements InterfaceC39432g<T> {

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f130210b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BackpressureDropSubscriber<T> extends AtomicLong implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = -6246093802440953054L;
        boolean done;
        final Subscriber<? super T> downstream;
        final InterfaceC39432g<? super T> onDrop;
        Subscription upstream;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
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
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(t11);
                C34806b.m138458e(this, 1L);
                return;
            }
            try {
                this.onDrop.accept(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public BackpressureDropSubscriber(Subscriber<? super T> subscriber, InterfaceC39432g<? super T> interfaceC39432g) {
            this.downstream = subscriber;
            this.onDrop = interfaceC39432g;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this, j11);
            }
        }
    }

    public FlowableOnBackpressureDrop(AbstractC34821j<T> abstractC34821j) {
        super(abstractC34821j);
        this.f130210b = this;
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new BackpressureDropSubscriber(subscriber, this.f130210b));
    }

    public FlowableOnBackpressureDrop(AbstractC34821j<T> abstractC34821j, InterfaceC39432g<? super T> interfaceC39432g) {
        super(abstractC34821j);
        this.f130210b = interfaceC39432g;
    }

    @Override // r40.InterfaceC39432g
    public void accept(T t11) {
    }
}
