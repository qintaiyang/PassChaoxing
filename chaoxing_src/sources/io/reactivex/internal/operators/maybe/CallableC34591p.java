package io.reactivex.internal.operators.maybe;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import java.util.concurrent.Callable;
import r40.InterfaceC39426a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: io.reactivex.internal.operators.maybe.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CallableC34591p<T> extends AbstractC34860q<T> implements Callable<T> {
    final InterfaceC39426a action;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CallableC34591p(InterfaceC39426a interfaceC39426a) {
        this.action = interfaceC39426a;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.action.run();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        InterfaceC34340b interfaceC34340bM137946b = C34341c.m137946b();
        interfaceC34876t.onSubscribe(interfaceC34340bM137946b);
        if (!interfaceC34340bM137946b.isDisposed()) {
            try {
                this.action.run();
                if (!interfaceC34340bM137946b.isDisposed()) {
                    interfaceC34876t.onComplete();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                if (!interfaceC34340bM137946b.isDisposed()) {
                    interfaceC34876t.onError(th2);
                } else {
                    C41128a.m166350Y(th2);
                }
            }
        }
    }
}
