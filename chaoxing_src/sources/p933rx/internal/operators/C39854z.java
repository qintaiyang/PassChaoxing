package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39854z<T, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e.a<T> f145297a;

    /* renamed from: b */
    public final C39625e.b<? extends R, ? super T> f145298b;

    public C39854z(C39625e.a<T> aVar, C39625e.b<? extends R, ? super T> bVar) {
        this.f145297a = aVar;
        this.f145298b = bVar;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m162039f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m162039f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            AbstractC39923l<? super T> abstractC39923lCall = C33015c.m134140M(this.f145298b).call(abstractC39923l);
            try {
                abstractC39923lCall.onStart();
                this.f145297a.call(abstractC39923lCall);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                abstractC39923lCall.onError(th2);
            }
        } catch (Throwable th3) {
            C39630a.m161402e(th3);
            abstractC39923l.onError(th3);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
