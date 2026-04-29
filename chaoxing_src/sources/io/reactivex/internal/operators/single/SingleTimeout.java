package io.reactivex.internal.operators.single;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleTimeout<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131784a;

    /* renamed from: b */
    public final long f131785b;

    /* renamed from: c */
    public final TimeUnit f131786c;

    /* renamed from: d */
    public final AbstractC34354h0 f131787d;

    /* renamed from: e */
    public final InterfaceC34832o0<? extends T> f131788e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class TimeoutMainObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, Runnable, InterfaceC34340b {
        private static final long serialVersionUID = 37497744973048446L;
        final InterfaceC34826l0<? super T> downstream;
        final TimeoutFallbackObserver<T> fallback;
        InterfaceC34832o0<? extends T> other;
        final long timeout;
        final TimeUnit unit;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicReference<InterfaceC34340b> task = new AtomicReference<>();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class TimeoutFallbackObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T> {
            private static final long serialVersionUID = 2071387740092105509L;
            final InterfaceC34826l0<? super T> downstream;

            @Override // io.reactivex.InterfaceC34826l0
            public void onError(Throwable th2) {
                this.downstream.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSuccess(T t11) {
                this.downstream.onSuccess(t11);
            }

            public TimeoutFallbackObserver(InterfaceC34826l0<? super T> interfaceC34826l0) {
                this.downstream = interfaceC34826l0;
            }

            @Override // io.reactivex.InterfaceC34826l0
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        public TimeoutMainObserver(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC34832o0<? extends T> interfaceC34832o0, long j11, TimeUnit timeUnit) {
            this.downstream = interfaceC34826l0;
            this.other = interfaceC34832o0;
            this.timeout = j11;
            this.unit = timeUnit;
            if (interfaceC34832o0 != null) {
                this.fallback = new TimeoutFallbackObserver<>(interfaceC34826l0);
            } else {
                this.fallback = null;
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
            DisposableHelper.dispose(this.task);
            TimeoutFallbackObserver<T> timeoutFallbackObserver = this.fallback;
            if (timeoutFallbackObserver != null) {
                DisposableHelper.dispose(timeoutFallbackObserver);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper && compareAndSet(interfaceC34340b, disposableHelper)) {
                DisposableHelper.dispose(this.task);
                this.downstream.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper && compareAndSet(interfaceC34340b, disposableHelper)) {
                DisposableHelper.dispose(this.task);
                this.downstream.onSuccess(t11);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper && compareAndSet(interfaceC34340b, disposableHelper)) {
                if (interfaceC34340b != null) {
                    interfaceC34340b.dispose();
                }
                InterfaceC34832o0<? extends T> interfaceC34832o0 = this.other;
                if (interfaceC34832o0 == null) {
                    this.downstream.onError(new TimeoutException(ExceptionHelper.m138446e(this.timeout, this.unit)));
                } else {
                    this.other = null;
                    interfaceC34832o0.mo138075d(this.fallback);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        TimeoutMainObserver timeoutMainObserver = new TimeoutMainObserver(interfaceC34826l0, this.f131788e, this.f131785b, this.f131786c);
        interfaceC34826l0.onSubscribe(timeoutMainObserver);
        DisposableHelper.replace(timeoutMainObserver.task, this.f131787d.mo137967g(timeoutMainObserver, this.f131785b, this.f131786c));
        this.f131784a.mo138075d(timeoutMainObserver);
    }

    public SingleTimeout(InterfaceC34832o0<T> interfaceC34832o0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, InterfaceC34832o0<? extends T> interfaceC34832o02) {
        this.f131784a = interfaceC34832o0;
        this.f131785b = j11;
        this.f131786c = timeUnit;
        this.f131787d = abstractC34354h0;
        this.f131788e = interfaceC34832o02;
    }
}
