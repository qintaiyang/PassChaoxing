package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C5932e;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.r2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7034r2<T> implements C6842e.b<C5932e<T>, T> {

    /* renamed from: a */
    public final AbstractC6889h f21805a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.r2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public long f21806f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21807g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21807g = abstractC7140l2;
            this.f21806f = C7034r2.this.f21805a.mo19993b();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21807g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21807g.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long jMo19993b = C7034r2.this.f21805a.mo19993b();
            this.f21807g.onNext(new C5932e(jMo19993b - this.f21806f, t9));
            this.f21806f = jMo19993b;
        }
    }

    public C7034r2(AbstractC6889h abstractC6889h) {
        this.f21805a = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23507f = m23507f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23507f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23507f(AbstractC7140l<? super C5932e<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
