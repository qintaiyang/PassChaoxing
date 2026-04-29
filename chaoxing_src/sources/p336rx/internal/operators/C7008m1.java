package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7008m1<T> implements C6842e.b<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.m1$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f21596f;

        public a(AbstractC7140l abstractC7140l) {
            this.f21596f = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21596f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21596f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.m1$b */
    public static final class b {

        /* renamed from: a */
        public static final C7008m1<?> f21598a = new C7008m1<>();
    }

    /* renamed from: g */
    public static <T> C7008m1<T> m23449g() {
        return (C7008m1<T>) b.f21598a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23450f = m23450f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23450f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23450f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l);
        abstractC7140l.m23799l(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
