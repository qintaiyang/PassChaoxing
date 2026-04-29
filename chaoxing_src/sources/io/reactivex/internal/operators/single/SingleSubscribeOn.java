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
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleSubscribeOn<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131780a;

    /* renamed from: b */
    public final AbstractC34354h0 f131781b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class SubscribeOnObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final InterfaceC34826l0<? super T> downstream;
        final InterfaceC34832o0<? extends T> source;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnObserver(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC34832o0<? extends T> interfaceC34832o0) {
            this.downstream = interfaceC34826l0;
            this.source = interfaceC34832o0;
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
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.source.mo138075d(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(interfaceC34826l0, this.f131780a);
        interfaceC34826l0.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.f131781b.mo137966f(subscribeOnObserver));
    }

    public SingleSubscribeOn(InterfaceC34832o0<? extends T> interfaceC34832o0, AbstractC34354h0 abstractC34354h0) {
        this.f131780a = interfaceC34832o0;
        this.f131781b = abstractC34354h0;
    }
}
