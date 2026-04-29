package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.C34791l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableInterval extends AbstractC34882z<Long> {

    /* renamed from: a */
    public final AbstractC34354h0 f131047a;

    /* renamed from: b */
    public final long f131048b;

    /* renamed from: c */
    public final long f131049c;

    /* renamed from: d */
    public final TimeUnit f131050d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class IntervalObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        long count;
        final InterfaceC34352g0<? super Long> downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public IntervalObserver(InterfaceC34352g0<? super Long> interfaceC34352g0) {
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
            if (get() != DisposableHelper.DISPOSED) {
                InterfaceC34352g0<? super Long> interfaceC34352g0 = this.downstream;
                long j11 = this.count;
                this.count = 1 + j11;
                interfaceC34352g0.onNext(Long.valueOf(j11));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void setResource(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super Long> interfaceC34352g0) {
        IntervalObserver intervalObserver = new IntervalObserver(interfaceC34352g0);
        interfaceC34352g0.onSubscribe(intervalObserver);
        AbstractC34354h0 abstractC34354h0 = this.f131047a;
        if (!(abstractC34354h0 instanceof C34791l)) {
            intervalObserver.setResource(abstractC34354h0.mo137968h(intervalObserver, this.f131048b, this.f131049c, this.f131050d));
            return;
        }
        AbstractC34354h0.c cVarMo137964d = abstractC34354h0.mo137964d();
        intervalObserver.setResource(cVarMo137964d);
        cVarMo137964d.schedulePeriodically(intervalObserver, this.f131048b, this.f131049c, this.f131050d);
    }

    public ObservableInterval(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f131048b = j11;
        this.f131049c = j12;
        this.f131050d = timeUnit;
        this.f131047a = abstractC34354h0;
    }
}
