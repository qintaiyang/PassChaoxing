package io.reactivex.internal.operators.maybe;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeUnsubscribeOn<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final AbstractC34354h0 f130768b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class UnsubscribeOnMaybeObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        final InterfaceC34876t<? super T> downstream;

        /* renamed from: ds */
        InterfaceC34340b f130769ds;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;

        public UnsubscribeOnMaybeObserver(InterfaceC34876t<? super T> interfaceC34876t, AbstractC34354h0 abstractC34354h0) {
            this.downstream = interfaceC34876t;
            this.scheduler = abstractC34354h0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            InterfaceC34340b andSet = getAndSet(disposableHelper);
            if (andSet != disposableHelper) {
                this.f130769ds = andSet;
                this.scheduler.mo137966f(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f130769ds.dispose();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new UnsubscribeOnMaybeObserver(interfaceC34876t, this.f130768b));
    }

    public MaybeUnsubscribeOn(InterfaceC34879w<T> interfaceC34879w, AbstractC34354h0 abstractC34354h0) {
        super(interfaceC34879w);
        this.f130768b = abstractC34354h0;
    }
}
