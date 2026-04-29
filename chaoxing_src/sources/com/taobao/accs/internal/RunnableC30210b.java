package com.taobao.accs.internal;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.InterfaceC30190c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30210b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ InterfaceC30190c f114933a;

    /* renamed from: b */
    final /* synthetic */ ACCSManagerImpl f114934b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30210b(ACCSManagerImpl aCCSManagerImpl, InterfaceC30190c interfaceC30190c) {
        this.f114934b = aCCSManagerImpl;
        this.f114933a = interfaceC30190c;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        InterfaceC30190c interfaceC30190c = this.f114933a;
        if (interfaceC30190c != null) {
            interfaceC30190c.mo122246a(true, false);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
