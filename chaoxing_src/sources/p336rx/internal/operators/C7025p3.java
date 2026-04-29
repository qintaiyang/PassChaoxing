package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorThrowable;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.p3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7025p3<T, R> implements C6890i.t<R> {

    /* renamed from: a */
    public final C6890i<T> f21724a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends R> f21725b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p3$a */
    public static final class a<T, R> extends AbstractC7139k<T> {

        /* renamed from: b */
        public final AbstractC7139k<? super R> f21726b;

        /* renamed from: c */
        public final InterfaceC6876o<? super T, ? extends R> f21727c;

        /* renamed from: d */
        public boolean f21728d;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            try {
                this.f21726b.mo20180g(this.f21727c.call(t9));
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th, t9));
            }
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            if (this.f21728d) {
                C5874c.m19755I(th);
            } else {
                this.f21728d = true;
                this.f21726b.onError(th);
            }
        }

        public a(AbstractC7139k<? super R> abstractC7139k, InterfaceC6876o<? super T, ? extends R> interfaceC6876o) {
            this.f21726b = abstractC7139k;
            this.f21727c = interfaceC6876o;
        }
    }

    public C7025p3(C6890i<T> c6890i, InterfaceC6876o<? super T, ? extends R> interfaceC6876o) {
        this.f21724a = c6890i;
        this.f21725b = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23486f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23486f(AbstractC7139k<? super R> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k, this.f21725b);
        abstractC7139k.m23796f(aVar);
        this.f21724a.m23085j0(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
