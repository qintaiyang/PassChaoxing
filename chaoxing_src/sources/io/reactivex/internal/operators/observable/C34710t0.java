package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import t40.InterfaceCallableC40189m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: io.reactivex.internal.operators.observable.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34710t0<T> extends AbstractC34882z<T> implements InterfaceCallableC40189m<T> {
    private final T value;

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(interfaceC34352g0, this.value);
        interfaceC34352g0.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    public C34710t0(T t11) {
        this.value = t11;
    }

    @Override // t40.InterfaceCallableC40189m, java.util.concurrent.Callable
    public T call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        T t11 = this.value;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return t11;
    }
}
