package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6965d3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f21293a;

    /* renamed from: b */
    public final long f21294b;

    /* renamed from: c */
    public final TimeUnit f21295c;

    /* renamed from: d */
    public final AbstractC6889h f21296d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.d3$a */
    public static final class a<T> extends AbstractC7139k<T> implements InterfaceC6862a {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21297b;

        /* renamed from: c */
        public final AbstractC6889h.a f21298c;

        /* renamed from: d */
        public final long f21299d;

        /* renamed from: e */
        public final TimeUnit f21300e;

        /* renamed from: f */
        public T f21301f;

        /* renamed from: g */
        public Throwable f21302g;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f21301f = t9;
            this.f21298c.schedule(this, this.f21299d, this.f21300e);
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            this.f21302g = th;
            this.f21298c.schedule(this, this.f21299d, this.f21300e);
        }

        public a(AbstractC7139k<? super T> abstractC7139k, AbstractC6889h.a aVar, long j9, TimeUnit timeUnit) {
            this.f21297b = abstractC7139k;
            this.f21298c = aVar;
            this.f21299d = j9;
            this.f21300e = timeUnit;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Throwable th = this.f21302g;
                if (th != null) {
                    this.f21302g = null;
                    this.f21297b.onError(th);
                } else {
                    T t9 = this.f21301f;
                    this.f21301f = null;
                    this.f21297b.mo20180g(t9);
                }
                this.f21298c.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                this.f21298c.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }

    public C6965d3(C6890i.t<T> tVar, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21293a = tVar;
        this.f21296d = abstractC6889h;
        this.f21294b = j9;
        this.f21295c = timeUnit;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23336f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23336f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21296d.mo19979a();
        a aVar = new a(abstractC7139k, aVarMo19979a, this.f21294b, this.f21295c);
        abstractC7139k.m23796f(aVarMo19979a);
        abstractC7139k.m23796f(aVar);
        this.f21293a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
