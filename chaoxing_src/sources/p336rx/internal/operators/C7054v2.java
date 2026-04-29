package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7054v2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final AbstractC6889h f21929a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f21930f;

        public a(AbstractC7140l abstractC7140l) {
            this.f21930f = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21930f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21930f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21930f.onNext(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21930f.setProducer(interfaceC6888g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.v2$b */
    public class b implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7140l f21932a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.v2$b$a */
        public class a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ AbstractC6889h.a f21934a;

            public a(AbstractC6889h.a aVar) {
                this.f21934a = aVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.f21932a.unsubscribe();
                this.f21934a.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(AbstractC7140l abstractC7140l) {
            this.f21932a = abstractC7140l;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC6889h.a aVarMo19979a = C7054v2.this.f21929a.mo19979a();
            aVarMo19979a.schedule(new a(aVarMo19979a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C7054v2(AbstractC6889h abstractC6889h) {
        this.f21929a = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23546f = m23546f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23546f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23546f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l);
        abstractC7140l.m23799l(C7167e.m23964a(new b(aVar)));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
