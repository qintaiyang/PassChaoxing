package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C33324e;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.r2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39817r2<T> implements C39625e.b<C33324e<T>, T> {

    /* renamed from: a */
    public final AbstractC39672h f145029a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.r2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public long f145030f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f145031g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f145031g = abstractC39923l2;
            this.f145030f = C39817r2.this.f145029a.mo135088b();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145031g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145031g.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long jMo135088b = C39817r2.this.f145029a.mo135088b();
            this.f145031g.onNext(new C33324e(jMo135088b - this.f145030f, t11));
            this.f145030f = jMo135088b;
        }
    }

    public C39817r2(AbstractC39672h abstractC39672h) {
        this.f145029a = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161953f = m161953f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161953f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161953f(AbstractC39923l<? super C33324e<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
