package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6998k1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6862a f21542a;

    public C6998k1(InterfaceC6862a interfaceC6862a) {
        this.f21542a = interfaceC6862a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23435f = m23435f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23435f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23435f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f21542a.call();
        AbstractC7140l<? super T> abstractC7140lM19604f = C5821h.m19604f(abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM19604f;
    }
}
