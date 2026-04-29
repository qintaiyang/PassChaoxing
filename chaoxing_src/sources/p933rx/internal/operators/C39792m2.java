package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.m2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39792m2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final long f144823a;

    /* renamed from: b */
    public final TimeUnit f144824b;

    /* renamed from: c */
    public final AbstractC39672h f144825c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.m2$a */
    public static final class a<T> extends AbstractC39923l<T> implements InterfaceC39645a {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144826f;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144826f.onCompleted();
            unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144826f.onError(th2);
            unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144826f.onNext(t11);
        }

        public a(AbstractC39923l<? super T> abstractC39923l) {
            super(abstractC39923l);
            this.f144826f = abstractC39923l;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            onCompleted();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39792m2(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144823a = j11;
        this.f144824b = timeUnit;
        this.f144825c = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161897f = m161897f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161897f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161897f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144825c.mo135074a();
        abstractC39923l.m162245l(aVarMo135074a);
        a aVar = new a(new C32791g(abstractC39923l));
        aVarMo135074a.schedule(aVar, this.f144823a, this.f144824b);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
