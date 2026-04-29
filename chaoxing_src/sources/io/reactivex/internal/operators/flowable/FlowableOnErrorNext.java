package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableOnErrorNext<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends Publisher<? extends T>> f130211b;

    /* renamed from: c */
    public final boolean f130212c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OnErrorNextSubscriber<T> extends SubscriptionArbiter implements InterfaceC34831o<T> {
        private static final long serialVersionUID = 4063763155303814625L;
        final boolean allowFatal;
        boolean done;
        final Subscriber<? super T> downstream;
        final InterfaceC39440o<? super Throwable, ? extends Publisher<? extends T>> nextSupplier;
        boolean once;
        long produced;

        public OnErrorNextSubscriber(Subscriber<? super T> subscriber, InterfaceC39440o<? super Throwable, ? extends Publisher<? extends T>> interfaceC39440o, boolean z11) {
            super(false);
            this.downstream = subscriber;
            this.nextSupplier = interfaceC39440o;
            this.allowFatal = z11;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.once = true;
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.once) {
                if (this.done) {
                    C41128a.m166350Y(th2);
                    return;
                } else {
                    this.downstream.onError(th2);
                    return;
                }
            }
            this.once = true;
            if (this.allowFatal && !(th2 instanceof Exception)) {
                this.downstream.onError(th2);
                return;
            }
            try {
                Publisher publisher = (Publisher) C34394a.m138170g(this.nextSupplier.apply(th2), "The nextSupplier returned a null Publisher");
                long j11 = this.produced;
                if (j11 != 0) {
                    produced(j11);
                }
                publisher.subscribe(this);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (!this.once) {
                this.produced++;
            }
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            setSubscription(subscription);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        OnErrorNextSubscriber onErrorNextSubscriber = new OnErrorNextSubscriber(subscriber, this.f130211b, this.f130212c);
        subscriber.onSubscribe(onErrorNextSubscriber);
        this.f130373a.subscribe((InterfaceC34831o) onErrorNextSubscriber);
    }

    public FlowableOnErrorNext(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super Throwable, ? extends Publisher<? extends T>> interfaceC39440o, boolean z11) {
        super(abstractC34821j);
        this.f130211b = interfaceC39440o;
        this.f130212c = z11;
    }
}
