package retrofit2.adapter.rxjava;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: retrofit2.adapter.rxjava.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6793b<T> implements C6842e.a<C6807e0<T>> {

    /* renamed from: a */
    public final InterfaceC6804d<T> f20366a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.adapter.rxjava.b$a */
    public class a implements InterfaceC6808f<T> {

        /* renamed from: a */
        public final /* synthetic */ CallArbiter f20367a;

        public a(CallArbiter callArbiter) {
            this.f20367a = callArbiter;
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<T> interfaceC6804d, C6807e0<T> c6807e0) {
            this.f20367a.emitResponse(c6807e0);
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<T> interfaceC6804d, Throwable th) {
            C6847a.m22956e(th);
            this.f20367a.emitError(th);
        }
    }

    public C6793b(InterfaceC6804d<T> interfaceC6804d) {
        this.f20366a = interfaceC6804d;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m22224f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m22224f(AbstractC7140l<? super C6807e0<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        InterfaceC6804d<T> interfaceC6804dClone = this.f20366a.clone();
        CallArbiter callArbiter = new CallArbiter(interfaceC6804dClone, abstractC7140l);
        abstractC7140l.m23799l(callArbiter);
        abstractC7140l.setProducer(callArbiter);
        interfaceC6804dClone.mo22261i(new a(callArbiter));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
