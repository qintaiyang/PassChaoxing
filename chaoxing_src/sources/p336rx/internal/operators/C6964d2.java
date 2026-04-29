package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.Deque;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6964d2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final int f21289a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.d2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final Deque<Object> f21290f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21291g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21291g = abstractC7140l2;
            this.f21290f = new ArrayDeque();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21291g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21291g.onError(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (C6964d2.this.f21289a == 0) {
                this.f21291g.onNext(t9);
                return;
            }
            if (this.f21290f.size() == C6964d2.this.f21289a) {
                this.f21291g.onNext(NotificationLite.m23145e(this.f21290f.removeFirst()));
            } else {
                m23798E(1L);
            }
            this.f21290f.offerLast(NotificationLite.m23150j(t9));
        }
    }

    public C6964d2(int i9) {
        if (i9 >= 0) {
            this.f21289a = i9;
            return;
        }
        throw new IndexOutOfBoundsException("count could not be negative");
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23335f = m23335f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23335f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23335f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
