package io.reactivex.internal.operators.maybe;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeTimer extends AbstractC34860q<Long> {

    /* renamed from: a */
    public final long f130763a;

    /* renamed from: b */
    public final TimeUnit f130764b;

    /* renamed from: c */
    public final AbstractC34354h0 f130765c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class TimerDisposable extends AtomicReference<InterfaceC34340b> implements InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 2875964065294031672L;
        final InterfaceC34876t<? super Long> downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public TimerDisposable(InterfaceC34876t<? super Long> interfaceC34876t) {
            this.downstream = interfaceC34876t;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.downstream.onSuccess(0L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void setFuture(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super Long> interfaceC34876t) {
        TimerDisposable timerDisposable = new TimerDisposable(interfaceC34876t);
        interfaceC34876t.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.f130765c.mo137967g(timerDisposable, this.f130763a, this.f130764b));
    }

    public MaybeTimer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f130763a = j11;
        this.f130764b = timeUnit;
        this.f130765c = abstractC34354h0;
    }
}
