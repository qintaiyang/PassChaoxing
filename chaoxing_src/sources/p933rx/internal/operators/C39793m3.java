package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.m3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39793m3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i.t<T> f144827a;

    /* renamed from: b */
    public final AbstractC39672h f144828b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.m3$a */
    public static final class a<T> extends AbstractC39922k<T> implements InterfaceC39645a {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f144829b;

        /* renamed from: c */
        public final AbstractC39672h.a f144830c;

        /* renamed from: d */
        public T f144831d;

        /* renamed from: e */
        public Throwable f144832e;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f144831d = t11;
            this.f144830c.schedule(this);
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            this.f144832e = th2;
            this.f144830c.schedule(this);
        }

        public a(AbstractC39922k<? super T> abstractC39922k, AbstractC39672h.a aVar) {
            this.f144829b = abstractC39922k;
            this.f144830c = aVar;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Throwable th2 = this.f144832e;
                if (th2 != null) {
                    this.f144832e = null;
                    this.f144829b.onError(th2);
                } else {
                    T t11 = this.f144831d;
                    this.f144831d = null;
                    this.f144829b.mo135905g(t11);
                }
                this.f144830c.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th3) {
                this.f144830c.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th3;
            }
        }
    }

    public C39793m3(C39673i.t<T> tVar, AbstractC39672h abstractC39672h) {
        this.f144827a = tVar;
        this.f144828b = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161898f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161898f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144828b.mo135074a();
        a aVar = new a(abstractC39922k, aVarMo135074a);
        abstractC39922k.m162242f(aVarMo135074a);
        abstractC39922k.m162242f(aVar);
        this.f144827a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
