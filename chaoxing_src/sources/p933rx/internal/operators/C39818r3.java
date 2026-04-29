package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.r3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39818r3<T, R> implements InterfaceC39659o<T, R> {

    /* renamed from: a */
    public final Class<R> f145033a;

    public C39818r3(Class<R> cls) {
        this.f145033a = cls;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public R call(T t11) {
        NBSRunnableInstrumentation.preRunMethod(this);
        R rCast = this.f145033a.cast(t11);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return rCast;
    }
}
