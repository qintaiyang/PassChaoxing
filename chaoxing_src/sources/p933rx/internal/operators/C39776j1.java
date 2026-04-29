package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39776j1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39646b<? super Long> f144734a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.j1$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ b f144735a;

        public a(b bVar) {
            this.f144735a = bVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            C39776j1.this.f144734a.call(Long.valueOf(j11));
            this.f144735a.m161874K(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.j1$b */
    public static final class b<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144737f;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144737f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144737f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144737f.onNext(t11);
        }

        public b(AbstractC39923l<? super T> abstractC39923l) {
            this.f144737f = abstractC39923l;
            m162244E(0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: K */
        public void m161874K(long j11) {
            m162244E(j11);
        }
    }

    public C39776j1(InterfaceC39646b<? super Long> interfaceC39646b) {
        this.f144734a = interfaceC39646b;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161872f = m161872f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161872f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161872f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l);
        abstractC39923l.setProducer(new a(bVar));
        abstractC39923l.m162245l(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
