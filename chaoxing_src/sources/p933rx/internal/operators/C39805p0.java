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
/* renamed from: rx.internal.operators.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39805p0 implements C39625e.a<Long> {

    /* renamed from: a */
    public final long f144929a;

    /* renamed from: b */
    public final TimeUnit f144930b;

    /* renamed from: c */
    public final AbstractC39672h f144931c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.p0$a */
    public class a implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39923l f144932a;

        public a(AbstractC39923l abstractC39923l) {
            this.f144932a = abstractC39923l;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f144932a.onNext(0L);
                this.f144932a.onCompleted();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                C39630a.m161403f(th2, this.f144932a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public C39805p0(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144929a = j11;
        this.f144930b = timeUnit;
        this.f144931c = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161924f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161924f(AbstractC39923l<? super Long> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144931c.mo135074a();
        abstractC39923l.m162245l(aVarMo135074a);
        aVarMo135074a.schedule(new a(abstractC39923l), this.f144929a, this.f144930b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
