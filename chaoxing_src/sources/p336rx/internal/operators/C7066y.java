package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7066y<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final Callable<? extends T> f22025a;

    public C7066y(Callable<? extends T> callable) {
        this.f22025a = callable;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23580f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23580f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC7140l);
        abstractC7140l.setProducer(singleDelayedProducer);
        try {
            singleDelayedProducer.setValue(this.f22025a.call());
        } catch (Throwable th) {
            C6847a.m22957f(th, abstractC7140l);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
