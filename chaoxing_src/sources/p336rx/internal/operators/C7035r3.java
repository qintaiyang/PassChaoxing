package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.r3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7035r3<T, R> implements InterfaceC6876o<T, R> {

    /* renamed from: a */
    public final Class<R> f21809a;

    public C7035r3(Class<R> cls) {
        this.f21809a = cls;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public R call(T t9) {
        NBSRunnableInstrumentation.preRunMethod(this);
        R rCast = this.f21809a.cast(t9);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return rCast;
    }
}
