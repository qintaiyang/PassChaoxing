package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39431f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableCreate<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final InterfaceC34336c0<T> f130996a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CreateEmitter<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34334b0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -3434801548987643227L;
        final InterfaceC34352g0<? super T> observer;

        @Override // io.reactivex.InterfaceC34355i
        public void onNext(T t11) {
            if (t11 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.observer.onNext(t11);
            }
        }

        @Override // io.reactivex.InterfaceC34334b0
        public InterfaceC34334b0<T> serialize() {
            return new SerializedEmitter(this);
        }

        @Override // io.reactivex.InterfaceC34334b0
        public void setCancellable(InterfaceC39431f interfaceC39431f) {
            setDisposable(new CancellableDisposable(interfaceC39431f));
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", CreateEmitter.class.getSimpleName(), super.toString());
        }

        @Override // io.reactivex.InterfaceC34334b0
        public boolean tryOnError(Throwable th2) {
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.observer.onError(th2);
                dispose();
                return true;
            } catch (Throwable th3) {
                dispose();
                throw th3;
            }
        }

        public CreateEmitter(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.observer = interfaceC34352g0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34334b0, io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onComplete() {
            if (!isDisposed()) {
                try {
                    this.observer.onComplete();
                } finally {
                    dispose();
                }
            }
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onError(Throwable th2) {
            if (!tryOnError(th2)) {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34334b0
        public void setDisposable(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.set(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SerializedEmitter<T> extends AtomicInteger implements InterfaceC34334b0<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final InterfaceC34334b0<T> emitter;
        final AtomicThrowable error = new AtomicThrowable();
        final C34772a<T> queue = new C34772a<>(16);

        public void drainLoop() {
            InterfaceC34334b0<T> interfaceC34334b0 = this.emitter;
            C34772a<T> c34772a = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            int iAddAndGet = 1;
            while (!interfaceC34334b0.isDisposed()) {
                if (atomicThrowable.get() != null) {
                    c34772a.clear();
                    interfaceC34334b0.onError(atomicThrowable.terminate());
                    return;
                }
                boolean z11 = this.done;
                T tPoll = c34772a.poll();
                boolean z12 = tPoll == null;
                if (z11 && z12) {
                    interfaceC34334b0.onComplete();
                    return;
                } else if (z12) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    interfaceC34334b0.onNext(tPoll);
                }
            }
            c34772a.clear();
        }

        @Override // io.reactivex.InterfaceC34334b0, io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onComplete() {
            if (this.emitter.isDisposed() || this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onNext(T t11) {
            if (this.emitter.isDisposed() || this.done) {
                return;
            }
            if (t11 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.emitter.onNext(t11);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                C34772a<T> c34772a = this.queue;
                synchronized (c34772a) {
                    c34772a.offer(t11);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // io.reactivex.InterfaceC34334b0
        public void setCancellable(InterfaceC39431f interfaceC39431f) {
            this.emitter.setCancellable(interfaceC39431f);
        }

        @Override // io.reactivex.InterfaceC34334b0
        public void setDisposable(InterfaceC34340b interfaceC34340b) {
            this.emitter.setDisposable(interfaceC34340b);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }

        @Override // io.reactivex.InterfaceC34334b0
        public boolean tryOnError(Throwable th2) {
            if (!this.emitter.isDisposed() && !this.done) {
                if (th2 == null) {
                    th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.error.addThrowable(th2)) {
                    this.done = true;
                    drain();
                    return true;
                }
            }
            return false;
        }

        public SerializedEmitter(InterfaceC34334b0<T> interfaceC34334b0) {
            this.emitter = interfaceC34334b0;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onError(Throwable th2) {
            if (!tryOnError(th2)) {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34334b0
        public InterfaceC34334b0<T> serialize() {
            return this;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        CreateEmitter createEmitter = new CreateEmitter(interfaceC34352g0);
        interfaceC34352g0.onSubscribe(createEmitter);
        try {
            this.f130996a.mo2138a(createEmitter);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            createEmitter.onError(th2);
        }
    }

    public ObservableCreate(InterfaceC34336c0<T> interfaceC34336c0) {
        this.f130996a = interfaceC34336c0;
    }
}
