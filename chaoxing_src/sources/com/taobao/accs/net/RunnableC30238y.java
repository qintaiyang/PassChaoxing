package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30238y implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f115049a;

    /* renamed from: b */
    final /* synthetic */ C30235v f115050b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30238y(C30235v c30235v, String str) {
        this.f115050b = c30235v;
        this.f115049a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = this.f115049a;
        if (str != null && str.equals(this.f115050b.f115028O) && this.f115050b.f115034t == 2) {
            this.f115050b.f115024K = false;
            this.f115050b.f115026M = true;
            this.f115050b.m122445o();
            this.f115050b.f115022I.setCloseReason("conn timeout");
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
