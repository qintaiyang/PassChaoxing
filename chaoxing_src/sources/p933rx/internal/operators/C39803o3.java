package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39922k;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.C39673i;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.o3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39803o3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i<? extends T> f144917a;

    /* renamed from: b */
    public final C39625e<?> f144918b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o3$a */
    public class a extends AbstractC39922k<T> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC39922k f144919b;

        public a(AbstractC39922k abstractC39922k) {
            this.f144919b = abstractC39922k;
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f144919b.mo135905g(t11);
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            this.f144919b.onError(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o3$b */
    public class b extends AbstractC39923l<Object> {

        /* renamed from: f */
        public boolean f144921f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39922k f144922g;

        /* renamed from: h */
        public final /* synthetic */ C39949d f144923h;

        public b(AbstractC39922k abstractC39922k, C39949d c39949d) {
            this.f144922g = abstractC39922k;
            this.f144923h = c39949d;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144921f) {
                return;
            }
            this.f144921f = true;
            this.f144923h.m162409b(this.f144922g);
            C39803o3.this.f144917a.m161531j0(this.f144922g);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144921f) {
                C33015c.m134136I(th2);
            } else {
                this.f144921f = true;
                this.f144922g.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(Object obj) {
            onCompleted();
        }
    }

    public C39803o3(C39673i<? extends T> c39673i, C39625e<?> c39625e) {
        this.f144917a = c39673i;
        this.f144918b = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161922f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161922f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k);
        C39949d c39949d = new C39949d();
        abstractC39922k.m162242f(c39949d);
        b bVar = new b(aVar, c39949d);
        c39949d.m162409b(bVar);
        this.f144918b.m161348p5(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
