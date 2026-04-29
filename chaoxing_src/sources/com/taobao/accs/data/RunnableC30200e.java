package com.taobao.accs.data;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.p440ut.monitor.TrafficsMonitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.data.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30200e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ TrafficsMonitor.C30245a f114904a;

    /* renamed from: b */
    final /* synthetic */ C30199d f114905b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30200e(C30199d c30199d, TrafficsMonitor.C30245a c30245a) {
        this.f114905b = c30199d;
        this.f114904a = c30245a;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        TrafficsMonitor trafficsMonitor = this.f114905b.f114890c;
        if (trafficsMonitor != null) {
            trafficsMonitor.m122464a(this.f114904a);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
