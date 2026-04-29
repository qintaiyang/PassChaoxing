package com.taobao.accs.antibrush;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.antibrush.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30176a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AntiBrush f114796a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30176a(AntiBrush antiBrush) {
        this.f114796a = antiBrush;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ALog.m122467e("AntiBrush", "anti bursh timeout", new Object[0]);
        AntiBrush.onResult(this.f114796a.mContext, false);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
