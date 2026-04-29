package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeTimeoutPublisher<T, U> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final Publisher<U> f130761b;

    /* renamed from: c */
    public final InterfaceC34879w<? extends T> f130762c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T> {
        private static final long serialVersionUID = 8663801314800248617L;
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

        public TimeoutFallbackMaybeObserver(InterfaceC34876t<? super T> interfaceC34876t) {
            this.downstream = interfaceC34876t;
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = -5955289211445418871L;
        final InterfaceC34876t<? super T> downstream;
        final InterfaceC34879w<? extends T> fallback;
        final TimeoutOtherMaybeObserver<T, U> other = new TimeoutOtherMaybeObserver<>(this);
        final TimeoutFallbackMaybeObserver<T> otherObserver;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            SubscriptionHelper.cancel(this.other);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.downstream.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            SubscriptionHelper.cancel(this.other);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.downstream.onSuccess(t11);
            }
        }

        public TimeoutMainMaybeObserver(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC34879w<? extends T> interfaceC34879w) {
            TimeoutFallbackMaybeObserver<T> timeoutFallbackMaybeObserver;
            this.downstream = interfaceC34876t;
            this.fallback = interfaceC34879w;
            if (interfaceC34879w != null) {
                timeoutFallbackMaybeObserver = new TimeoutFallbackMaybeObserver<>(interfaceC34876t);
            } else {
                timeoutFallbackMaybeObserver = null;
            }
            this.otherObserver = timeoutFallbackMaybeObserver;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
            SubscriptionHelper.cancel(this.other);
            TimeoutFallbackMaybeObserver<T> timeoutFallbackMaybeObserver = this.otherObserver;
            if (timeoutFallbackMaybeObserver != null) {
                DisposableHelper.dispose(timeoutFallbackMaybeObserver);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }

        public void otherComplete() {
            if (DisposableHelper.dispose(this)) {
                InterfaceC34879w<? extends T> interfaceC34879w = this.fallback;
                if (interfaceC34879w == null) {
                    this.downstream.onError(new TimeoutException());
                } else {
                    interfaceC34879w.subscribe(this.otherObserver);
                }
            }
        }

        public void otherError(Throwable th2) {
            if (DisposableHelper.dispose(this)) {
                this.downstream.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Subscription> implements InterfaceC34831o<Object> {
        private static final long serialVersionUID = 8663801314800248617L;
        final TimeoutMainMaybeObserver<T, U> parent;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.parent.otherError(th2);
        }

        public TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver<T, U> timeoutMainMaybeObserver) {
            this.parent = timeoutMainMaybeObserver;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            get().cancel();
            this.parent.otherComplete();
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        TimeoutMainMaybeObserver timeoutMainMaybeObserver = new TimeoutMainMaybeObserver(interfaceC34876t, this.f130762c);
        interfaceC34876t.onSubscribe(timeoutMainMaybeObserver);
        this.f130761b.subscribe(timeoutMainMaybeObserver.other);
        this.f130777a.subscribe(timeoutMainMaybeObserver);
    }

    public MaybeTimeoutPublisher(InterfaceC34879w<T> interfaceC34879w, Publisher<U> publisher, InterfaceC34879w<? extends T> interfaceC34879w2) {
        super(interfaceC34879w);
        this.f130761b = publisher;
        this.f130762c = interfaceC34879w2;
    }
}
