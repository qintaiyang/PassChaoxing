package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeDelaySubscriptionOtherPublisher<T, U> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final Publisher<U> f130708b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DelayMaybeObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T> {
        private static final long serialVersionUID = 706635022205076709L;
        final InterfaceC34876t<? super T> downstream;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }

        public DelayMaybeObserver(InterfaceC34876t<? super T> interfaceC34876t) {
            this.downstream = interfaceC34876t;
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.MaybeDelaySubscriptionOtherPublisher$a */
    public static final class C34553a<T> implements InterfaceC34831o<Object>, InterfaceC34340b {

        /* renamed from: a */
        public final DelayMaybeObserver<T> f130709a;

        /* renamed from: b */
        public InterfaceC34879w<T> f130710b;

        /* renamed from: c */
        public Subscription f130711c;

        /* renamed from: a */
        public void m138275a() {
            InterfaceC34879w<T> interfaceC34879w = this.f130710b;
            this.f130710b = null;
            interfaceC34879w.subscribe(this.f130709a);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130711c.cancel();
            this.f130711c = SubscriptionHelper.CANCELLED;
            DisposableHelper.dispose(this.f130709a);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.f130709a.get());
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Subscription subscription = this.f130711c;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                this.f130711c = subscriptionHelper;
                m138275a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            Subscription subscription = this.f130711c;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription == subscriptionHelper) {
                C41128a.m166350Y(th2);
            } else {
                this.f130711c = subscriptionHelper;
                this.f130709a.downstream.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Subscription subscription = this.f130711c;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                subscription.cancel();
                this.f130711c = subscriptionHelper;
                m138275a();
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130711c, subscription)) {
                this.f130711c = subscription;
                this.f130709a.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public C34553a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC34879w<T> interfaceC34879w) {
            this.f130709a = new DelayMaybeObserver<>(interfaceC34876t);
            this.f130710b = interfaceC34879w;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130708b.subscribe(new C34553a(interfaceC34876t, this.f130777a));
    }

    public MaybeDelaySubscriptionOtherPublisher(InterfaceC34879w<T> interfaceC34879w, Publisher<U> publisher) {
        super(interfaceC34879w);
        this.f130708b = publisher;
    }
}
