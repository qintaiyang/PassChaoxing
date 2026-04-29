package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39748d3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i.t<T> f144517a;

    /* renamed from: b */
    public final long f144518b;

    /* renamed from: c */
    public final TimeUnit f144519c;

    /* renamed from: d */
    public final AbstractC39672h f144520d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.d3$a */
    public static final class a<T> extends AbstractC39922k<T> implements InterfaceC39645a {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f144521b;

        /* renamed from: c */
        public final AbstractC39672h.a f144522c;

        /* renamed from: d */
        public final long f144523d;

        /* renamed from: e */
        public final TimeUnit f144524e;

        /* renamed from: f */
        public T f144525f;

        /* renamed from: g */
        public Throwable f144526g;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f144525f = t11;
            this.f144522c.schedule(this, this.f144523d, this.f144524e);
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            this.f144526g = th2;
            this.f144522c.schedule(this, this.f144523d, this.f144524e);
        }

        public a(AbstractC39922k<? super T> abstractC39922k, AbstractC39672h.a aVar, long j11, TimeUnit timeUnit) {
            this.f144521b = abstractC39922k;
            this.f144522c = aVar;
            this.f144523d = j11;
            this.f144524e = timeUnit;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Throwable th2 = this.f144526g;
                if (th2 != null) {
                    this.f144526g = null;
                    this.f144521b.onError(th2);
                } else {
                    T t11 = this.f144525f;
                    this.f144525f = null;
                    this.f144521b.mo135905g(t11);
                }
                this.f144522c.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th3) {
                this.f144522c.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th3;
            }
        }
    }

    public C39748d3(C39673i.t<T> tVar, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144517a = tVar;
        this.f144520d = abstractC39672h;
        this.f144518b = j11;
        this.f144519c = timeUnit;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161782f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161782f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144520d.mo135074a();
        a aVar = new a(abstractC39922k, aVarMo135074a, this.f144518b, this.f144519c);
        abstractC39922k.m162242f(aVarMo135074a);
        abstractC39922k.m162242f(aVar);
        this.f144517a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
