package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39810q0 implements C39625e.a<Long> {

    /* renamed from: a */
    public final long f144977a;

    /* renamed from: b */
    public final long f144978b;

    /* renamed from: c */
    public final TimeUnit f144979c;

    /* renamed from: d */
    public final AbstractC39672h f144980d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.q0$a */
    public class a implements InterfaceC39645a {

        /* renamed from: a */
        public long f144981a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC39923l f144982b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC39672h.a f144983c;

        public a(AbstractC39923l abstractC39923l, AbstractC39672h.a aVar) {
            this.f144982b = abstractC39923l;
            this.f144983c = aVar;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AbstractC39923l abstractC39923l = this.f144982b;
                long j11 = this.f144981a;
                this.f144981a = 1 + j11;
                abstractC39923l.onNext(Long.valueOf(j11));
            } catch (Throwable th2) {
                try {
                    this.f144983c.unsubscribe();
                    C39630a.m161403f(th2, this.f144982b);
                } catch (Throwable th3) {
                    C39630a.m161403f(th2, this.f144982b);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th3;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39810q0(long j11, long j12, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144977a = j11;
        this.f144978b = j12;
        this.f144979c = timeUnit;
        this.f144980d = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161941f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161941f(AbstractC39923l<? super Long> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144980d.mo135074a();
        abstractC39923l.m162245l(aVarMo135074a);
        aVarMo135074a.schedulePeriodically(new a(abstractC39923l, aVarMo135074a), this.f144977a, this.f144978b, this.f144979c);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
