package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C33325f;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39752e2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final long f144579a;

    /* renamed from: b */
    public final AbstractC39672h f144580b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public Deque<C33325f<T>> f144581f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f144582g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144582g = abstractC39923l2;
            this.f144581f = new ArrayDeque();
        }

        /* renamed from: J */
        public final void m161808J(long j11) {
            long j12 = j11 - C39752e2.this.f144579a;
            while (!this.f144581f.isEmpty()) {
                C33325f<T> first = this.f144581f.getFirst();
                if (first.m135098a() >= j12) {
                    return;
                }
                this.f144581f.removeFirst();
                this.f144582g.onNext(first.m135099b());
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            m161808J(C39752e2.this.f144580b.mo135088b());
            this.f144582g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144582g.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long jMo135088b = C39752e2.this.f144580b.mo135088b();
            m161808J(jMo135088b);
            this.f144581f.offerLast(new C33325f<>(jMo135088b, t11));
        }
    }

    public C39752e2(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144579a = timeUnit.toMillis(j11);
        this.f144580b = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161807f = m161807f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161807f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161807f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
