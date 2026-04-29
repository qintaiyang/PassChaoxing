package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.AssemblyStackTraceException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6962d0<T> implements C6890i.t<T> {

    /* renamed from: c */
    public static volatile boolean f21272c;

    /* renamed from: a */
    public final C6890i.t<T> f21273a;

    /* renamed from: b */
    public final String f21274b = C6952b0.m23309g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d0$a */
    public static final class a<T> extends AbstractC7139k<T> {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21275b;

        /* renamed from: c */
        public final String f21276c;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f21275b.mo20180g(t9);
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            new AssemblyStackTraceException(this.f21276c).attachTo(th);
            this.f21275b.onError(th);
        }

        public a(AbstractC7139k<? super T> abstractC7139k, String str) {
            this.f21275b = abstractC7139k;
            this.f21276c = str;
            abstractC7139k.m23796f(this);
        }
    }

    public C6962d0(C6890i.t<T> tVar) {
        this.f21273a = tVar;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23333f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23333f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f21273a.call(new a(abstractC7139k, this.f21274b));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
