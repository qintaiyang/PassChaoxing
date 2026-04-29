package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.observers.C34851l;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.AbstractC0000a;
import r40.InterfaceC39440o;
import t40.InterfaceC40186j;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableConcatMap<T, U> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> f130986b;

    /* renamed from: c */
    public final int f130987c;

    /* renamed from: d */
    public final ErrorMode f130988d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -6951100001833242599L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final InterfaceC34352g0<? super R> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> mapper;
        final DelayErrorInnerObserver<R> observer;
        InterfaceC40191o<T> queue;
        int sourceMode;
        final boolean tillTheEnd;
        InterfaceC34340b upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class DelayErrorInnerObserver<R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            final InterfaceC34352g0<? super R> downstream;
            final ConcatMapDelayErrorObserver<?, R> parent;

            @Override // io.reactivex.InterfaceC34352g0
            public void onComplete() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onError(Throwable th2) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                if (!concatMapDelayErrorObserver.error.addThrowable(th2)) {
                    C41128a.m166350Y(th2);
                    return;
                }
                if (!concatMapDelayErrorObserver.tillTheEnd) {
                    concatMapDelayErrorObserver.upstream.dispose();
                }
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onNext(R r11) {
                this.downstream.onNext(r11);
            }

            public DelayErrorInnerObserver(InterfaceC34352g0<? super R> interfaceC34352g0, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.downstream = interfaceC34352g0;
                this.parent = concatMapDelayErrorObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.replace(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.observer.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.error.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                drain();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.sourceMode == 0) {
                this.queue.offer(t11);
            }
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                if (interfaceC34340b instanceof InterfaceC40186j) {
                    InterfaceC40186j interfaceC40186j = (InterfaceC40186j) interfaceC34340b;
                    int iRequestFusion = interfaceC40186j.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40186j;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40186j;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C34772a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        public ConcatMapDelayErrorObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
            this.bufferSize = i11;
            this.tillTheEnd = z11;
            this.observer = new DelayErrorInnerObserver<>(interfaceC34352g0, this);
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
                InterfaceC40191o<T> interfaceC40191o = this.queue;
                AtomicThrowable atomicThrowable = this.error;
                while (true) {
                    if (!this.active) {
                        if (this.cancelled) {
                            interfaceC40191o.clear();
                            return;
                        }
                        if (!this.tillTheEnd && atomicThrowable.get() != null) {
                            interfaceC40191o.clear();
                            this.cancelled = true;
                            interfaceC34352g0.onError(atomicThrowable.terminate());
                            return;
                        }
                        boolean z12 = this.done;
                        try {
                            T tPoll = interfaceC40191o.poll();
                            if (tPoll == null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z12 && z11) {
                                this.cancelled = true;
                                Throwable thTerminate = atomicThrowable.terminate();
                                if (thTerminate != null) {
                                    interfaceC34352g0.onError(thTerminate);
                                    return;
                                } else {
                                    interfaceC34352g0.onComplete();
                                    return;
                                }
                            }
                            if (!z11) {
                                try {
                                    InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.mapper.apply(tPoll), "The mapper returned a null ObservableSource");
                                    if (interfaceC34344e0 instanceof Callable) {
                                        try {
                                            AbstractC0000a.a aVar = (Object) ((Callable) interfaceC34344e0).call();
                                            if (aVar != null && !this.cancelled) {
                                                interfaceC34352g0.onNext(aVar);
                                            }
                                        } catch (Throwable th2) {
                                            C34348a.m137958b(th2);
                                            atomicThrowable.addThrowable(th2);
                                        }
                                    } else {
                                        this.active = true;
                                        interfaceC34344e0.subscribe(this.observer);
                                    }
                                } catch (Throwable th3) {
                                    C34348a.m137958b(th3);
                                    this.cancelled = true;
                                    this.upstream.dispose();
                                    interfaceC40191o.clear();
                                    atomicThrowable.addThrowable(th3);
                                    interfaceC34352g0.onError(atomicThrowable.terminate());
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            C34348a.m137958b(th4);
                            this.cancelled = true;
                            this.upstream.dispose();
                            atomicThrowable.addThrowable(th4);
                            interfaceC34352g0.onError(atomicThrowable.terminate());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SourceObserver<T, U> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = 8828587559905699186L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean disposed;
        volatile boolean done;
        final InterfaceC34352g0<? super U> downstream;
        int fusionMode;
        final InnerObserver<U> inner;
        final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> mapper;
        InterfaceC40191o<T> queue;
        InterfaceC34340b upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class InnerObserver<U> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<U> {
            private static final long serialVersionUID = -7449079488798789337L;
            final InterfaceC34352g0<? super U> downstream;
            final SourceObserver<?, ?> parent;

            @Override // io.reactivex.InterfaceC34352g0
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onError(Throwable th2) {
                this.parent.dispose();
                this.downstream.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onNext(U u11) {
                this.downstream.onNext(u11);
            }

            public InnerObserver(InterfaceC34352g0<? super U> interfaceC34352g0, SourceObserver<?, ?> sourceObserver) {
                this.downstream = interfaceC34352g0;
                this.parent = sourceObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.replace(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.disposed = true;
            this.inner.dispose();
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void innerComplete() {
            this.active = false;
            drain();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            dispose();
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (this.fusionMode == 0) {
                this.queue.offer(t11);
            }
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                if (interfaceC34340b instanceof InterfaceC40186j) {
                    InterfaceC40186j interfaceC40186j = (InterfaceC40186j) interfaceC34340b;
                    int iRequestFusion = interfaceC40186j.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC40186j;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC40186j;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C34772a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        public SourceObserver(InterfaceC34352g0<? super U> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, int i11) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
            this.bufferSize = i11;
            this.inner = new InnerObserver<>(interfaceC34352g0, this);
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                while (!this.disposed) {
                    if (!this.active) {
                        boolean z12 = this.done;
                        try {
                            T tPoll = this.queue.poll();
                            if (tPoll == null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z12 && z11) {
                                this.disposed = true;
                                this.downstream.onComplete();
                                return;
                            } else if (!z11) {
                                try {
                                    InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.mapper.apply(tPoll), "The mapper returned a null ObservableSource");
                                    this.active = true;
                                    interfaceC34344e0.subscribe(this.inner);
                                } catch (Throwable th2) {
                                    C34348a.m137958b(th2);
                                    dispose();
                                    this.queue.clear();
                                    this.downstream.onError(th2);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            C34348a.m137958b(th3);
                            dispose();
                            this.queue.clear();
                            this.downstream.onError(th3);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.queue.clear();
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        if (ObservableScalarXMap.m138342b(this.f131219a, interfaceC34352g0, this.f130986b)) {
            return;
        }
        if (this.f130988d == ErrorMode.IMMEDIATE) {
            this.f131219a.subscribe(new SourceObserver(new C34851l(interfaceC34352g0), this.f130986b, this.f130987c));
        } else {
            this.f131219a.subscribe(new ConcatMapDelayErrorObserver(interfaceC34352g0, this.f130986b, this.f130987c, this.f130988d == ErrorMode.END));
        }
    }

    public ObservableConcatMap(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, int i11, ErrorMode errorMode) {
        super(interfaceC34344e0);
        this.f130986b = interfaceC39440o;
        this.f130988d = errorMode;
        this.f130987c = Math.max(8, i11);
    }
}
