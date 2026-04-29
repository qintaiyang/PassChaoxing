package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableTimeoutTimed<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f131176b;

    /* renamed from: c */
    public final TimeUnit f131177c;

    /* renamed from: d */
    public final AbstractC34354h0 f131178d;

    /* renamed from: e */
    public final InterfaceC34344e0<? extends T> f131179e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimeoutFallbackObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34340b, InterfaceC34644b {
        private static final long serialVersionUID = 3764492702657003550L;
        final InterfaceC34352g0<? super T> downstream;
        InterfaceC34344e0<? extends T> fallback;
        final long timeout;
        final TimeUnit unit;
        final AbstractC34354h0.c worker;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicLong index = new AtomicLong();
        final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
            this.worker.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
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
            this.worker.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            long j11 = this.index.get();
            if (j11 != Long.MAX_VALUE) {
                long j12 = 1 + j11;
                if (this.index.compareAndSet(j11, j12)) {
                    this.task.get().dispose();
                    this.downstream.onNext(t11);
                    startTimeout(j12);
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
                interfaceC34344e0.subscribe(new C34643a(this.downstream, this));
                this.worker.dispose();
            }
        }

        public void startTimeout(long j11) {
            this.task.replace(this.worker.schedule(new RunnableC34645c(j11, this), this.timeout, this.unit));
        }

        public TimeoutFallbackObserver(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0.c cVar, InterfaceC34344e0<? extends T> interfaceC34344e0) {
            this.downstream = interfaceC34352g0;
            this.timeout = j11;
            this.unit = timeUnit;
            this.worker = cVar;
            this.fallback = interfaceC34344e0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimeoutObserver<T> extends AtomicLong implements InterfaceC34352g0<T>, InterfaceC34340b, InterfaceC34644b {
        private static final long serialVersionUID = 3764492702657003550L;
        final InterfaceC34352g0<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final AbstractC34354h0.c worker;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.worker.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.upstream, interfaceC34340b);
        }

        public void startTimeout(long j11) {
            this.task.replace(this.worker.schedule(new RunnableC34645c(j11, this), this.timeout, this.unit));
        }

        public TimeoutObserver(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0.c cVar) {
            this.downstream = interfaceC34352g0;
            this.timeout = j11;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            long j11 = get();
            if (j11 != Long.MAX_VALUE) {
                long j12 = 1 + j11;
                if (compareAndSet(j11, j12)) {
                    this.task.get().dispose();
                    this.downstream.onNext(t11);
                    startTimeout(j12);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(th2);
                this.worker.dispose();
                return;
            }
            C41128a.m166350Y(th2);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.InterfaceC34644b
        public void onTimeout(long j11) {
            if (compareAndSet(j11, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(new TimeoutException(ExceptionHelper.m138446e(this.timeout, this.unit)));
                this.worker.dispose();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableTimeoutTimed$a */
    public static final class C34643a<T> implements InterfaceC34352g0<T> {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131180a;

        /* renamed from: b */
        public final AtomicReference<InterfaceC34340b> f131181b;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131180a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131180a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131180a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this.f131181b, interfaceC34340b);
        }

        public C34643a(InterfaceC34352g0<? super T> interfaceC34352g0, AtomicReference<InterfaceC34340b> atomicReference) {
            this.f131180a = interfaceC34352g0;
            this.f131181b = atomicReference;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableTimeoutTimed$b */
    public interface InterfaceC34644b {
        void onTimeout(long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.ObservableTimeoutTimed$c */
    public static final class RunnableC34645c implements Runnable {
        final long idx;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final InterfaceC34644b parent;

        public RunnableC34645c(long j11, InterfaceC34644b interfaceC34644b) {
            this.idx = j11;
            this.parent = interfaceC34644b;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.parent.onTimeout(this.idx);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        if (this.f131179e == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(interfaceC34352g0, this.f131176b, this.f131177c, this.f131178d.mo137964d());
            interfaceC34352g0.onSubscribe(timeoutObserver);
            timeoutObserver.startTimeout(0L);
            this.f131219a.subscribe(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(interfaceC34352g0, this.f131176b, this.f131177c, this.f131178d.mo137964d(), this.f131179e);
        interfaceC34352g0.onSubscribe(timeoutFallbackObserver);
        timeoutFallbackObserver.startTimeout(0L);
        this.f131219a.subscribe(timeoutFallbackObserver);
    }

    public ObservableTimeoutTimed(AbstractC34882z<T> abstractC34882z, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, InterfaceC34344e0<? extends T> interfaceC34344e0) {
        super(abstractC34882z);
        this.f131176b = j11;
        this.f131177c = timeUnit;
        this.f131178d = abstractC34354h0;
        this.f131179e = interfaceC34344e0;
    }
}
