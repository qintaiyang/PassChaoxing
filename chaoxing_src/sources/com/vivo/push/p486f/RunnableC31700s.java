package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.p481b.C31633n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31700s implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C31633n f121453a;

    /* renamed from: b */
    final /* synthetic */ C31699r f121454b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31700s(C31699r c31699r, C31633n c31633n) {
        this.f121454b = c31699r;
        this.f121453a = c31633n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31699r c31699r = this.f121454b;
        ((AbstractC31673aa) c31699r).f121419b.onLog(((AbstractRunnableC31762s) c31699r).f121596a, this.f121453a.m127696d(), this.f121453a.m127697e(), this.f121453a.m127698f());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
