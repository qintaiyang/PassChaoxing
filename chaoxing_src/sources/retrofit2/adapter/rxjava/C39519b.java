package retrofit2.adapter.rxjava;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: retrofit2.adapter.rxjava.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39519b<T> implements C39625e.a<C39533e0<T>> {

    /* renamed from: a */
    public final InterfaceC39530d<T> f143352a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.adapter.rxjava.b$a */
    public class a implements InterfaceC39534f<T> {

        /* renamed from: a */
        public final /* synthetic */ CallArbiter f143353a;

        public a(CallArbiter callArbiter) {
            this.f143353a = callArbiter;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<T> interfaceC39530d, C39533e0<T> c39533e0) {
            this.f143353a.emitResponse(c39533e0);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<T> interfaceC39530d, Throwable th2) {
            C39630a.m161402e(th2);
            this.f143353a.emitError(th2);
        }
    }

    public C39519b(InterfaceC39530d<T> interfaceC39530d) {
        this.f143352a = interfaceC39530d;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m160358f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m160358f(AbstractC39923l<? super C39533e0<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        InterfaceC39530d<T> interfaceC39530dClone = this.f143352a.clone();
        CallArbiter callArbiter = new CallArbiter(interfaceC39530dClone, abstractC39923l);
        abstractC39923l.m162245l(callArbiter);
        abstractC39923l.setProducer(callArbiter);
        interfaceC39530dClone.mo160392i(new a(callArbiter));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
