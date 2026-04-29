package io.reactivex.internal.operators.completable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34337d;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableTimer extends AbstractC34329a {

    /* renamed from: a */
    public final long f129968a;

    /* renamed from: b */
    public final TimeUnit f129969b;

    /* renamed from: c */
    public final AbstractC34354h0 f129970c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class TimerDisposable extends AtomicReference<InterfaceC34340b> implements InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 3167244060586201109L;
        final InterfaceC34337d downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public TimerDisposable(InterfaceC34337d interfaceC34337d) {
            this.downstream = interfaceC34337d;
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
            this.downstream.onComplete();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void setFuture(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        TimerDisposable timerDisposable = new TimerDisposable(interfaceC34337d);
        interfaceC34337d.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.f129970c.mo137967g(timerDisposable, this.f129968a, this.f129969b));
    }

    public CompletableTimer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f129968a = j11;
        this.f129969b = timeUnit;
        this.f129970c = abstractC34354h0;
    }
}
