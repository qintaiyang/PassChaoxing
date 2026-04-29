package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6959c2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final int f21252a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public int f21253f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21254g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21254g = abstractC7140l2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21254g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21254g.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            int i9 = this.f21253f;
            if (i9 >= C6959c2.this.f21252a) {
                this.f21254g.onNext(t9);
            } else {
                this.f21253f = i9 + 1;
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21254g.setProducer(interfaceC6888g);
            interfaceC6888g.request(C6959c2.this.f21252a);
        }
    }

    public C6959c2(int i9) {
        if (i9 >= 0) {
            this.f21252a = i9;
            return;
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + i9);
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23326f = m23326f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23326f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23326f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
