package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7027q0 implements C6842e.a<Long> {

    /* renamed from: a */
    public final long f21753a;

    /* renamed from: b */
    public final long f21754b;

    /* renamed from: c */
    public final TimeUnit f21755c;

    /* renamed from: d */
    public final AbstractC6889h f21756d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.q0$a */
    public class a implements InterfaceC6862a {

        /* renamed from: a */
        public long f21757a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7140l f21758b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC6889h.a f21759c;

        public a(AbstractC7140l abstractC7140l, AbstractC6889h.a aVar) {
            this.f21758b = abstractC7140l;
            this.f21759c = aVar;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AbstractC7140l abstractC7140l = this.f21758b;
                long j9 = this.f21757a;
                this.f21757a = 1 + j9;
                abstractC7140l.onNext(Long.valueOf(j9));
            } catch (Throwable th) {
                try {
                    this.f21759c.unsubscribe();
                    C6847a.m22957f(th, this.f21758b);
                } catch (Throwable th2) {
                    C6847a.m22957f(th, this.f21758b);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C7027q0(long j9, long j10, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21753a = j9;
        this.f21754b = j10;
        this.f21755c = timeUnit;
        this.f21756d = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23495f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23495f(AbstractC7140l<? super Long> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21756d.mo19979a();
        abstractC7140l.m23799l(aVarMo19979a);
        aVarMo19979a.schedulePeriodically(new a(abstractC7140l, aVarMo19979a), this.f21753a, this.f21754b, this.f21755c);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
