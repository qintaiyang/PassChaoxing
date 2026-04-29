package io.reactivex.internal.operators.maybe;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.internal.disposables.EmptyDisposable;
import t40.InterfaceCallableC40189m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: io.reactivex.internal.operators.maybe.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34583j extends AbstractC34860q<Object> implements InterfaceCallableC40189m<Object> {
    public static final C34583j INSTANCE = new C34583j();

    @Override // t40.InterfaceCallableC40189m, java.util.concurrent.Callable
    public Object call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super Object> interfaceC34876t) {
        EmptyDisposable.complete(interfaceC34876t);
    }
}
