package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7002l0<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<T> f21563a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.l0$a */
    public static final class a<T> extends AbstractC7011n<T, T> {

        /* renamed from: n */
        public static final Object f21564n = new Object();

        @Override // p336rx.internal.operators.AbstractC7011n, p336rx.InterfaceC6848f
        public void onCompleted() {
            Object obj = this.f21615h;
            if (obj == f21564n) {
                m23453J();
            } else {
                m23454K(obj);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21615h = t9;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [R, java.lang.Object] */
        public a(AbstractC7140l<? super T> abstractC7140l) {
            super(abstractC7140l);
            this.f21615h = f21564n;
        }
    }

    public C7002l0(C6842e<T> c6842e) {
        this.f21563a = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23440f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23440f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        new a(abstractC7140l).m23457T(this.f21563a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
