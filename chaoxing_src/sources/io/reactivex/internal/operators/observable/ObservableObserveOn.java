package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.schedulers.C34791l;
import p40.InterfaceC38910f;
import t40.InterfaceC40186j;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableObserveOn<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final AbstractC34354h0 f131064b;

    /* renamed from: c */
    public final boolean f131065c;

    /* renamed from: d */
    public final int f131066d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements InterfaceC34352g0<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final int bufferSize;
        final boolean delayError;
        volatile boolean disposed;
        volatile boolean done;
        final InterfaceC34352g0<? super T> downstream;
        Throwable error;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        boolean outputFused;
        InterfaceC40191o<T> queue;
        int sourceMode;
        InterfaceC34340b upstream;
        final AbstractC34354h0.c worker;

        public void drainFused() {
            int iAddAndGet = 1;
            while (!this.disposed) {
                boolean z11 = this.done;
                Throwable th2 = this.error;
                if (!this.delayError && z11 && th2 != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (z11) {
                    this.disposed = true;
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        this.downstream.onError(th3);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        public ObserveOnObserver(InterfaceC34352g0<? super T> interfaceC34352g0, AbstractC34354h0.c cVar, boolean z11, int i11) {
            this.downstream = interfaceC34352g0;
            this.worker = cVar;
            this.delayError = z11;
            this.bufferSize = i11;
        }

        public boolean checkTerminated(boolean z11, boolean z12, InterfaceC34352g0<? super T> interfaceC34352g0) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            }
            if (!z11) {
                return false;
            }
            Throwable th2 = this.error;
            if (this.delayError) {
                if (!z12) {
                    return false;
                }
                this.disposed = true;
                if (th2 != null) {
                    interfaceC34352g0.onError(th2);
                } else {
                    interfaceC34352g0.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            if (th2 != null) {
                this.disposed = true;
                this.queue.clear();
                interfaceC34352g0.onError(th2);
                this.worker.dispose();
                return true;
            }
            if (!z12) {
                return false;
            }
            this.disposed = true;
            interfaceC34352g0.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            if (r3 != 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainNormal() {
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            InterfaceC34352g0<? super T> interfaceC34352g0 = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, interfaceC40191o.isEmpty(), interfaceC34352g0)) {
                while (true) {
                    boolean z11 = this.done;
                    try {
                        T tPoll = interfaceC40191o.poll();
                        boolean z12 = tPoll == null;
                        if (checkTerminated(z11, z12, interfaceC34352g0)) {
                            return;
                        }
                        if (z12) {
                            break;
                        } else {
                            interfaceC34352g0.onNext(tPoll);
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        this.disposed = true;
                        this.upstream.dispose();
                        interfaceC40191o.clear();
                        interfaceC34352g0.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            schedule();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            schedule();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(t11);
            }
            schedule();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                if (interfaceC34340b instanceof InterfaceC40186j) {
                    InterfaceC40186j interfaceC40186j = (InterfaceC40186j) interfaceC34340b;
                    int iRequestFusion = interfaceC40186j.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40186j;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        schedule();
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

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            return this.queue.poll();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        AbstractC34354h0 abstractC34354h0 = this.f131064b;
        if (abstractC34354h0 instanceof C34791l) {
            this.f131219a.subscribe(interfaceC34352g0);
        } else {
            this.f131219a.subscribe(new ObserveOnObserver(interfaceC34352g0, abstractC34354h0.mo137964d(), this.f131065c, this.f131066d));
        }
    }

    public ObservableObserveOn(InterfaceC34344e0<T> interfaceC34344e0, AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        super(interfaceC34344e0);
        this.f131064b = abstractC34354h0;
        this.f131065c = z11;
        this.f131066d = i11;
    }
}
