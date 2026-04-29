package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.C6890i;
import p336rx.internal.operators.C7005l3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7070y3<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6890i.t<T> f22072a;

    public C7070y3(C6890i.t<T> tVar) {
        this.f22072a = tVar;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23592f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23592f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7005l3.a aVar = new C7005l3.a(abstractC7140l);
        abstractC7140l.m23799l(aVar);
        this.f22072a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
