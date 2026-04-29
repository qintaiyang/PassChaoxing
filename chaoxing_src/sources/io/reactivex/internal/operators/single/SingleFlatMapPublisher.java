package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleFlatMapPublisher<T, R> extends AbstractC34821j<R> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131772a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<? extends R>> f131773b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements InterfaceC34826l0<S>, InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = 7759721921468635667L;
        InterfaceC34340b disposable;
        final Subscriber<? super T> downstream;
        final InterfaceC39440o<? super S, ? extends Publisher<? extends T>> mapper;
        final AtomicReference<Subscription> parent = new AtomicReference<>();

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.disposable = interfaceC34340b;
            this.downstream.onSubscribe(this);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.disposable.dispose();
            SubscriptionHelper.cancel(this.parent);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(S s11) {
            try {
                ((Publisher) C34394a.m138170g(this.mapper.apply(s11), "the mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.downstream.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            SubscriptionHelper.deferredRequest(this.parent, this, j11);
        }

        public SingleFlatMapPublisherObserver(Subscriber<? super T> subscriber, InterfaceC39440o<? super S, ? extends Publisher<? extends T>> interfaceC39440o) {
            this.downstream = subscriber;
            this.mapper = interfaceC39440o;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.deferredSetOnce(this.parent, this, subscription);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        this.f131772a.mo138075d(new SingleFlatMapPublisherObserver(subscriber, this.f131773b));
    }

    public SingleFlatMapPublisher(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        this.f131772a = interfaceC34832o0;
        this.f131773b = interfaceC39440o;
    }
}
