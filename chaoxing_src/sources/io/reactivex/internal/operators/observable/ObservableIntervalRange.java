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
public final class ObservableIntervalRange extends AbstractC34882z<Long> {

    /* renamed from: a */
    public final AbstractC34354h0 f131051a;

    /* renamed from: b */
    public final long f131052b;

    /* renamed from: c */
    public final long f131053c;

    /* renamed from: d */
    public final long f131054d;

    /* renamed from: e */
    public final long f131055e;

    /* renamed from: f */
    public final TimeUnit f131056f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class IntervalRangeObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;
        long count;
        final InterfaceC34352g0<? super Long> downstream;
        final long end;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public IntervalRangeObserver(InterfaceC34352g0<? super Long> interfaceC34352g0, long j11, long j12) {
            this.downstream = interfaceC34352g0;
            this.count = j11;
            this.end = j12;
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
                long j11 = this.count;
                this.downstream.onNext(Long.valueOf(j11));
                if (j11 == this.end) {
                    DisposableHelper.dispose(this);
                    this.downstream.onComplete();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                this.count = j11 + 1;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void setResource(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super Long> interfaceC34352g0) {
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(interfaceC34352g0, this.f131052b, this.f131053c);
        interfaceC34352g0.onSubscribe(intervalRangeObserver);
        AbstractC34354h0 abstractC34354h0 = this.f131051a;
        if (!(abstractC34354h0 instanceof C34791l)) {
            intervalRangeObserver.setResource(abstractC34354h0.mo137968h(intervalRangeObserver, this.f131054d, this.f131055e, this.f131056f));
            return;
        }
        AbstractC34354h0.c cVarMo137964d = abstractC34354h0.mo137964d();
        intervalRangeObserver.setResource(cVarMo137964d);
        cVarMo137964d.schedulePeriodically(intervalRangeObserver, this.f131054d, this.f131055e, this.f131056f);
    }

    public ObservableIntervalRange(long j11, long j12, long j13, long j14, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        this.f131054d = j13;
        this.f131055e = j14;
        this.f131056f = timeUnit;
        this.f131051a = abstractC34354h0;
        this.f131052b = j11;
        this.f131053c = j12;
    }
}
