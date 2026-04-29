package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39758f3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i<T> f144613a;

    /* renamed from: b */
    public final InterfaceC39646b<? super T> f144614b;

    /* renamed from: c */
    public final InterfaceC39646b<Throwable> f144615c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f3$a */
    public static final class a<T> extends AbstractC39922k<T> {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f144616b;

        /* renamed from: c */
        public final InterfaceC39646b<? super T> f144617c;

        /* renamed from: d */
        public final InterfaceC39646b<Throwable> f144618d;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            try {
                this.f144617c.call(t11);
                this.f144616b.mo135905g(t11);
            } catch (Throwable th2) {
                C39630a.m161406i(th2, this, t11);
            }
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            try {
                this.f144618d.call(th2);
                this.f144616b.onError(th2);
            } catch (Throwable th3) {
                C39630a.m161402e(th3);
                this.f144616b.onError(new CompositeException(th2, th3));
            }
        }

        public a(AbstractC39922k<? super T> abstractC39922k, InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<Throwable> interfaceC39646b2) {
            this.f144616b = abstractC39922k;
            this.f144617c = interfaceC39646b;
            this.f144618d = interfaceC39646b2;
        }
    }

    public C39758f3(C39673i<T> c39673i, InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<Throwable> interfaceC39646b2) {
        this.f144613a = c39673i;
        this.f144614b = interfaceC39646b;
        this.f144615c = interfaceC39646b2;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161820f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161820f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k, this.f144614b, this.f144615c);
        abstractC39922k.m162242f(aVar);
        this.f144613a.m161531j0(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
