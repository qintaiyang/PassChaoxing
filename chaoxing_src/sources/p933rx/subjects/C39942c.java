package p933rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32790f;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39942c<T, R> extends AbstractC39943d<T, R> {

    /* renamed from: b */
    public final C32790f<T> f145702b;

    /* renamed from: c */
    public final AbstractC39943d<T, R> f145703c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.c$a */
    public class a implements C39625e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39943d f145704a;

        public a(AbstractC39943d abstractC39943d) {
            this.f145704a = abstractC39943d;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162382f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162382f(AbstractC39923l<? super R> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145704a.m161157H6(abstractC39923l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39942c(AbstractC39943d<T, R> abstractC39943d) {
        super(new a(abstractC39943d));
        this.f145703c = abstractC39943d;
        this.f145702b = new C32790f<>(abstractC39943d);
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f145702b.onCompleted();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f145702b.onError(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145702b.onNext(t11);
    }

    @Override // p933rx.subjects.AbstractC39943d
    /* renamed from: u7 */
    public boolean mo161568u7() {
        return this.f145703c.mo161568u7();
    }
}
