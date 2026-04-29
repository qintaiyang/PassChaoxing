package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39746d1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final long f144501a;

    /* renamed from: b */
    public final TimeUnit f144502b;

    /* renamed from: c */
    public final AbstractC39672h f144503c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d1$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public boolean f144504f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39672h.a f144505g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC39923l f144506h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.d1$a$a, reason: collision with other inner class name */
        public class C42294a implements InterfaceC39645a {
            public C42294a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                if (!aVar.f144504f) {
                    aVar.f144504f = true;
                    aVar.f144506h.onCompleted();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.d1$a$b */
        public class b implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ Throwable f144509a;

            public b(Throwable th2) {
                this.f144509a = th2;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                if (!aVar.f144504f) {
                    aVar.f144504f = true;
                    aVar.f144506h.onError(this.f144509a);
                    a.this.f144505g.unsubscribe();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.d1$a$c */
        public class c implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ Object f144511a;

            public c(Object obj) {
                this.f144511a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                if (!aVar.f144504f) {
                    aVar.f144506h.onNext(this.f144511a);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39672h.a aVar, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144505g = aVar;
            this.f144506h = abstractC39923l2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            AbstractC39672h.a aVar = this.f144505g;
            C42294a c42294a = new C42294a();
            C39746d1 c39746d1 = C39746d1.this;
            aVar.schedule(c42294a, c39746d1.f144501a, c39746d1.f144502b);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144505g.schedule(new b(th2));
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            AbstractC39672h.a aVar = this.f144505g;
            c cVar = new c(t11);
            C39746d1 c39746d1 = C39746d1.this;
            aVar.schedule(cVar, c39746d1.f144501a, c39746d1.f144502b);
        }
    }

    public C39746d1(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144501a = j11;
        this.f144502b = timeUnit;
        this.f144503c = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161780f = m161780f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161780f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161780f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144503c.mo135074a();
        abstractC39923l.m162245l(aVarMo135074a);
        a aVar = new a(abstractC39923l, aVarMo135074a, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
