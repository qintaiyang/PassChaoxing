package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public enum EmptyObservableHolder implements C39625e.a<Object> {
    INSTANCE;

    static final C39625e<Object> EMPTY = C39625e.m161002G6(INSTANCE);

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC39923l<? super Object>) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public static <T> C39625e<T> instance() {
        return (C39625e<T>) EMPTY;
    }

    public void call(AbstractC39923l<? super Object> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        abstractC39923l.onCompleted();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
