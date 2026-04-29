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
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34416d extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129990a;

    /* renamed from: b */
    public final AbstractC34354h0 f129991b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.completable.d$a */
    public static final class a implements InterfaceC34337d, InterfaceC34340b, Runnable {
        volatile boolean disposed;
        final InterfaceC34337d downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;
        InterfaceC34340b upstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.disposed = true;
            this.scheduler.mo137966f(this);
        }

        public a(InterfaceC34337d interfaceC34337d, AbstractC34354h0 abstractC34354h0) {
            this.downstream = interfaceC34337d;
            this.scheduler = abstractC34354h0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            if (this.disposed) {
                return;
            }
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            if (this.disposed) {
                C41128a.m166350Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f129990a.mo137903d(new a(interfaceC34337d, this.f129991b));
    }

    public C34416d(InterfaceC34351g interfaceC34351g, AbstractC34354h0 abstractC34354h0) {
        this.f129990a = interfaceC34351g;
        this.f129991b = abstractC34354h0;
    }
}
