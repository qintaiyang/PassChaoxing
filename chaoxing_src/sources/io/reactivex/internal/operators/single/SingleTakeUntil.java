package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleTakeUntil<T, U> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131782a;

    /* renamed from: b */
    public final Publisher<U> f131783b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TakeUntilMainObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -622603812305745221L;
        final InterfaceC34826l0<? super T> downstream;
        final TakeUntilOtherSubscriber other = new TakeUntilOtherSubscriber(this);

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.other.dispose();
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b == disposableHelper || getAndSet(disposableHelper) == disposableHelper) {
                C41128a.m166350Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.other.dispose();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.downstream.onSuccess(t11);
            }
        }

        public TakeUntilMainObserver(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.downstream = interfaceC34826l0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.other.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }

        public void otherError(Throwable th2) {
            InterfaceC34340b andSet;
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper && (andSet = getAndSet(disposableHelper)) != disposableHelper) {
                if (andSet != null) {
                    andSet.dispose();
                }
                this.downstream.onError(th2);
                return;
            }
            C41128a.m166350Y(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TakeUntilOtherSubscriber extends AtomicReference<Subscription> implements InterfaceC34831o<Object> {
        private static final long serialVersionUID = 5170026210238877381L;
        final TakeUntilMainObserver<?> parent;

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.parent.otherError(th2);
        }

        public TakeUntilOtherSubscriber(TakeUntilMainObserver<?> takeUntilMainObserver) {
            this.parent = takeUntilMainObserver;
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.parent.otherError(new CancellationException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (SubscriptionHelper.cancel(this)) {
                this.parent.otherError(new CancellationException());
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(interfaceC34826l0);
        interfaceC34826l0.onSubscribe(takeUntilMainObserver);
        this.f131783b.subscribe(takeUntilMainObserver.other);
        this.f131782a.mo138075d(takeUntilMainObserver);
    }

    public SingleTakeUntil(InterfaceC34832o0<T> interfaceC34832o0, Publisher<U> publisher) {
        this.f131782a = interfaceC34832o0;
        this.f131783b = publisher;
    }
}
