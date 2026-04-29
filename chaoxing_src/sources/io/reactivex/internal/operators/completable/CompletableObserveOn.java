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
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableObserveOn extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129960a;

    /* renamed from: b */
    public final AbstractC34354h0 f129961b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ObserveOnCompletableObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        final InterfaceC34337d downstream;
        Throwable error;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;

        public ObserveOnCompletableObserver(InterfaceC34337d interfaceC34337d, AbstractC34354h0 abstractC34354h0) {
            this.downstream = interfaceC34337d;
            this.scheduler = abstractC34354h0;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.mo137966f(this));
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.error = th2;
            DisposableHelper.replace(this, this.scheduler.mo137966f(this));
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
            if (th2 != null) {
                this.error = null;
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
        this.f129960a.mo137903d(new ObserveOnCompletableObserver(interfaceC34337d, this.f129961b));
    }

    public CompletableObserveOn(InterfaceC34351g interfaceC34351g, AbstractC34354h0 abstractC34354h0) {
        this.f129960a = interfaceC34351g;
        this.f129961b = abstractC34354h0;
    }
}
