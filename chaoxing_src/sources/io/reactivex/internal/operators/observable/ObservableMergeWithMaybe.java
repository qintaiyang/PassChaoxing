package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.AbstractC0000a;
import t40.InterfaceC40190n;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableMergeWithMaybe<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34879w<? extends T> f131062b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeWithObserver<T> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
        static final int OTHER_STATE_HAS_VALUE = 1;
        private static final long serialVersionUID = -4592979584110982903L;
        volatile boolean disposed;
        final InterfaceC34352g0<? super T> downstream;
        volatile boolean mainDone;
        volatile int otherState;
        volatile InterfaceC40190n<T> queue;
        T singleItem;
        final AtomicReference<InterfaceC34340b> mainDisposable = new AtomicReference<>();
        final OtherObserver<T> otherObserver = new OtherObserver<>(this);
        final AtomicThrowable error = new AtomicThrowable();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class OtherObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T> {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithObserver<T> parent;

            @Override // io.reactivex.InterfaceC34876t
            public void onComplete() {
                this.parent.otherComplete();
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onError(Throwable th2) {
                this.parent.otherError(th2);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSuccess(T t11) {
                this.parent.otherSuccess(t11);
            }

            public OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.parent = mergeWithObserver;
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.disposed = true;
            DisposableHelper.dispose(this.mainDisposable);
            DisposableHelper.dispose(this.otherObserver);
            if (getAndIncrement() == 0) {
                this.queue = null;
                this.singleItem = null;
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.mainDone = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (compareAndSet(0, 1)) {
                this.downstream.onNext(t11);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                getOrCreateQueue().offer(t11);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public void otherComplete() {
            this.otherState = 2;
            drain();
        }

        public void otherSuccess(T t11) {
            if (compareAndSet(0, 1)) {
                this.downstream.onNext(t11);
                this.otherState = 2;
            } else {
                this.singleItem = t11;
                this.otherState = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public void drainLoop() {
            InterfaceC34352g0<? super T> interfaceC34352g0 = this.downstream;
            int iAddAndGet = 1;
            while (!this.disposed) {
                if (this.error.get() != null) {
                    this.singleItem = null;
                    this.queue = null;
                    interfaceC34352g0.onError(this.error.terminate());
                    return;
                }
                int i11 = this.otherState;
                if (i11 == 1) {
                    T t11 = this.singleItem;
                    this.singleItem = null;
                    this.otherState = 2;
                    interfaceC34352g0.onNext(t11);
                    i11 = 2;
                }
                boolean z11 = this.mainDone;
                InterfaceC40190n<T> interfaceC40190n = this.queue;
                AbstractC0000a.b bVarPoll = interfaceC40190n != null ? interfaceC40190n.poll() : null;
                boolean z12 = bVarPoll == null;
                if (z11 && z12 && i11 == 2) {
                    this.queue = null;
                    interfaceC34352g0.onComplete();
                    return;
                } else if (z12) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    interfaceC34352g0.onNext(bVarPoll);
                }
            }
            this.singleItem = null;
            this.queue = null;
        }

        public InterfaceC40190n<T> getOrCreateQueue() {
            InterfaceC40190n<T> interfaceC40190n = this.queue;
            if (interfaceC40190n != null) {
                return interfaceC40190n;
            }
            C34772a c34772a = new C34772a(AbstractC34882z.bufferSize());
            this.queue = c34772a;
            return c34772a;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.mainDisposable.get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.error.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                DisposableHelper.dispose(this.otherObserver);
                drain();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.mainDisposable, interfaceC34340b);
        }

        public void otherError(Throwable th2) {
            if (!this.error.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                DisposableHelper.dispose(this.mainDisposable);
                drain();
            }
        }

        public MergeWithObserver(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.downstream = interfaceC34352g0;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(interfaceC34352g0);
        interfaceC34352g0.onSubscribe(mergeWithObserver);
        this.f131219a.subscribe(mergeWithObserver);
        this.f131062b.subscribe(mergeWithObserver.otherObserver);
    }

    public ObservableMergeWithMaybe(AbstractC34882z<T> abstractC34882z, InterfaceC34879w<? extends T> interfaceC34879w) {
        super(abstractC34882z);
        this.f131062b = interfaceC34879w;
    }
}
