package com.taobao.accs.net;

import anet.channel.strategy.StrategyCenter;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30223j implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C30222i f114979a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30223j(C30222i c30222i) {
        this.f114979a = c30222i;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        StrategyCenter.getInstance().saveData();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
