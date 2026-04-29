package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7139k;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.C6890i;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.o3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7020o3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i<? extends T> f21693a;

    /* renamed from: b */
    public final C6842e<?> f21694b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o3$a */
    public class a extends AbstractC7139k<T> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC7139k f21695b;

        public a(AbstractC7139k abstractC7139k) {
            this.f21695b = abstractC7139k;
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f21695b.mo20180g(t9);
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            this.f21695b.onError(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o3$b */
    public class b extends AbstractC7140l<Object> {

        /* renamed from: f */
        public boolean f21697f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7139k f21698g;

        /* renamed from: h */
        public final /* synthetic */ C7166d f21699h;

        public b(AbstractC7139k abstractC7139k, C7166d c7166d) {
            this.f21698g = abstractC7139k;
            this.f21699h = c7166d;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21697f) {
                return;
            }
            this.f21697f = true;
            this.f21699h.m23963b(this.f21698g);
            C7020o3.this.f21693a.m23085j0(this.f21698g);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21697f) {
                C5874c.m19755I(th);
            } else {
                this.f21697f = true;
                this.f21698g.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(Object obj) {
            onCompleted();
        }
    }

    public C7020o3(C6890i<? extends T> c6890i, C6842e<?> c6842e) {
        this.f21693a = c6890i;
        this.f21694b = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23476f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23476f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k);
        C7166d c7166d = new C7166d();
        abstractC7139k.m23796f(c7166d);
        b bVar = new b(aVar, c7166d);
        c7166d.m23963b(bVar);
        this.f21694b.m22902p5(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
