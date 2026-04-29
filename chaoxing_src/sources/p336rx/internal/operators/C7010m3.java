package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.m3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7010m3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f21603a;

    /* renamed from: b */
    public final AbstractC6889h f21604b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.m3$a */
    public static final class a<T> extends AbstractC7139k<T> implements InterfaceC6862a {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21605b;

        /* renamed from: c */
        public final AbstractC6889h.a f21606c;

        /* renamed from: d */
        public T f21607d;

        /* renamed from: e */
        public Throwable f21608e;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f21607d = t9;
            this.f21606c.schedule(this);
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            this.f21608e = th;
            this.f21606c.schedule(this);
        }

        public a(AbstractC7139k<? super T> abstractC7139k, AbstractC6889h.a aVar) {
            this.f21605b = abstractC7139k;
            this.f21606c = aVar;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Throwable th = this.f21608e;
                if (th != null) {
                    this.f21608e = null;
                    this.f21605b.onError(th);
                } else {
                    T t9 = this.f21607d;
                    this.f21607d = null;
                    this.f21605b.mo20180g(t9);
                }
                this.f21606c.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                this.f21606c.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }

    public C7010m3(C6890i.t<T> tVar, AbstractC6889h abstractC6889h) {
        this.f21603a = tVar;
        this.f21604b = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23452f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23452f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21604b.mo19979a();
        a aVar = new a(abstractC7139k, aVarMo19979a);
        abstractC7139k.m23796f(aVarMo19979a);
        abstractC7139k.m23796f(aVar);
        this.f21603a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
