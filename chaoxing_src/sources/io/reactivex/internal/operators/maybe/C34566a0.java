package io.reactivex.internal.operators.maybe;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.C34341c;
import t40.InterfaceCallableC40189m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: io.reactivex.internal.operators.maybe.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34566a0<T> extends AbstractC34860q<T> implements InterfaceCallableC40189m<T> {
    final T value;

    public C34566a0(T t11) {
        this.value = t11;
    }

    @Override // t40.InterfaceCallableC40189m, java.util.concurrent.Callable
    public T call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        T t11 = this.value;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return t11;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        interfaceC34876t.onSubscribe(C34341c.m137945a());
        interfaceC34876t.onSuccess(this.value);
    }
}
