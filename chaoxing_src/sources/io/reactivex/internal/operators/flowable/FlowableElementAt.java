package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableElementAt<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final long f130124b;

    /* renamed from: c */
    public final T f130125c;

    /* renamed from: d */
    public final boolean f130126d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ElementAtSubscriber<T> extends DeferredScalarSubscription<T> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = 4066607327284737757L;
        long count;
        final T defaultValue;
        boolean done;
        final boolean errorOnFewer;
        final long index;
        Subscription upstream;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            T t11 = this.defaultValue;
            if (t11 != null) {
                complete(t11);
            } else if (this.errorOnFewer) {
                this.downstream.onError(new NoSuchElementException());
            } else {
                this.downstream.onComplete();
            }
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
            long j11 = this.count;
            if (j11 != this.index) {
                this.count = j11 + 1;
                return;
            }
            this.done = true;
            this.upstream.cancel();
            complete(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public ElementAtSubscriber(Subscriber<? super T> subscriber, long j11, T t11, boolean z11) {
            super(subscriber);
            this.index = j11;
            this.defaultValue = t11;
            this.errorOnFewer = z11;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new ElementAtSubscriber(subscriber, this.f130124b, this.f130125c, this.f130126d));
    }

    public FlowableElementAt(AbstractC34821j<T> abstractC34821j, long j11, T t11, boolean z11) {
        super(abstractC34821j);
        this.f130124b = j11;
        this.f130125c = t11;
        this.f130126d = z11;
    }
}
