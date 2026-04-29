package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C34851l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableThrottleFirstTimed<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f131166b;

    /* renamed from: c */
    public final TimeUnit f131167c;

    /* renamed from: d */
    public final AbstractC34354h0 f131168d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class DebounceTimedObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 786994795061867455L;
        boolean done;
        final InterfaceC34352g0<? super T> downstream;
        volatile boolean gate;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final long timeout;
        final TimeUnit unit;
        InterfaceC34340b upstream;
        final AbstractC34354h0.c worker;

        public DebounceTimedObserver(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0.c cVar) {
            this.downstream = interfaceC34352g0;
            this.timeout = j11;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.dispose();
            this.worker.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.worker.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            this.downstream.onError(th2);
            this.worker.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.gate || this.done) {
                return;
            }
            this.gate = true;
            this.downstream.onNext(t11);
            InterfaceC34340b interfaceC34340b = get();
            if (interfaceC34340b != null) {
                interfaceC34340b.dispose();
            }
            DisposableHelper.replace(this, this.worker.schedule(this, this.timeout, this.unit));
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.gate = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new DebounceTimedObserver(new C34851l(interfaceC34352g0), this.f131166b, this.f131167c, this.f131168d.mo137964d()));
    }

    public ObservableThrottleFirstTimed(InterfaceC34344e0<T> interfaceC34344e0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        super(interfaceC34344e0);
        this.f131166b = j11;
        this.f131167c = timeUnit;
        this.f131168d = abstractC34354h0;
    }
}
