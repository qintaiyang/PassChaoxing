package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30216c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AbstractC30214a f114963a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30216c(AbstractC30214a abstractC30214a) {
        this.f114963a = abstractC30214a;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f114963a.f114946e.m122320c()) {
            ALog.m122467e(this.f114963a.mo122385d(), "receive ping time out! ", new Object[0]);
            AbstractC30220g.m122397a(this.f114963a.f114945d).m122401c();
            this.f114963a.mo122372a("", false, "receive ping timeout");
            this.f114963a.f114946e.m122309a(-12);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
