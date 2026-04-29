package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39429d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableRetryBiPredicate<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39429d<? super Integer, ? super Throwable> f130272b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RetryBiSubscriber<T> extends AtomicInteger implements InterfaceC34831o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final Subscriber<? super T> downstream;
        final InterfaceC39429d<? super Integer, ? super Throwable> predicate;
        long produced;
        int retries;

        /* renamed from: sa */
        final SubscriptionArbiter f130273sa;
        final Publisher<? extends T> source;

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            try {
                InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d = this.predicate;
                int i11 = this.retries + 1;
                this.retries = i11;
                if (interfaceC39429d.test(Integer.valueOf(i11), th2)) {
                    subscribeNext();
                } else {
                    this.downstream.onError(th2);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.produced++;
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.f130273sa.setSubscription(subscription);
        }

        public RetryBiSubscriber(Subscriber<? super T> subscriber, InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.downstream = subscriber;
            this.f130273sa = subscriptionArbiter;
            this.source = publisher;
            this.predicate = interfaceC39429d;
        }

        public void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f130273sa.isCancelled()) {
                    long j11 = this.produced;
                    if (j11 != 0) {
                        this.produced = 0L;
                        this.f130273sa.produced(j11);
                    }
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.onSubscribe(subscriptionArbiter);
        new RetryBiSubscriber(subscriber, this.f130272b, subscriptionArbiter, this.f130373a).subscribeNext();
    }

    public FlowableRetryBiPredicate(AbstractC34821j<T> abstractC34821j, InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d) {
        super(abstractC34821j);
        this.f130272b = interfaceC39429d;
    }
}
