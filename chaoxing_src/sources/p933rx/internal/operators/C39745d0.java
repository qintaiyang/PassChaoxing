package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.AssemblyStackTraceException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39745d0<T> implements C39673i.t<T> {

    /* renamed from: c */
    public static volatile boolean f144496c;

    /* renamed from: a */
    public final C39673i.t<T> f144497a;

    /* renamed from: b */
    public final String f144498b = C39735b0.m161755g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d0$a */
    public static final class a<T> extends AbstractC39922k<T> {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f144499b;

        /* renamed from: c */
        public final String f144500c;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f144499b.mo135905g(t11);
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            new AssemblyStackTraceException(this.f144500c).attachTo(th2);
            this.f144499b.onError(th2);
        }

        public a(AbstractC39922k<? super T> abstractC39922k, String str) {
            this.f144499b = abstractC39922k;
            this.f144500c = str;
            abstractC39922k.m162242f(this);
        }
    }

    public C39745d0(C39673i.t<T> tVar) {
        this.f144497a = tVar;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161779f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161779f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f144497a.call(new a(abstractC39922k, this.f144498b));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
