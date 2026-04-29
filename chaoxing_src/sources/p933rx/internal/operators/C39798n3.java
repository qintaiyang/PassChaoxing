package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.n3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39798n3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i.t<T> f144878a;

    /* renamed from: b */
    public final InterfaceC39659o<Throwable, ? extends T> f144879b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n3$a */
    public static final class a<T> extends AbstractC39922k<T> {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f144880b;

        /* renamed from: c */
        public final InterfaceC39659o<Throwable, ? extends T> f144881c;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f144880b.mo135905g(t11);
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            try {
                this.f144880b.mo135905g(this.f144881c.call(th2));
            } catch (Throwable th3) {
                C39630a.m161402e(th3);
                this.f144880b.onError(th3);
            }
        }

        public a(AbstractC39922k<? super T> abstractC39922k, InterfaceC39659o<Throwable, ? extends T> interfaceC39659o) {
            this.f144880b = abstractC39922k;
            this.f144881c = interfaceC39659o;
        }
    }

    public C39798n3(C39673i.t<T> tVar, InterfaceC39659o<Throwable, ? extends T> interfaceC39659o) {
        this.f144878a = tVar;
        this.f144879b = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161913f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161913f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k, this.f144879b);
        abstractC39922k.m162242f(aVar);
        this.f144878a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
