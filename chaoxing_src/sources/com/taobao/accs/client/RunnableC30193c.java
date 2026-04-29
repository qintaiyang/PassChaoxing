package com.taobao.accs.client;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.UtilityImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.client.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30193c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ GlobalClientInfo f114836a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30193c(GlobalClientInfo globalClientInfo) {
        this.f114836a = globalClientInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        GlobalClientInfo.f114809c = UtilityImpl.m122518m(GlobalClientInfo.f114807a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
