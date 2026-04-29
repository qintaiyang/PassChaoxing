package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import f90.C33015c;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.subscriptions.C39949d;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39824t<T, U> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<? extends T> f145063a;

    /* renamed from: b */
    public final C39625e<U> f145064b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t$a */
    public class a extends AbstractC39923l<U> {

        /* renamed from: f */
        public boolean f145065f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f145066g;

        /* renamed from: h */
        public final /* synthetic */ C39949d f145067h;

        public a(AbstractC39923l abstractC39923l, C39949d c39949d) {
            this.f145066g = abstractC39923l;
            this.f145067h = c39949d;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145065f) {
                return;
            }
            this.f145065f = true;
            this.f145067h.m162409b(C39950e.m162414e());
            C39824t.this.f145063a.m161157H6(this.f145066g);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f145065f) {
                C33015c.m134136I(th2);
            } else {
                this.f145065f = true;
                this.f145066g.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(U u11) {
            onCompleted();
        }
    }

    public C39824t(C39625e<? extends T> c39625e, C39625e<U> c39625e2) {
        this.f145063a = c39625e;
        this.f145064b = c39625e2;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161967f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161967f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39949d c39949d = new C39949d();
        abstractC39923l.m162245l(c39949d);
        a aVar = new a(C32792h.m133291f(abstractC39923l), c39949d);
        c39949d.m162409b(aVar);
        this.f145064b.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
