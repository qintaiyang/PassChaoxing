package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39781k1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39645a f144766a;

    public C39781k1(InterfaceC39645a interfaceC39645a) {
        this.f144766a = interfaceC39645a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161881f = m161881f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161881f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161881f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f144766a.call();
        AbstractC39923l<? super T> abstractC39923lM133291f = C32792h.m133291f(abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM133291f;
    }
}
