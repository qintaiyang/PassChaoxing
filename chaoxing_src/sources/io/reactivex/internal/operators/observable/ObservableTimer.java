package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableTimer extends AbstractC34882z<Long> {

    /* renamed from: a */
    public final AbstractC34354h0 f131182a;

    /* renamed from: b */
    public final long f131183b;

    /* renamed from: c */
    public final TimeUnit f131184c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class TimerObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34340b, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        final InterfaceC34352g0<? super Long> downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public TimerObserver(InterfaceC34352g0<? super Long> interfaceC34352g0) {
            this.downstream = interfaceC34352g0;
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

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!isDisposed()) {
                this.downstream.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void setResource(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.trySet(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super Long> interfaceC34352g0) {
        TimerObserver timerObserver = new TimerObserver(interfaceC34352g0);
        interfaceC34352g0.onSubscribe(timerObserver);
        timerObserver.setResource(this.f131182a.mo137967g(timerObserver, this.f131183b, this.f131184c));
    }

    public ObservableTimer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f131183b = j11;
        this.f131184c = timeUnit;
        this.f131182a = abstractC34354h0;
    }
}
