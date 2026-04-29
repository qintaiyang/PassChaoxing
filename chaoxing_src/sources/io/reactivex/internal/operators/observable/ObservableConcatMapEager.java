package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.observers.InterfaceC34404j;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import r40.InterfaceC39440o;
import t40.InterfaceC40186j;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableConcatMapEager<T, R> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> f130989b;

    /* renamed from: c */
    public final ErrorMode f130990c;

    /* renamed from: d */
    public final int f130991d;

    /* renamed from: e */
    public final int f130992e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b, InterfaceC34404j<R> {
        private static final long serialVersionUID = 8080567949447303262L;
        int activeCount;
        volatile boolean cancelled;
        InnerQueuedObserver<R> current;
        volatile boolean done;
        final InterfaceC34352g0<? super R> downstream;
        final ErrorMode errorMode;
        final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> mapper;
        final int maxConcurrency;
        final int prefetch;
        InterfaceC40191o<T> queue;
        int sourceMode;
        InterfaceC34340b upstream;
        final AtomicThrowable error = new AtomicThrowable();
        final ArrayDeque<InnerQueuedObserver<R>> observers = new ArrayDeque<>();

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            drainAndDispose();
        }

        public void disposeAll() {
            InnerQueuedObserver<R> innerQueuedObserver = this.current;
            if (innerQueuedObserver != null) {
                innerQueuedObserver.dispose();
            }
            while (true) {
                InnerQueuedObserver<R> innerQueuedObserverPoll = this.observers.poll();
                if (innerQueuedObserverPoll == null) {
                    return;
                } else {
                    innerQueuedObserverPoll.dispose();
                }
            }
        }

        @Override // io.reactivex.internal.observers.InterfaceC34404j
        public void innerError(InnerQueuedObserver<R> innerQueuedObserver, Throwable th2) {
            if (!this.error.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.upstream.dispose();
            }
            innerQueuedObserver.setDone();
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
                this.queue = new C34772a(this.prefetch);
                this.downstream.onSubscribe(this);
            }
        }

        public ConcatMapEagerMainObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11, int i12, ErrorMode errorMode) {
            this.downstream = interfaceC34352g0;
            this.mapper = interfaceC39440o;
            this.maxConcurrency = i11;
            this.prefetch = i12;
            this.errorMode = errorMode;
        }

        @Override // io.reactivex.internal.observers.InterfaceC34404j
        public void drain() {
            R rPoll;
            boolean z11;
            boolean z12;
            if (getAndIncrement() == 0) {
                InterfaceC40191o<T> interfaceC40191o = this.queue;
                ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.observers;
                InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
                ErrorMode errorMode = this.errorMode;
                int iAddAndGet = 1;
                while (true) {
                    int i11 = this.activeCount;
                    while (i11 != this.maxConcurrency) {
                        if (this.cancelled) {
                            interfaceC40191o.clear();
                            disposeAll();
                            return;
                        }
                        if (errorMode == ErrorMode.IMMEDIATE && this.error.get() != null) {
                            interfaceC40191o.clear();
                            disposeAll();
                            interfaceC34352g0.onError(this.error.terminate());
                            return;
                        }
                        try {
                            T tPoll = interfaceC40191o.poll();
                            if (tPoll == null) {
                                break;
                            }
                            InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.mapper.apply(tPoll), "The mapper returned a null ObservableSource");
                            InnerQueuedObserver<R> innerQueuedObserver = new InnerQueuedObserver<>(this, this.prefetch);
                            arrayDeque.offer(innerQueuedObserver);
                            interfaceC34344e0.subscribe(innerQueuedObserver);
                            i11++;
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            this.upstream.dispose();
                            interfaceC40191o.clear();
                            disposeAll();
                            this.error.addThrowable(th2);
                            interfaceC34352g0.onError(this.error.terminate());
                            return;
                        }
                    }
                    this.activeCount = i11;
                    if (this.cancelled) {
                        interfaceC40191o.clear();
                        disposeAll();
                        return;
                    }
                    if (errorMode == ErrorMode.IMMEDIATE && this.error.get() != null) {
                        interfaceC40191o.clear();
                        disposeAll();
                        interfaceC34352g0.onError(this.error.terminate());
                        return;
                    }
                    InnerQueuedObserver<R> innerQueuedObserver2 = this.current;
                    if (innerQueuedObserver2 == null) {
                        if (errorMode == ErrorMode.BOUNDARY && this.error.get() != null) {
                            interfaceC40191o.clear();
                            disposeAll();
                            interfaceC34352g0.onError(this.error.terminate());
                            return;
                        }
                        boolean z13 = this.done;
                        InnerQueuedObserver<R> innerQueuedObserverPoll = arrayDeque.poll();
                        if (innerQueuedObserverPoll == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z13 && z12) {
                            if (this.error.get() != null) {
                                interfaceC40191o.clear();
                                disposeAll();
                                interfaceC34352g0.onError(this.error.terminate());
                                return;
                            }
                            interfaceC34352g0.onComplete();
                            return;
                        }
                        if (!z12) {
                            this.current = innerQueuedObserverPoll;
                        }
                        innerQueuedObserver2 = innerQueuedObserverPoll;
                    }
                    if (innerQueuedObserver2 != null) {
                        InterfaceC40191o<R> interfaceC40191oQueue = innerQueuedObserver2.queue();
                        while (!this.cancelled) {
                            boolean zIsDone = innerQueuedObserver2.isDone();
                            if (errorMode == ErrorMode.IMMEDIATE && this.error.get() != null) {
                                interfaceC40191o.clear();
                                disposeAll();
                                interfaceC34352g0.onError(this.error.terminate());
                                return;
                            }
                            try {
                                rPoll = interfaceC40191oQueue.poll();
                                if (rPoll == null) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            } catch (Throwable th3) {
                                C34348a.m137958b(th3);
                                this.error.addThrowable(th3);
                                this.current = null;
                                this.activeCount--;
                            }
                            if (zIsDone && z11) {
                                this.current = null;
                                this.activeCount--;
                            } else if (!z11) {
                                interfaceC34352g0.onNext(rPoll);
                            }
                        }
                        interfaceC40191o.clear();
                        disposeAll();
                        return;
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        public void drainAndDispose() {
            if (getAndIncrement() == 0) {
                do {
                    this.queue.clear();
                    disposeAll();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // io.reactivex.internal.observers.InterfaceC34404j
        public void innerComplete(InnerQueuedObserver<R> innerQueuedObserver) {
            innerQueuedObserver.setDone();
            drain();
        }

        @Override // io.reactivex.internal.observers.InterfaceC34404j
        public void innerNext(InnerQueuedObserver<R> innerQueuedObserver, R r11) {
            innerQueuedObserver.queue().offer(r11);
            drain();
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        this.f131219a.subscribe(new ConcatMapEagerMainObserver(interfaceC34352g0, this.f130989b, this.f130991d, this.f130992e, this.f130990c));
    }

    public ObservableConcatMapEager(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, ErrorMode errorMode, int i11, int i12) {
        super(interfaceC34344e0);
        this.f130989b = interfaceC39440o;
        this.f130990c = errorMode;
        this.f130991d = i11;
        this.f130992e = i12;
    }
}
