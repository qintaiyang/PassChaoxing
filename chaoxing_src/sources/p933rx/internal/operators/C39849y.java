package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39849y<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final Callable<? extends T> f145249a;

    public C39849y(Callable<? extends T> callable) {
        this.f145249a = callable;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m162026f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m162026f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC39923l);
        abstractC39923l.setProducer(singleDelayedProducer);
        try {
            singleDelayedProducer.setValue(this.f145249a.call());
        } catch (Throwable th2) {
            C39630a.m161403f(th2, abstractC39923l);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
