package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7139k;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.internal.operators.C7000k3;
import p336rx.internal.producers.SingleProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7005l3<T, R> implements C6890i.t<R> {

    /* renamed from: a */
    public final C6890i.t<T> f21578a;

    /* renamed from: b */
    public final C6842e.b<? extends R, ? super T> f21579b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.l3$a */
    public static final class a<T> extends AbstractC7139k<T> {

        /* renamed from: b */
        public final AbstractC7140l<? super T> f21580b;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f21580b.setProducer(new SingleProducer(this.f21580b, t9));
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            this.f21580b.onError(th);
        }

        public a(AbstractC7140l<? super T> abstractC7140l) {
            this.f21580b = abstractC7140l;
        }
    }

    /* renamed from: g */
    public static <T> AbstractC7139k<T> m23445g(AbstractC7140l<T> abstractC7140l) {
        a aVar = new a(abstractC7140l);
        abstractC7140l.m23799l(aVar);
        return aVar;
    }

    public C7005l3(C6890i.t<T> tVar, C6842e.b<? extends R, ? super T> bVar) {
        this.f21578a = tVar;
        this.f21579b = bVar;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23446f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23446f(AbstractC7139k<? super R> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7000k3.a aVar = new C7000k3.a(abstractC7139k);
        abstractC7139k.m23796f(aVar);
        try {
            AbstractC7140l<? super T> abstractC7140lCall = C5874c.m19764R(this.f21579b).call(aVar);
            AbstractC7139k abstractC7139kM23445g = m23445g(abstractC7140lCall);
            abstractC7140lCall.onStart();
            this.f21578a.call(abstractC7139kM23445g);
        } catch (Throwable th) {
            C6847a.m22959h(th, abstractC7139k);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
