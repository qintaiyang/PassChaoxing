package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7029q2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final long f21775a;

    /* renamed from: b */
    public final AbstractC6889h f21776b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public long f21777f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21778g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21778g = abstractC7140l2;
            this.f21777f = -1L;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21778g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21778g.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long jMo19993b = C7029q2.this.f21776b.mo19993b();
            long j9 = this.f21777f;
            if (j9 == -1 || jMo19993b < j9 || jMo19993b - j9 >= C7029q2.this.f21775a) {
                this.f21777f = jMo19993b;
                this.f21778g.onNext(t9);
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    public C7029q2(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21775a = timeUnit.toMillis(j9);
        this.f21776b = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23497f = m23497f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23497f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23497f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
