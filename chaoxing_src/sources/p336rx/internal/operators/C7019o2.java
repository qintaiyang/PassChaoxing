package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.o2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7019o2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, Boolean> f21687a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o2$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ b f21688a;

        public a(b bVar) {
            this.f21688a = bVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21688a.m23475J(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o2$b */
    public final class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21690f;

        /* renamed from: g */
        public boolean f21691g;

        public b(AbstractC7140l<? super T> abstractC7140l) {
            this.f21690f = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21691g) {
                return;
            }
            this.f21690f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21691g) {
                return;
            }
            this.f21690f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21690f.onNext(t9);
            try {
                if (C7019o2.this.f21687a.call(t9).booleanValue()) {
                    this.f21691g = true;
                    this.f21690f.onCompleted();
                    unsubscribe();
                }
            } catch (Throwable th) {
                this.f21691g = true;
                C6847a.m22958g(th, this.f21690f, t9);
                unsubscribe();
            }
        }

        /* renamed from: J */
        public void m23475J(long j9) {
            m23798E(j9);
        }
    }

    public C7019o2(InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        this.f21687a = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23474f = m23474f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23474f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23474f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.setProducer(new a(bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
