package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39819s<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<? extends T> f145034a;

    /* renamed from: b */
    public final long f145035b;

    /* renamed from: c */
    public final TimeUnit f145036c;

    /* renamed from: d */
    public final AbstractC39672h f145037d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.s$a */
    public class a implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39923l f145038a;

        public a(AbstractC39923l abstractC39923l) {
            this.f145038a = abstractC39923l;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.f145038a.isUnsubscribed()) {
                C39819s.this.f145034a.m161157H6(C32792h.m133291f(this.f145038a));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39819s(C39625e<? extends T> c39625e, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f145034a = c39625e;
        this.f145035b = j11;
        this.f145036c = timeUnit;
        this.f145037d = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161954f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161954f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f145037d.mo135074a();
        abstractC39923l.m162245l(aVarMo135074a);
        aVarMo135074a.schedule(new a(abstractC39923l), this.f145035b, this.f145036c);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
