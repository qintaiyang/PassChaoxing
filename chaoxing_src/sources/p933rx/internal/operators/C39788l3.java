package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39922k;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.internal.operators.C39783k3;
import p933rx.internal.producers.SingleProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39788l3<T, R> implements C39673i.t<R> {

    /* renamed from: a */
    public final C39673i.t<T> f144802a;

    /* renamed from: b */
    public final C39625e.b<? extends R, ? super T> f144803b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.l3$a */
    public static final class a<T> extends AbstractC39922k<T> {

        /* renamed from: b */
        public final AbstractC39923l<? super T> f144804b;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f144804b.setProducer(new SingleProducer(this.f144804b, t11));
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            this.f144804b.onError(th2);
        }

        public a(AbstractC39923l<? super T> abstractC39923l) {
            this.f144804b = abstractC39923l;
        }
    }

    /* renamed from: g */
    public static <T> AbstractC39922k<T> m161891g(AbstractC39923l<T> abstractC39923l) {
        a aVar = new a(abstractC39923l);
        abstractC39923l.m162245l(aVar);
        return aVar;
    }

    public C39788l3(C39673i.t<T> tVar, C39625e.b<? extends R, ? super T> bVar) {
        this.f144802a = tVar;
        this.f144803b = bVar;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161892f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161892f(AbstractC39922k<? super R> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39783k3.a aVar = new C39783k3.a(abstractC39922k);
        abstractC39922k.m162242f(aVar);
        try {
            AbstractC39923l<? super T> abstractC39923lCall = C33015c.m134145R(this.f144803b).call(aVar);
            AbstractC39922k abstractC39922kM161891g = m161891g(abstractC39923lCall);
            abstractC39923lCall.onStart();
            this.f144802a.call(abstractC39922kM161891g);
        } catch (Throwable th2) {
            C39630a.m161405h(th2, abstractC39922k);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
