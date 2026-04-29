package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.C39673i;
import p933rx.internal.operators.C39788l3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39853y3<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39673i.t<T> f145296a;

    public C39853y3(C39673i.t<T> tVar) {
        this.f145296a = tVar;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m162038f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m162038f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39788l3.a aVar = new C39788l3.a(abstractC39923l);
        abstractC39923l.m162245l(aVar);
        this.f145296a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
