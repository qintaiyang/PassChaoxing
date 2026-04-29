package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39791m1<T> implements C39625e.b<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.m1$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f144820f;

        public a(AbstractC39923l abstractC39923l) {
            this.f144820f = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144820f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144820f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.m1$b */
    public static final class b {

        /* renamed from: a */
        public static final C39791m1<?> f144822a = new C39791m1<>();
    }

    /* renamed from: g */
    public static <T> C39791m1<T> m161895g() {
        return (C39791m1<T>) b.f144822a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161896f = m161896f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161896f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161896f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l);
        abstractC39923l.m162245l(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
