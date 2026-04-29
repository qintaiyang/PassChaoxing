package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import t40.InterfaceCallableC40189m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: io.reactivex.internal.operators.observable.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34668f0 extends AbstractC34882z<Object> implements InterfaceCallableC40189m<Object> {
    public static final AbstractC34882z<Object> INSTANCE = new C34668f0();

    private C34668f0() {
    }

    @Override // t40.InterfaceCallableC40189m, java.util.concurrent.Callable
    public Object call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super Object> interfaceC34352g0) {
        EmptyDisposable.complete(interfaceC34352g0);
    }
}
