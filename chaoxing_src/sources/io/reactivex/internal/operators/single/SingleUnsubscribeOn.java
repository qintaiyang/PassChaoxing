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
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleUnsubscribeOn<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131794a;

    /* renamed from: b */
    public final AbstractC34354h0 f131795b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class UnsubscribeOnSingleObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        final InterfaceC34826l0<? super T> downstream;

        /* renamed from: ds */
        InterfaceC34340b f131796ds;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;

        public UnsubscribeOnSingleObserver(InterfaceC34826l0<? super T> interfaceC34826l0, AbstractC34354h0 abstractC34354h0) {
            this.downstream = interfaceC34826l0;
            this.scheduler = abstractC34354h0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            InterfaceC34340b andSet = getAndSet(disposableHelper);
            if (andSet != disposableHelper) {
                this.f131796ds = andSet;
                this.scheduler.mo137966f(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f131796ds.dispose();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131794a.mo138075d(new UnsubscribeOnSingleObserver(interfaceC34826l0, this.f131795b));
    }

    public SingleUnsubscribeOn(InterfaceC34832o0<T> interfaceC34832o0, AbstractC34354h0 abstractC34354h0) {
        this.f131794a = interfaceC34832o0;
        this.f131795b = abstractC34354h0;
    }
}
