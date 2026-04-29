package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorThrowable;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.p3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39808p3<T, R> implements C39673i.t<R> {

    /* renamed from: a */
    public final C39673i<T> f144948a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends R> f144949b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p3$a */
    public static final class a<T, R> extends AbstractC39922k<T> {

        /* renamed from: b */
        public final AbstractC39922k<? super R> f144950b;

        /* renamed from: c */
        public final InterfaceC39659o<? super T, ? extends R> f144951c;

        /* renamed from: d */
        public boolean f144952d;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            try {
                this.f144950b.mo135905g(this.f144951c.call(t11));
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th2, t11));
            }
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            if (this.f144952d) {
                C33015c.m134136I(th2);
            } else {
                this.f144952d = true;
                this.f144950b.onError(th2);
            }
        }

        public a(AbstractC39922k<? super R> abstractC39922k, InterfaceC39659o<? super T, ? extends R> interfaceC39659o) {
            this.f144950b = abstractC39922k;
            this.f144951c = interfaceC39659o;
        }
    }

    public C39808p3(C39673i<T> c39673i, InterfaceC39659o<? super T, ? extends R> interfaceC39659o) {
        this.f144948a = c39673i;
        this.f144949b = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161932f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161932f(AbstractC39922k<? super R> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k, this.f144949b);
        abstractC39922k.m162242f(aVar);
        this.f144948a.m161531j0(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
