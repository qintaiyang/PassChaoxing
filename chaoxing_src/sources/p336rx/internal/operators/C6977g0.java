package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6877p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6977g0<T, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<T> f21399a;

    /* renamed from: b */
    public final R f21400b;

    /* renamed from: c */
    public final InterfaceC6877p<R, ? super T, R> f21401c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g0$a */
    public static final class a<T, R> extends AbstractC7011n<T, R> {

        /* renamed from: n */
        public final InterfaceC6877p<R, ? super T, R> f21402n;

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                this.f21615h = this.f21402n.mo19828j(this.f21615h, t9);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                this.f21613f.onError(th);
            }
        }

        public a(AbstractC7140l<? super R> abstractC7140l, R r9, InterfaceC6877p<R, ? super T, R> interfaceC6877p) {
            super(abstractC7140l);
            this.f21615h = r9;
            this.f21614g = true;
            this.f21402n = interfaceC6877p;
        }
    }

    public C6977g0(C6842e<T> c6842e, R r9, InterfaceC6877p<R, ? super T, R> interfaceC6877p) {
        this.f21399a = c6842e;
        this.f21400b = r9;
        this.f21401c = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23376f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23376f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        new a(abstractC7140l, this.f21400b, this.f21401c).m23457T(this.f21399a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
