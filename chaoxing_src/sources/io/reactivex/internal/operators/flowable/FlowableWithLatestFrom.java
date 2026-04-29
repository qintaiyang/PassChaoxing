package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.C34875e;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import t40.InterfaceC40177a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableWithLatestFrom<T, U, R> extends AbstractC34488a<T, R> {

    /* renamed from: b */
    public final InterfaceC39428c<? super T, ? super U, ? extends R> f130360b;

    /* renamed from: c */
    public final Publisher<? extends U> f130361c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements InterfaceC40177a<T>, Subscription {
        private static final long serialVersionUID = -312246233408980075L;
        final InterfaceC39428c<? super T, ? super U, ? extends R> combiner;
        final Subscriber<? super R> downstream;
        final AtomicReference<Subscription> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<Subscription> other = new AtomicReference<>();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            SubscriptionHelper.cancel(this.other);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, subscription);
        }

        public void otherError(Throwable th2) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j11);
        }

        public boolean setOther(Subscription subscription) {
            return SubscriptionHelper.setOnce(this.other, subscription);
        }

        public WithLatestFromSubscriber(Subscriber<? super R> subscriber, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
            this.downstream = subscriber;
            this.combiner = interfaceC39428c;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (!tryOnNext(t11)) {
                this.upstream.get().request(1L);
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            U u11 = get();
            if (u11 != null) {
                try {
                    this.downstream.onNext(C34394a.m138170g(this.combiner.apply(t11, u11), "The combiner returned a null value"));
                    return true;
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    cancel();
                    this.downstream.onError(th2);
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableWithLatestFrom$a */
    public final class C34486a implements InterfaceC34831o<U> {

        /* renamed from: a */
        public final WithLatestFromSubscriber<T, U, R> f130362a;

        public C34486a(WithLatestFromSubscriber<T, U, R> withLatestFromSubscriber) {
            this.f130362a = withLatestFromSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130362a.otherError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u11) {
            this.f130362a.lazySet(u11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (this.f130362a.setOther(subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        C34875e c34875e = new C34875e(subscriber);
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(c34875e, this.f130360b);
        c34875e.onSubscribe(withLatestFromSubscriber);
        this.f130361c.subscribe(new C34486a(withLatestFromSubscriber));
        this.f130373a.subscribe((InterfaceC34831o) withLatestFromSubscriber);
    }

    public FlowableWithLatestFrom(AbstractC34821j<T> abstractC34821j, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, Publisher<? extends U> publisher) {
        super(abstractC34821j);
        this.f130360b = interfaceC39428c;
        this.f130361c = publisher;
    }
}
