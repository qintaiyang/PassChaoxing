package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7036s<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<? extends T> f21810a;

    /* renamed from: b */
    public final long f21811b;

    /* renamed from: c */
    public final TimeUnit f21812c;

    /* renamed from: d */
    public final AbstractC6889h f21813d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.s$a */
    public class a implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7140l f21814a;

        public a(AbstractC7140l abstractC7140l) {
            this.f21814a = abstractC7140l;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.f21814a.isUnsubscribed()) {
                C7036s.this.f21810a.m22711H6(C5821h.m19604f(this.f21814a));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C7036s(C6842e<? extends T> c6842e, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21810a = c6842e;
        this.f21811b = j9;
        this.f21812c = timeUnit;
        this.f21813d = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23508f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23508f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21813d.mo19979a();
        abstractC7140l.m23799l(aVarMo19979a);
        aVarMo19979a.schedule(new a(abstractC7140l), this.f21811b, this.f21812c);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
