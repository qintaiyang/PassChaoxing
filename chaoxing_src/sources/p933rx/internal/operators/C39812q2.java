package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39812q2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final long f144999a;

    /* renamed from: b */
    public final AbstractC39672h f145000b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public long f145001f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f145002g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f145002g = abstractC39923l2;
            this.f145001f = -1L;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145002g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145002g.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long jMo135088b = C39812q2.this.f145000b.mo135088b();
            long j11 = this.f145001f;
            if (j11 == -1 || jMo135088b < j11 || jMo135088b - j11 >= C39812q2.this.f144999a) {
                this.f145001f = jMo135088b;
                this.f145002g.onNext(t11);
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    public C39812q2(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144999a = timeUnit.toMillis(j11);
        this.f145000b = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161943f = m161943f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161943f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161943f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
