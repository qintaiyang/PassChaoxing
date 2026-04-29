package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C5933f;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6969e2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final long f21355a;

    /* renamed from: b */
    public final AbstractC6889h f21356b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public Deque<C5933f<T>> f21357f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21358g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21358g = abstractC7140l2;
            this.f21357f = new ArrayDeque();
        }

        /* renamed from: J */
        public final void m23362J(long j9) {
            long j10 = j9 - C6969e2.this.f21355a;
            while (!this.f21357f.isEmpty()) {
                C5933f<T> first = this.f21357f.getFirst();
                if (first.m20003a() >= j10) {
                    return;
                }
                this.f21357f.removeFirst();
                this.f21358g.onNext(first.m20004b());
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            m23362J(C6969e2.this.f21356b.mo19993b());
            this.f21358g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21358g.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long jMo19993b = C6969e2.this.f21356b.mo19993b();
            m23362J(jMo19993b);
            this.f21357f.offerLast(new C5933f<>(jMo19993b, t9));
        }
    }

    public C6969e2(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21355a = timeUnit.toMillis(j9);
        this.f21356b = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23361f = m23361f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23361f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23361f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
