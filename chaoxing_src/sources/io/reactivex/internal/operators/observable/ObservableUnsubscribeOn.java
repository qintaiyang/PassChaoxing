package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableUnsubscribeOn<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final AbstractC34354h0 f131185b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UnsubscribeObserver<T> extends AtomicBoolean implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = 1015244841293359600L;
        final InterfaceC34352g0<? super T> downstream;
        final AbstractC34354h0 scheduler;
        InterfaceC34340b upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.observable.ObservableUnsubscribeOn$UnsubscribeObserver$a */
        public final class RunnableC34646a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC34646a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                UnsubscribeObserver.this.upstream.dispose();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.scheduler.mo137966f(new RunnableC34646a());
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public UnsubscribeObserver(InterfaceC34352g0<? super T> interfaceC34352g0, AbstractC34354h0 abstractC34354h0) {
            this.downstream = interfaceC34352g0;
            this.scheduler = abstractC34354h0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (!get()) {
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (get()) {
                C41128a.m166350Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (!get()) {
                this.downstream.onNext(t11);
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new UnsubscribeObserver(interfaceC34352g0, this.f131185b));
    }

    public ObservableUnsubscribeOn(InterfaceC34344e0<T> interfaceC34344e0, AbstractC34354h0 abstractC34354h0) {
        super(interfaceC34344e0);
        this.f131185b = abstractC34354h0;
    }
}
