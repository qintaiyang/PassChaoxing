package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceCallableC6875n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7046u<T, U> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<? extends T> f21871a;

    /* renamed from: b */
    public final InterfaceCallableC6875n<? extends C6842e<U>> f21872b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u$a */
    public class a extends AbstractC7140l<U> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f21873f;

        public a(AbstractC7140l abstractC7140l) {
            this.f21873f = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            C7046u.this.f21871a.m22711H6(C5821h.m19604f(this.f21873f));
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21873f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(U u9) {
        }
    }

    public C7046u(C6842e<? extends T> c6842e, InterfaceCallableC6875n<? extends C6842e<U>> interfaceCallableC6875n) {
        this.f21871a = c6842e;
        this.f21872b = interfaceCallableC6875n;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23531f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23531f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f21872b.call().m22679B5(1).m22711H6(new a(abstractC7140l));
        } catch (Throwable th) {
            C6847a.m22957f(th, abstractC7140l);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
