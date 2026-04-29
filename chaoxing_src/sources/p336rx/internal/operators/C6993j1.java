package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6993j1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6863b<? super Long> f21510a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.j1$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ b f21511a;

        public a(b bVar) {
            this.f21511a = bVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            C6993j1.this.f21510a.call(Long.valueOf(j9));
            this.f21511a.m23428K(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.j1$b */
    public static final class b<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21513f;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21513f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21513f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21513f.onNext(t9);
        }

        public b(AbstractC7140l<? super T> abstractC7140l) {
            this.f21513f = abstractC7140l;
            m23798E(0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: K */
        public void m23428K(long j9) {
            m23798E(j9);
        }
    }

    public C6993j1(InterfaceC6863b<? super Long> interfaceC6863b) {
        this.f21510a = interfaceC6863b;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23426f = m23426f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23426f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23426f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l);
        abstractC7140l.setProducer(new a(bVar));
        abstractC7140l.m23799l(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
