package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeDelayOtherPublisher<T, U> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final Publisher<U> f130704b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OtherSubscriber<T> extends AtomicReference<Subscription> implements InterfaceC34831o<Object> {
        private static final long serialVersionUID = -1215060610805418006L;
        final InterfaceC34876t<? super T> downstream;
        Throwable error;
        T value;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Throwable th2 = this.error;
            if (th2 != null) {
                this.downstream.onError(th2);
                return;
            }
            T t11 = this.value;
            if (t11 != null) {
                this.downstream.onSuccess(t11);
            } else {
                this.downstream.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            Throwable th3 = this.error;
            if (th3 == null) {
                this.downstream.onError(th2);
            } else {
                this.downstream.onError(new CompositeException(th3, th2));
            }
        }

        public OtherSubscriber(InterfaceC34876t<? super T> interfaceC34876t) {
            this.downstream = interfaceC34876t;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                subscription.cancel();
                onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.MaybeDelayOtherPublisher$a */
    public static final class C34552a<T, U> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final OtherSubscriber<T> f130705a;

        /* renamed from: b */
        public final Publisher<U> f130706b;

        /* renamed from: c */
        public InterfaceC34340b f130707c;

        /* renamed from: a */
        public void m138274a() {
            this.f130706b.subscribe(this.f130705a);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130707c.dispose();
            this.f130707c = DisposableHelper.DISPOSED;
            SubscriptionHelper.cancel(this.f130705a);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130705a.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130707c = DisposableHelper.DISPOSED;
            m138274a();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130707c = DisposableHelper.DISPOSED;
            this.f130705a.error = th2;
            m138274a();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130707c, interfaceC34340b)) {
                this.f130707c = interfaceC34340b;
                this.f130705a.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130707c = DisposableHelper.DISPOSED;
            this.f130705a.value = t11;
            m138274a();
        }

        public C34552a(InterfaceC34876t<? super T> interfaceC34876t, Publisher<U> publisher) {
            this.f130705a = new OtherSubscriber<>(interfaceC34876t);
            this.f130706b = publisher;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new C34552a(interfaceC34876t, this.f130704b));
    }

    public MaybeDelayOtherPublisher(InterfaceC34879w<T> interfaceC34879w, Publisher<U> publisher) {
        super(interfaceC34879w);
        this.f130704b = publisher;
    }
}
