package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.subscriptions.C7166d;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7041t<T, U> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<? extends T> f21839a;

    /* renamed from: b */
    public final C6842e<U> f21840b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t$a */
    public class a extends AbstractC7140l<U> {

        /* renamed from: f */
        public boolean f21841f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21842g;

        /* renamed from: h */
        public final /* synthetic */ C7166d f21843h;

        public a(AbstractC7140l abstractC7140l, C7166d c7166d) {
            this.f21842g = abstractC7140l;
            this.f21843h = c7166d;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21841f) {
                return;
            }
            this.f21841f = true;
            this.f21843h.m23963b(C7167e.m23968e());
            C7041t.this.f21839a.m22711H6(this.f21842g);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21841f) {
                C5874c.m19755I(th);
            } else {
                this.f21841f = true;
                this.f21842g.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(U u9) {
            onCompleted();
        }
    }

    public C7041t(C6842e<? extends T> c6842e, C6842e<U> c6842e2) {
        this.f21839a = c6842e;
        this.f21840b = c6842e2;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23521f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23521f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7166d c7166d = new C7166d();
        abstractC7140l.m23799l(c7166d);
        a aVar = new a(C5821h.m19604f(abstractC7140l), c7166d);
        c7166d.m23963b(aVar);
        this.f21840b.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
