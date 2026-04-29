package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.functions.InterfaceC39645a;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39837v2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final AbstractC39672h f145153a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f145154f;

        public a(AbstractC39923l abstractC39923l) {
            this.f145154f = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145154f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145154f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145154f.onNext(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f145154f.setProducer(interfaceC39671g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.v2$b */
    public class b implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39923l f145156a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.v2$b$a */
        public class a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ AbstractC39672h.a f145158a;

            public a(AbstractC39672h.a aVar) {
                this.f145158a = aVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.f145156a.unsubscribe();
                this.f145158a.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(AbstractC39923l abstractC39923l) {
            this.f145156a = abstractC39923l;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39672h.a aVarMo135074a = C39837v2.this.f145153a.mo135074a();
            aVarMo135074a.schedule(new a(aVarMo135074a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39837v2(AbstractC39672h abstractC39672h) {
        this.f145153a = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161992f = m161992f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161992f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161992f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l);
        abstractC39923l.m162245l(C39950e.m162410a(new b(aVar)));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
