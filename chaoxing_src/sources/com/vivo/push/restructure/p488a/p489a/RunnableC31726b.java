package com.vivo.push.restructure.p488a.p489a;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.restructure.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31726b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AbstractC31725a f121537a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31726b(AbstractC31725a abstractC31725a) {
        this.f121537a = abstractC31725a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f121537a.m127932d();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
