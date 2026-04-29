package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceCallableC39658n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39829u<T, U> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<? extends T> f145095a;

    /* renamed from: b */
    public final InterfaceCallableC39658n<? extends C39625e<U>> f145096b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u$a */
    public class a extends AbstractC39923l<U> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f145097f;

        public a(AbstractC39923l abstractC39923l) {
            this.f145097f = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            C39829u.this.f145095a.m161157H6(C32792h.m133291f(this.f145097f));
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145097f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(U u11) {
        }
    }

    public C39829u(C39625e<? extends T> c39625e, InterfaceCallableC39658n<? extends C39625e<U>> interfaceCallableC39658n) {
        this.f145095a = c39625e;
        this.f145096b = interfaceCallableC39658n;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161977f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161977f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f145096b.call().m161125B5(1).m161157H6(new a(abstractC39923l));
        } catch (Throwable th2) {
            C39630a.m161403f(th2, abstractC39923l);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
