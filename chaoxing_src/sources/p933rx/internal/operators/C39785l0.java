package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39785l0<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<T> f144787a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.l0$a */
    public static final class a<T> extends AbstractC39794n<T, T> {

        /* renamed from: n */
        public static final Object f144788n = new Object();

        @Override // p933rx.internal.operators.AbstractC39794n, p933rx.InterfaceC39631f
        public void onCompleted() {
            Object obj = this.f144839h;
            if (obj == f144788n) {
                m161899J();
            } else {
                m161900K(obj);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144839h = t11;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [R, java.lang.Object] */
        public a(AbstractC39923l<? super T> abstractC39923l) {
            super(abstractC39923l);
            this.f144839h = f144788n;
        }
    }

    public C39785l0(C39625e<T> c39625e) {
        this.f144787a = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161886f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161886f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        new a(abstractC39923l).m161903T(this.f144787a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
