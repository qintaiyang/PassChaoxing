package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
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
public final class MaybeFlatMapPublisher<T, R> extends AbstractC34821j<R> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130914a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<? extends R>> f130915b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapPublisherSubscriber<T, R> extends AtomicReference<Subscription> implements InterfaceC34831o<R>, InterfaceC34876t<T>, Subscription {
        private static final long serialVersionUID = -8948264376121066672L;
        final Subscriber<? super R> downstream;
        final InterfaceC39440o<? super T, ? extends Publisher<? extends R>> mapper;
        final AtomicLong requested = new AtomicLong();
        InterfaceC34340b upstream;

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r11) {
            this.downstream.onNext(r11);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                ((Publisher) C34394a.m138170g(this.mapper.apply(t11), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.downstream.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            SubscriptionHelper.deferredRequest(this, this.requested, j11);
        }

        public FlatMapPublisherSubscriber(Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
            this.downstream = subscriber;
            this.mapper = interfaceC39440o;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, subscription);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        this.f130914a.subscribe(new FlatMapPublisherSubscriber(subscriber, this.f130915b));
    }

    public MaybeFlatMapPublisher(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        this.f130914a = interfaceC34879w;
        this.f130915b = interfaceC39440o;
    }
}
