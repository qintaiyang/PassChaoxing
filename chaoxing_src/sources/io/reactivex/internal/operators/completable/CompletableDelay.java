package io.reactivex.internal.operators.completable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableDelay extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129948a;

    /* renamed from: b */
    public final long f129949b;

    /* renamed from: c */
    public final TimeUnit f129950c;

    /* renamed from: d */
    public final AbstractC34354h0 f129951d;

    /* renamed from: e */
    public final boolean f129952e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class Delay extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, Runnable, InterfaceC34340b {
        private static final long serialVersionUID = 465972761105851022L;
        final long delay;
        final boolean delayError;
        final InterfaceC34337d downstream;
        Throwable error;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;
        final TimeUnit unit;

        public Delay(InterfaceC34337d interfaceC34337d, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
            this.downstream = interfaceC34337d;
            this.delay = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
            this.delayError = z11;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.mo137967g(this, this.delay, this.unit));
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.error = th2;
            DisposableHelper.replace(this, this.scheduler.mo137967g(this, this.delayError ? this.delay : 0L, this.unit));
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Throwable th2 = this.error;
            this.error = null;
            if (th2 != null) {
                this.downstream.onError(th2);
            } else {
                this.downstream.onComplete();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f129948a.mo137903d(new Delay(interfaceC34337d, this.f129949b, this.f129950c, this.f129951d, this.f129952e));
    }

    public CompletableDelay(InterfaceC34351g interfaceC34351g, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        this.f129948a = interfaceC34351g;
        this.f129949b = j11;
        this.f129950c = timeUnit;
        this.f129951d = abstractC34354h0;
        this.f129952e = z11;
    }
}
