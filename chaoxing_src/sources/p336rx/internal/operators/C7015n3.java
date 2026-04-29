package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.n3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7015n3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f21654a;

    /* renamed from: b */
    public final InterfaceC6876o<Throwable, ? extends T> f21655b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n3$a */
    public static final class a<T> extends AbstractC7139k<T> {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21656b;

        /* renamed from: c */
        public final InterfaceC6876o<Throwable, ? extends T> f21657c;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f21656b.mo20180g(t9);
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            try {
                this.f21656b.mo20180g(this.f21657c.call(th));
            } catch (Throwable th2) {
                C6847a.m22956e(th2);
                this.f21656b.onError(th2);
            }
        }

        public a(AbstractC7139k<? super T> abstractC7139k, InterfaceC6876o<Throwable, ? extends T> interfaceC6876o) {
            this.f21656b = abstractC7139k;
            this.f21657c = interfaceC6876o;
        }
    }

    public C7015n3(C6890i.t<T> tVar, InterfaceC6876o<Throwable, ? extends T> interfaceC6876o) {
        this.f21654a = tVar;
        this.f21655b = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23467f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23467f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k, this.f21655b);
        abstractC7139k.m23796f(aVar);
        this.f21654a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
