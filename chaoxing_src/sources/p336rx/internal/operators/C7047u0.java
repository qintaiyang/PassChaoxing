package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7047u0<T> implements C6842e.b<Boolean, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, Boolean> f21875a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u0$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f21876f;

        /* renamed from: g */
        public final /* synthetic */ SingleDelayedProducer f21877g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f21878h;

        public a(SingleDelayedProducer singleDelayedProducer, AbstractC7140l abstractC7140l) {
            this.f21877g = singleDelayedProducer;
            this.f21878h = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21876f) {
                return;
            }
            this.f21876f = true;
            this.f21877g.setValue(Boolean.TRUE);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21876f) {
                C5874c.m19755I(th);
            } else {
                this.f21876f = true;
                this.f21878h.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21876f) {
                return;
            }
            try {
                if (C7047u0.this.f21875a.call(t9).booleanValue()) {
                    return;
                }
                this.f21876f = true;
                this.f21877g.setValue(Boolean.FALSE);
                unsubscribe();
            } catch (Throwable th) {
                C6847a.m22958g(th, this, t9);
            }
        }
    }

    public C7047u0(InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        this.f21875a = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23532f = m23532f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23532f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23532f(AbstractC7140l<? super Boolean> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC7140l);
        a aVar = new a(singleDelayedProducer, abstractC7140l);
        abstractC7140l.m23799l(aVar);
        abstractC7140l.setProducer(singleDelayedProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
