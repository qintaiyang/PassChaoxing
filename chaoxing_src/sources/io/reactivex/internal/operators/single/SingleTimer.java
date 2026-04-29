package io.reactivex.internal.operators.single;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleTimer extends AbstractC34356i0<Long> {

    /* renamed from: a */
    public final long f131789a;

    /* renamed from: b */
    public final TimeUnit f131790b;

    /* renamed from: c */
    public final AbstractC34354h0 f131791c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class TimerDisposable extends AtomicReference<InterfaceC34340b> implements InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 8465401857522493082L;
        final InterfaceC34826l0<? super Long> downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public TimerDisposable(InterfaceC34826l0<? super Long> interfaceC34826l0) {
            this.downstream = interfaceC34826l0;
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

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Long> interfaceC34826l0) {
        TimerDisposable timerDisposable = new TimerDisposable(interfaceC34826l0);
        interfaceC34826l0.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.f131791c.mo137967g(timerDisposable, this.f131789a, this.f131790b));
    }

    public SingleTimer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f131789a = j11;
        this.f131790b = timeUnit;
        this.f131791c = abstractC34354h0;
    }
}
