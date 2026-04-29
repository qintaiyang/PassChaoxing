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
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableSubscribeOn extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129964a;

    /* renamed from: b */
    public final AbstractC34354h0 f129965b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class SubscribeOnObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final InterfaceC34337d downstream;
        final InterfaceC34351g source;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnObserver(InterfaceC34337d interfaceC34337d, InterfaceC34351g interfaceC34351g) {
            this.downstream = interfaceC34337d;
            this.source = interfaceC34351g;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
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

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.source.mo137903d(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(interfaceC34337d, this.f129964a);
        interfaceC34337d.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.f129965b.mo137966f(subscribeOnObserver));
    }

    public CompletableSubscribeOn(InterfaceC34351g interfaceC34351g, AbstractC34354h0 abstractC34354h0) {
        this.f129964a = interfaceC34351g;
        this.f129965b = abstractC34354h0;
    }
}
