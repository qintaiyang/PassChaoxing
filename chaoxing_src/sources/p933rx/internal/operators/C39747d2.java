package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.Deque;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39747d2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final int f144513a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final Deque<Object> f144514f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f144515g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144515g = abstractC39923l2;
            this.f144514f = new ArrayDeque();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144515g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144515g.onError(th2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (C39747d2.this.f144513a == 0) {
                this.f144515g.onNext(t11);
                return;
            }
            if (this.f144514f.size() == C39747d2.this.f144513a) {
                this.f144515g.onNext(NotificationLite.m161591e(this.f144514f.removeFirst()));
            } else {
                m162244E(1L);
            }
            this.f144514f.offerLast(NotificationLite.m161596j(t11));
        }
    }

    public C39747d2(int i11) {
        if (i11 >= 0) {
            this.f144513a = i11;
            return;
        }
        throw new IndexOutOfBoundsException("count could not be negative");
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161781f = m161781f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161781f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161781f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
