package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.e3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39753e3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i<T> f144584a;

    /* renamed from: b */
    public final InterfaceC39645a f144585b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e3$a */
    public static final class a<T> extends AbstractC39922k<T> {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f144586b;

        /* renamed from: c */
        public final InterfaceC39645a f144587c;

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            try {
                this.f144586b.mo135905g(t11);
            } finally {
                m161810l();
            }
        }

        /* renamed from: l */
        public void m161810l() {
            try {
                this.f144587c.call();
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                C33015c.m134136I(th2);
            }
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            try {
                this.f144586b.onError(th2);
            } finally {
                m161810l();
            }
        }

        public a(AbstractC39922k<? super T> abstractC39922k, InterfaceC39645a interfaceC39645a) {
            this.f144586b = abstractC39922k;
            this.f144587c = interfaceC39645a;
        }
    }

    public C39753e3(C39673i<T> c39673i, InterfaceC39645a interfaceC39645a) {
        this.f144584a = c39673i;
        this.f144585b = interfaceC39645a;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161809f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161809f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k, this.f144585b);
        abstractC39922k.m162242f(aVar);
        this.f144584a.m161531j0(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
