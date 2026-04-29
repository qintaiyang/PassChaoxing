package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.g3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39763g3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i.t<T> f144638a;

    /* renamed from: b */
    public final InterfaceC39645a f144639b;

    public C39763g3(C39673i.t<T> tVar, InterfaceC39645a interfaceC39645a) {
        this.f144638a = tVar;
        this.f144639b = interfaceC39645a;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161828f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161828f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f144639b.call();
            this.f144638a.call(abstractC39922k);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            abstractC39922k.onError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
