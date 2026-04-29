package retrofit2.adapter.rxjava;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: retrofit2.adapter.rxjava.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39520c<T> implements C39625e.a<C39533e0<T>> {

    /* renamed from: a */
    public final InterfaceC39530d<T> f143355a;

    public C39520c(InterfaceC39530d<T> interfaceC39530d) {
        this.f143355a = interfaceC39530d;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m160359f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m160359f(AbstractC39923l<? super C39533e0<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        InterfaceC39530d<T> interfaceC39530dClone = this.f143355a.clone();
        CallArbiter callArbiter = new CallArbiter(interfaceC39530dClone, abstractC39923l);
        abstractC39923l.m162245l(callArbiter);
        abstractC39923l.setProducer(callArbiter);
        try {
            callArbiter.emitResponse(interfaceC39530dClone.execute());
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            callArbiter.emitError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
