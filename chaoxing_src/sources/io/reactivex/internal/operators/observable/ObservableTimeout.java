package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableTimeout<T, U, V> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34344e0<U> f131173b;

    /* renamed from: c */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<V>> f131174c;

    /* renamed from: d */
    public final InterfaceC34344e0<? extends T> f131175d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimeoutFallbackObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34340b, InterfaceC34642a {
        private static final long serialVersionUID = -7508389464265974549L;
        final InterfaceC34352g0<? super T> downstream;
        InterfaceC34344e0<? extends T> fallback;
        final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<?>> itemTimeoutIndicator;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicLong index = new AtomicLong();
        final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.task.dispose();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.index.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C41128a.m166350Y(th2);
                return;
            }
            this.task.dispose();
            this.downstream.onError(th2);
            this.task.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            long j11 = this.index.get();
            if (j11 != Long.MAX_VALUE) {
                long j12 = 1 + j11;
                if (this.index.compareAndSet(j11, j12)) {
                    InterfaceC34340b interfaceC34340b = this.task.get();
                    if (interfaceC34340b != null) {
                        interfaceC34340b.dispose();
                    }
                    this.downstream.onNext(t11);
                    try {
                        InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.itemTimeoutIndicator.apply(t11), "The itemTimeoutIndicator returned a null ObservableSource.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j12, this);
                        if (this.task.replace(timeoutConsumer)) {
                            interfaceC34344e0.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.upstream.get().dispose();
                        this.index.getAndSet(Long.MAX_VALUE);
                        this.downstream.onError(th2);
                    }
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.upstream, interfaceC34340b);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.InterfaceC34644b
        public void onTimeout(long j11) {
            if (this.index.compareAndSet(j11, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                InterfaceC34344e0<? extends T> interfaceC34344e0 = this.fallback;
                this.fallback = null;
                interfaceC34344e0.subscribe(new ObservableTimeoutTimed.C34643a(this.downstream, this));
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.InterfaceC34642a
        public void onTimeoutError(long j11, Throwable th2) {
            if (!this.index.compareAndSet(j11, Long.MAX_VALUE)) {
                C41128a.m166350Y(th2);
            } else {
                DisposableHelper.dispose(this);
                this.downstream.onError(th2);
            }
        }

        public void startFirstTimeout(InterfaceC34344e0<?> interfaceC34344e0) {
            if (interfaceC34344e0 != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.task.replace(timeoutConsumer)) {
                    interfaceC34344e0.subscribe(timeoutConsumer);
                }
            }
        }

        public TimeoutFallbackObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<?>> interfaceC39440o, InterfaceC34344e0<? extends T> interfaceC34344e0) {
            this.downstream = interfaceC34352g0;
            this.itemTimeoutIndicator = interfaceC39440o;
            this.fallback = interfaceC34344e0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimeoutObserver<T> extends AtomicLong implements InterfaceC34352g0<T>, InterfaceC34340b, InterfaceC34642a {
        private static final long serialVersionUID = 3764492702657003550L;
        final InterfaceC34352g0<? super T> downstream;
        final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<?>> itemTimeoutIndicator;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.upstream, interfaceC34340b);
        }

        public void startFirstTimeout(InterfaceC34344e0<?> interfaceC34344e0) {
            if (interfaceC34344e0 != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.task.replace(timeoutConsumer)) {
                    interfaceC34344e0.subscribe(timeoutConsumer);
                }
            }
        }

        public TimeoutObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<?>> interfaceC39440o) {
            this.downstream = interfaceC34352g0;
            this.itemTimeoutIndicator = interfaceC39440o;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            long j11 = get();
            if (j11 != Long.MAX_VALUE) {
                long j12 = 1 + j11;
                if (compareAndSet(j11, j12)) {
                    InterfaceC34340b interfaceC34340b = this.task.get();
                    if (interfaceC34340b != null) {
                        interfaceC34340b.dispose();
                    }
                    this.downstream.onNext(t11);
                    try {
                        InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.itemTimeoutIndicator.apply(t11), "The itemTimeoutIndicator returned a null ObservableSource.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j12, this);
                        if (this.task.replace(timeoutConsumer)) {
                            interfaceC34344e0.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.upstream.get().dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.downstream.onError(th2);
                    }
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.InterfaceC34644b
        public void onTimeout(long j11) {
            if (compareAndSet(j11, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(new TimeoutException());
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.InterfaceC34642a
        public void onTimeoutError(long j11, Throwable th2) {
            if (compareAndSet(j11, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableTimeout$a */
    public interface InterfaceC34642a extends ObservableTimeoutTimed.InterfaceC34644b {
        void onTimeoutError(long j11, Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimeoutConsumer extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<Object>, InterfaceC34340b {
        private static final long serialVersionUID = 8708641127342403073L;
        final long idx;
        final InterfaceC34642a parent;

        public TimeoutConsumer(long j11, InterfaceC34642a interfaceC34642a) {
            this.idx = j11;
            this.parent = interfaceC34642a;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper) {
                lazySet(disposableHelper);
                this.parent.onTimeout(this.idx);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper) {
                lazySet(disposableHelper);
                this.parent.onTimeoutError(this.idx, th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
            InterfaceC34340b interfaceC34340b = (InterfaceC34340b) get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper) {
                interfaceC34340b.dispose();
                lazySet(disposableHelper);
                this.parent.onTimeout(this.idx);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        if (this.f131175d == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(interfaceC34352g0, this.f131174c);
            interfaceC34352g0.onSubscribe(timeoutObserver);
            timeoutObserver.startFirstTimeout(this.f131173b);
            this.f131219a.subscribe(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(interfaceC34352g0, this.f131174c, this.f131175d);
        interfaceC34352g0.onSubscribe(timeoutFallbackObserver);
        timeoutFallbackObserver.startFirstTimeout(this.f131173b);
        this.f131219a.subscribe(timeoutFallbackObserver);
    }

    public ObservableTimeout(AbstractC34882z<T> abstractC34882z, InterfaceC34344e0<U> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<V>> interfaceC39440o, InterfaceC34344e0<? extends T> interfaceC34344e02) {
        super(abstractC34882z);
        this.f131173b = interfaceC34344e0;
        this.f131174c = interfaceC39440o;
        this.f131175d = interfaceC34344e02;
    }
}
