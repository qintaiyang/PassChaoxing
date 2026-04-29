package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final Callable<U> f130965b;

    /* renamed from: c */
    public final InterfaceC34344e0<? extends Open> f130966c;

    /* renamed from: d */
    public final InterfaceC39440o<? super Open, ? extends InterfaceC34344e0<? extends Close>> f130967d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BufferBoundaryObserver<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -8466418554264089604L;
        final InterfaceC39440o<? super Open, ? extends InterfaceC34344e0<? extends Close>> bufferClose;
        final InterfaceC34344e0<? extends Open> bufferOpen;
        final Callable<C> bufferSupplier;
        volatile boolean cancelled;
        volatile boolean done;
        final InterfaceC34352g0<? super C> downstream;
        long index;
        final C34772a<C> queue = new C34772a<>(AbstractC34882z.bufferSize());
        final C34339a observers = new C34339a();
        final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();
        Map<Long, C> buffers = new LinkedHashMap();
        final AtomicThrowable errors = new AtomicThrowable();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class BufferOpenObserver<Open> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<Open>, InterfaceC34340b {
            private static final long serialVersionUID = -8498650778633225126L;
            final BufferBoundaryObserver<?, ?, Open, ?> parent;

            @Override // io.reactivex.InterfaceC34352g0
            public void onComplete() {
                lazySet(DisposableHelper.DISPOSED);
                this.parent.openComplete(this);
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onError(Throwable th2) {
                lazySet(DisposableHelper.DISPOSED);
                this.parent.boundaryError(this, th2);
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onNext(Open open) {
                this.parent.open(open);
            }

            public BufferOpenObserver(BufferBoundaryObserver<?, ?, Open, ?> bufferBoundaryObserver) {
                this.parent = bufferBoundaryObserver;
            }

            @Override // io.reactivex.disposables.InterfaceC34340b
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.disposables.InterfaceC34340b
            public boolean isDisposed() {
                if (get() == DisposableHelper.DISPOSED) {
                    return true;
                }
                return false;
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            synchronized (this) {
                try {
                    Map<Long, C> map = this.buffers;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        it.next().add(t11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void boundaryError(InterfaceC34340b interfaceC34340b, Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            this.observers.mo137939b(interfaceC34340b);
            onError(th2);
        }

        public void close(BufferCloseObserver<T, C> bufferCloseObserver, long j11) {
            boolean z11;
            this.observers.mo137939b(bufferCloseObserver);
            if (this.observers.m137944g() == 0) {
                DisposableHelper.dispose(this.upstream);
                z11 = true;
            } else {
                z11 = false;
            }
            synchronized (this) {
                try {
                    Map<Long, C> map = this.buffers;
                    if (map == null) {
                        return;
                    }
                    this.queue.offer(map.remove(Long.valueOf(j11)));
                    if (z11) {
                        this.done = true;
                    }
                    drain();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (DisposableHelper.dispose(this.upstream)) {
                this.cancelled = true;
                this.observers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                if (getAndIncrement() != 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.observers.dispose();
            synchronized (this) {
                try {
                    Map<Long, C> map = this.buffers;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        this.queue.offer(it.next());
                    }
                    this.buffers = null;
                    this.done = true;
                    drain();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            this.observers.dispose();
            synchronized (this) {
                this.buffers = null;
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this.upstream, interfaceC34340b)) {
                BufferOpenObserver bufferOpenObserver = new BufferOpenObserver(this);
                this.observers.mo137940c(bufferOpenObserver);
                this.bufferOpen.subscribe(bufferOpenObserver);
            }
        }

        public void open(Open open) {
            try {
                Collection collection = (Collection) C34394a.m138170g(this.bufferSupplier.call(), "The bufferSupplier returned a null Collection");
                InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.bufferClose.apply(open), "The bufferClose returned a null ObservableSource");
                long j11 = this.index;
                this.index = 1 + j11;
                synchronized (this) {
                    try {
                        Map<Long, C> map = this.buffers;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j11), collection);
                        BufferCloseObserver bufferCloseObserver = new BufferCloseObserver(this, j11);
                        this.observers.mo137940c(bufferCloseObserver);
                        interfaceC34344e0.subscribe(bufferCloseObserver);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                DisposableHelper.dispose(this.upstream);
                onError(th3);
            }
        }

        public void openComplete(BufferOpenObserver<Open> bufferOpenObserver) {
            this.observers.mo137939b(bufferOpenObserver);
            if (this.observers.m137944g() == 0) {
                DisposableHelper.dispose(this.upstream);
                this.done = true;
                drain();
            }
        }

        public BufferBoundaryObserver(InterfaceC34352g0<? super C> interfaceC34352g0, InterfaceC34344e0<? extends Open> interfaceC34344e0, InterfaceC39440o<? super Open, ? extends InterfaceC34344e0<? extends Close>> interfaceC39440o, Callable<C> callable) {
            this.downstream = interfaceC34352g0;
            this.bufferSupplier = callable;
            this.bufferOpen = interfaceC34344e0;
            this.bufferClose = interfaceC39440o;
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                InterfaceC34352g0<? super C> interfaceC34352g0 = this.downstream;
                C34772a<C> c34772a = this.queue;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    boolean z12 = this.done;
                    if (z12 && this.errors.get() != null) {
                        c34772a.clear();
                        interfaceC34352g0.onError(this.errors.terminate());
                        return;
                    }
                    C cPoll = c34772a.poll();
                    if (cPoll == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z12 && z11) {
                        interfaceC34352g0.onComplete();
                        return;
                    } else if (z11) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        interfaceC34352g0.onNext(cPoll);
                    }
                }
                c34772a.clear();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BufferCloseObserver<T, C extends Collection<? super T>> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<Object>, InterfaceC34340b {
        private static final long serialVersionUID = -8498650778633225126L;
        final long index;
        final BufferBoundaryObserver<T, C, ?, ?> parent;

        public BufferCloseObserver(BufferBoundaryObserver<T, C, ?, ?> bufferBoundaryObserver, long j11) {
            this.parent = bufferBoundaryObserver;
            this.index = j11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == DisposableHelper.DISPOSED) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper) {
                lazySet(disposableHelper);
                this.parent.close(this, this.index);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper) {
                lazySet(disposableHelper);
                this.parent.boundaryError(this, th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper) {
                lazySet(disposableHelper);
                interfaceC34340b.dispose();
                this.parent.close(this, this.index);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(interfaceC34352g0, this.f130966c, this.f130967d, this.f130965b);
        interfaceC34352g0.onSubscribe(bufferBoundaryObserver);
        this.f131219a.subscribe(bufferBoundaryObserver);
    }

    public ObservableBufferBoundary(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<? extends Open> interfaceC34344e02, InterfaceC39440o<? super Open, ? extends InterfaceC34344e0<? extends Close>> interfaceC39440o, Callable<U> callable) {
        super(interfaceC34344e0);
        this.f130966c = interfaceC34344e02;
        this.f130967d = interfaceC39440o;
        this.f130965b = callable;
    }
}
