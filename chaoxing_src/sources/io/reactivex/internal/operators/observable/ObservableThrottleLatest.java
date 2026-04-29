package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableThrottleLatest<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f131169b;

    /* renamed from: c */
    public final TimeUnit f131170c;

    /* renamed from: d */
    public final AbstractC34354h0 f131171d;

    /* renamed from: e */
    public final boolean f131172e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ThrottleLatestObserver<T> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = -8296689127439125014L;
        volatile boolean cancelled;
        volatile boolean done;
        final InterfaceC34352g0<? super T> downstream;
        final boolean emitLast;
        Throwable error;
        final long timeout;
        volatile boolean timerFired;
        boolean timerRunning;
        final TimeUnit unit;
        InterfaceC34340b upstream;
        final AbstractC34354h0.c worker;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicReference<T> latest = new AtomicReference<>();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (getAndIncrement() == 0) {
                this.latest.lazySet(null);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            drain();
        }

        public ThrottleLatestObserver(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0.c cVar, boolean z11) {
            this.downstream = interfaceC34352g0;
            this.timeout = j11;
            this.unit = timeUnit;
            this.worker = cVar;
            this.emitLast = z11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.latest.set(t11);
            drain();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                AtomicReference<T> atomicReference = this.latest;
                InterfaceC34352g0<? super T> interfaceC34352g0 = this.downstream;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    boolean z12 = this.done;
                    if (z12 && this.error != null) {
                        atomicReference.lazySet(null);
                        interfaceC34352g0.onError(this.error);
                        this.worker.dispose();
                        return;
                    }
                    if (atomicReference.get() == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z12) {
                        T andSet = atomicReference.getAndSet(null);
                        if (!z11 && this.emitLast) {
                            interfaceC34352g0.onNext(andSet);
                        }
                        interfaceC34352g0.onComplete();
                        this.worker.dispose();
                        return;
                    }
                    if (z11) {
                        if (this.timerFired) {
                            this.timerRunning = false;
                            this.timerFired = false;
                        }
                    } else if (!this.timerRunning || this.timerFired) {
                        interfaceC34352g0.onNext(atomicReference.getAndSet(null));
                        this.timerFired = false;
                        this.timerRunning = true;
                        this.worker.schedule(this, this.timeout, this.unit);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                atomicReference.lazySet(null);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.timerFired = true;
            drain();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new ThrottleLatestObserver(interfaceC34352g0, this.f131169b, this.f131170c, this.f131171d.mo137964d(), this.f131172e));
    }

    public ObservableThrottleLatest(AbstractC34882z<T> abstractC34882z, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        super(abstractC34882z);
        this.f131169b = j11;
        this.f131170c = timeUnit;
        this.f131171d = abstractC34354h0;
        this.f131172e = z11;
    }
}
