package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39922k;
import p933rx.C39622b;
import p933rx.C39673i;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39759g<T> implements C39622b.j0 {

    /* renamed from: a */
    public final C39673i<T> f144619a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends C39622b> f144620b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g$a */
    public static final class a<T> extends AbstractC39922k<T> implements InterfaceC39624d {

        /* renamed from: b */
        public final InterfaceC39624d f144621b;

        /* renamed from: c */
        public final InterfaceC39659o<? super T, ? extends C39622b> f144622c;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            try {
                C39622b c39622bCall = this.f144622c.call(t11);
                if (c39622bCall == null) {
                    onError(new NullPointerException("The mapper returned a null Completable"));
                } else {
                    c39622bCall.m160943q0(this);
                }
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            this.f144621b.onCompleted();
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            this.f144621b.onError(th2);
        }

        public a(InterfaceC39624d interfaceC39624d, InterfaceC39659o<? super T, ? extends C39622b> interfaceC39659o) {
            this.f144621b = interfaceC39624d;
            this.f144622c = interfaceC39659o;
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            m162242f(interfaceC39924m);
        }
    }

    public C39759g(C39673i<T> c39673i, InterfaceC39659o<? super T, ? extends C39622b> interfaceC39659o) {
        this.f144619a = c39673i;
        this.f144620b = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161821f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161821f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(interfaceC39624d, this.f144620b);
        interfaceC39624d.onSubscribe(aVar);
        this.f144619a.m161531j0(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
