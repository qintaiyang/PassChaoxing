package io.reactivex.internal.operators.maybe;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeDelay<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final long f130701b;

    /* renamed from: c */
    public final TimeUnit f130702c;

    /* renamed from: d */
    public final AbstractC34354h0 f130703d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class DelayMaybeObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T>, InterfaceC34340b, Runnable {
        private static final long serialVersionUID = 5566860102500855068L;
        final long delay;
        final InterfaceC34876t<? super T> downstream;
        Throwable error;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;
        final TimeUnit unit;
        T value;

        public DelayMaybeObserver(InterfaceC34876t<? super T> interfaceC34876t, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.downstream = interfaceC34876t;
            this.delay = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.error = th2;
            schedule();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.value = t11;
            schedule();
        }

        public void schedule() {
            DisposableHelper.replace(this, this.scheduler.mo137967g(this, this.delay, this.unit));
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            schedule();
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
            Throwable th2 = this.error;
            if (th2 != null) {
                this.downstream.onError(th2);
            } else {
                T t11 = this.value;
                if (t11 != null) {
                    this.downstream.onSuccess(t11);
                } else {
                    this.downstream.onComplete();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new DelayMaybeObserver(interfaceC34876t, this.f130701b, this.f130702c, this.f130703d));
    }

    public MaybeDelay(InterfaceC34879w<T> interfaceC34879w, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        super(interfaceC34879w);
        this.f130701b = j11;
        this.f130702c = timeUnit;
        this.f130703d = abstractC34354h0;
    }
}
