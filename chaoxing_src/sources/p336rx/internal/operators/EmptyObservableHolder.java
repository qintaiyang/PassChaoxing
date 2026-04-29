package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public enum EmptyObservableHolder implements C6842e.a<Object> {
    INSTANCE;

    static final C6842e<Object> EMPTY = C6842e.m22556G6(INSTANCE);

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC7140l<? super Object>) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public static <T> C6842e<T> instance() {
        return (C6842e<T>) EMPTY;
    }

    public void call(AbstractC7140l<? super Object> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        abstractC7140l.onCompleted();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
