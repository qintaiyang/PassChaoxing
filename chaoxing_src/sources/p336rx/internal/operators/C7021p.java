package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6864c;
import p336rx.functions.InterfaceCallableC6875n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7021p<T, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<T> f21701a;

    /* renamed from: b */
    public final InterfaceCallableC6875n<R> f21702b;

    /* renamed from: c */
    public final InterfaceC6864c<R, ? super T> f21703c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p$a */
    public static final class a<T, R> extends AbstractC7016o<T, R> {

        /* renamed from: o */
        public final InterfaceC6864c<R, ? super T> f21704o;

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21658n) {
                return;
            }
            try {
                this.f21704o.mo23000j(this.f21615h, t9);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(th);
            }
        }

        public a(AbstractC7140l<? super R> abstractC7140l, R r9, InterfaceC6864c<R, ? super T> interfaceC6864c) {
            super(abstractC7140l);
            this.f21615h = r9;
            this.f21614g = true;
            this.f21704o = interfaceC6864c;
        }
    }

    public C7021p(C6842e<T> c6842e, InterfaceCallableC6875n<R> interfaceCallableC6875n, InterfaceC6864c<R, ? super T> interfaceC6864c) {
        this.f21701a = c6842e;
        this.f21702b = interfaceCallableC6875n;
        this.f21703c = interfaceC6864c;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23477f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23477f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            new a(abstractC7140l, this.f21702b.call(), this.f21703c).m23457T(this.f21701a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            abstractC7140l.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
