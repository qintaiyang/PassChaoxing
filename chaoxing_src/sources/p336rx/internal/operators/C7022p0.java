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
/* renamed from: rx.internal.operators.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7022p0 implements C6842e.a<Long> {

    /* renamed from: a */
    public final long f21705a;

    /* renamed from: b */
    public final TimeUnit f21706b;

    /* renamed from: c */
    public final AbstractC6889h f21707c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.p0$a */
    public class a implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7140l f21708a;

        public a(AbstractC7140l abstractC7140l) {
            this.f21708a = abstractC7140l;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f21708a.onNext(0L);
                this.f21708a.onCompleted();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th) {
                C6847a.m22957f(th, this.f21708a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public C7022p0(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21705a = j9;
        this.f21706b = timeUnit;
        this.f21707c = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23478f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23478f(AbstractC7140l<? super Long> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21707c.mo19979a();
        abstractC7140l.m23799l(aVarMo19979a);
        aVarMo19979a.schedule(new a(abstractC7140l), this.f21705a, this.f21706b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
