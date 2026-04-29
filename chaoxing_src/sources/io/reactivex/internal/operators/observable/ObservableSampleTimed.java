package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C34851l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableSampleTimed<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f131117b;

    /* renamed from: c */
    public final TimeUnit f131118c;

    /* renamed from: d */
    public final AbstractC34354h0 f131119d;

    /* renamed from: e */
    public final boolean f131120e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SampleTimedEmitLast<T> extends SampleTimedObserver<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        final AtomicInteger wip;

        @Override // java.lang.Runnable
        public void run() {
            if (this.wip.incrementAndGet() == 2) {
                emit();
                if (this.wip.decrementAndGet() == 0) {
                    this.downstream.onComplete();
                }
            }
        }

        public SampleTimedEmitLast(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            super(interfaceC34352g0, j11, timeUnit, abstractC34354h0);
            this.wip = new AtomicInteger(1);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        public void complete() {
            emit();
            if (this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SampleTimedNoLast<T> extends SampleTimedObserver<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        public void complete() {
            this.downstream.onComplete();
        }

        public SampleTimedNoLast(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            super(interfaceC34352g0, j11, timeUnit, abstractC34354h0);
        }

        @Override // java.lang.Runnable
        public void run() {
            emit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class SampleTimedObserver<T> extends AtomicReference<T> implements InterfaceC34352g0<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        final InterfaceC34352g0<? super T> downstream;
        final long period;
        final AbstractC34354h0 scheduler;
        final TimeUnit unit;
        InterfaceC34340b upstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicReference<InterfaceC34340b> timer = new AtomicReference<>();

        public abstract void complete();

        public void emit() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.downstream.onNext(andSet);
            }
        }

        public SampleTimedObserver(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.downstream = interfaceC34352g0;
            this.period = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        public void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
                AbstractC34354h0 abstractC34354h0 = this.scheduler;
                long j11 = this.period;
                DisposableHelper.replace(this.timer, abstractC34354h0.mo137968h(this, j11, j11, this.unit));
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            cancelTimer();
            this.upstream.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            cancelTimer();
            complete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            cancelTimer();
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            lazySet(t11);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34851l c34851l = new C34851l(interfaceC34352g0);
        if (this.f131120e) {
            this.f131219a.subscribe(new SampleTimedEmitLast(c34851l, this.f131117b, this.f131118c, this.f131119d));
        } else {
            this.f131219a.subscribe(new SampleTimedNoLast(c34851l, this.f131117b, this.f131118c, this.f131119d));
        }
    }

    public ObservableSampleTimed(InterfaceC34344e0<T> interfaceC34344e0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        super(interfaceC34344e0);
        this.f131117b = j11;
        this.f131118c = timeUnit;
        this.f131119d = abstractC34354h0;
        this.f131120e = z11;
    }
}
