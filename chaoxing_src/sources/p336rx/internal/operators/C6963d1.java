package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6963d1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final long f21277a;

    /* renamed from: b */
    public final TimeUnit f21278b;

    /* renamed from: c */
    public final AbstractC6889h f21279c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d1$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f21280f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC6889h.a f21281g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f21282h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.d1$a$a, reason: collision with other inner class name */
        public class C8006a implements InterfaceC6862a {
            public C8006a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                if (!aVar.f21280f) {
                    aVar.f21280f = true;
                    aVar.f21282h.onCompleted();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.d1$a$b */
        public class b implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ Throwable f21285a;

            public b(Throwable th) {
                this.f21285a = th;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                if (!aVar.f21280f) {
                    aVar.f21280f = true;
                    aVar.f21282h.onError(this.f21285a);
                    a.this.f21281g.unsubscribe();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.d1$a$c */
        public class c implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ Object f21287a;

            public c(Object obj) {
                this.f21287a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                if (!aVar.f21280f) {
                    aVar.f21282h.onNext(this.f21287a);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC6889h.a aVar, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21281g = aVar;
            this.f21282h = abstractC7140l2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            AbstractC6889h.a aVar = this.f21281g;
            C8006a c8006a = new C8006a();
            C6963d1 c6963d1 = C6963d1.this;
            aVar.schedule(c8006a, c6963d1.f21277a, c6963d1.f21278b);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21281g.schedule(new b(th));
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            AbstractC6889h.a aVar = this.f21281g;
            c cVar = new c(t9);
            C6963d1 c6963d1 = C6963d1.this;
            aVar.schedule(cVar, c6963d1.f21277a, c6963d1.f21278b);
        }
    }

    public C6963d1(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21277a = j9;
        this.f21278b = timeUnit;
        this.f21279c = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23334f = m23334f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23334f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23334f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21279c.mo19979a();
        abstractC7140l.m23799l(aVarMo19979a);
        a aVar = new a(abstractC7140l, aVarMo19979a, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
