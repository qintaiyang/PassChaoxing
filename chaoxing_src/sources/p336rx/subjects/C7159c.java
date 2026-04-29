package p336rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5819f;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7159c<T, R> extends AbstractC7160d<T, R> {

    /* renamed from: b */
    public final C5819f<T> f22478b;

    /* renamed from: c */
    public final AbstractC7160d<T, R> f22479c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.c$a */
    public class a implements C6842e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7160d f22480a;

        public a(AbstractC7160d abstractC7160d) {
            this.f22480a = abstractC7160d;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23936f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23936f(AbstractC7140l<? super R> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22480a.m22711H6(abstractC7140l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C7159c(AbstractC7160d<T, R> abstractC7160d) {
        super(new a(abstractC7160d));
        this.f22479c = abstractC7160d;
        this.f22478b = new C5819f<>(abstractC7160d);
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f22478b.onCompleted();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f22478b.onError(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22478b.onNext(t9);
    }

    @Override // p336rx.subjects.AbstractC7160d
    /* renamed from: u7 */
    public boolean mo23122u7() {
        return this.f22479c.mo23122u7();
    }
}
