package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParallelReduce<T, R> extends AbstractC40645a<R> {

    /* renamed from: a */
    public final AbstractC40645a<? extends T> f131645a;

    /* renamed from: b */
    public final Callable<R> f131646b;

    /* renamed from: c */
    public final InterfaceC39428c<R, ? super T, R> f131647c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ParallelReduceSubscriber<T, R> extends DeferredScalarSubscriber<T, R> {
        private static final long serialVersionUID = 8200530050639449080L;
        R accumulator;
        boolean done;
        final InterfaceC39428c<R, ? super T, R> reducer;

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            R r11 = this.accumulator;
            this.accumulator = null;
            complete(r11);
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            this.accumulator = null;
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            try {
                this.accumulator = (R) C34394a.m138170g(this.reducer.apply(this.accumulator, t11), "The reducer returned a null value");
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

        public ParallelReduceSubscriber(Subscriber<? super R> subscriber, R r11, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
            super(subscriber);
            this.accumulator = r11;
            this.reducer = interfaceC39428c;
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }
    }

    /* renamed from: V */
    public void m138374V(Subscriber<?>[] subscriberArr, Throwable th2) {
        for (Subscriber<?> subscriber : subscriberArr) {
            EmptySubscription.error(th2, subscriber);
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131645a.mo138371F();
    }

    public ParallelReduce(AbstractC40645a<? extends T> abstractC40645a, Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        this.f131645a = abstractC40645a;
        this.f131646b = callable;
        this.f131647c = interfaceC39428c;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super R>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        int length = subscriberArr.length;
        Subscriber<? super Object>[] subscriberArr2 = new Subscriber[length];
        for (int i11 = 0; i11 < length; i11++) {
            try {
                subscriberArr2[i11] = new ParallelReduceSubscriber(subscriberArr[i11], C34394a.m138170g(this.f131646b.call(), "The initialSupplier returned a null value"), this.f131647c);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                m138374V(subscriberArr, th2);
                return;
            }
        }
        this.f131645a.mo138372Q(subscriberArr2);
    }
}
