package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39427b;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParallelCollect<T, C> extends AbstractC40645a<C> {

    /* renamed from: a */
    public final AbstractC40645a<? extends T> f131633a;

    /* renamed from: b */
    public final Callable<? extends C> f131634b;

    /* renamed from: c */
    public final InterfaceC39427b<? super C, ? super T> f131635c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ParallelCollectSubscriber<T, C> extends DeferredScalarSubscriber<T, C> {
        private static final long serialVersionUID = -4767392946044436228L;
        C collection;
        final InterfaceC39427b<? super C, ? super T> collector;
        boolean done;

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            C c11 = this.collection;
            this.collection = null;
            complete(c11);
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            this.collection = null;
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            try {
                this.collector.accept(this.collection, t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public ParallelCollectSubscriber(Subscriber<? super C> subscriber, C c11, InterfaceC39427b<? super C, ? super T> interfaceC39427b) {
            super(subscriber);
            this.collection = c11;
            this.collector = interfaceC39427b;
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }
    }

    /* renamed from: V */
    public void m138373V(Subscriber<?>[] subscriberArr, Throwable th2) {
        for (Subscriber<?> subscriber : subscriberArr) {
            EmptySubscription.error(th2, subscriber);
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131633a.mo138371F();
    }

    public ParallelCollect(AbstractC40645a<? extends T> abstractC40645a, Callable<? extends C> callable, InterfaceC39427b<? super C, ? super T> interfaceC39427b) {
        this.f131633a = abstractC40645a;
        this.f131634b = callable;
        this.f131635c = interfaceC39427b;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super C>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        int length = subscriberArr.length;
        Subscriber<? super Object>[] subscriberArr2 = new Subscriber[length];
        for (int i11 = 0; i11 < length; i11++) {
            try {
                subscriberArr2[i11] = new ParallelCollectSubscriber(subscriberArr[i11], C34394a.m138170g(this.f131634b.call(), "The initialSupplier returned a null value"), this.f131635c);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                m138373V(subscriberArr, th2);
                return;
            }
        }
        this.f131633a.mo138372Q(subscriberArr2);
    }
}
