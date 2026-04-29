package com.taobao.accs.data;

import anet.channel.appmonitor.AppMonitor;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.p440ut.monitor.AssembleMonitor;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.data.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30198c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C30196a f114887a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30198c(C30196a c30196a) {
        this.f114887a = c30196a;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        synchronized (this.f114887a) {
            try {
                if (this.f114887a.f114883f == 0) {
                    ALog.m122467e("AssembleMessage", "timeout", "dataId", this.f114887a.f114879b);
                    this.f114887a.f114883f = 1;
                    this.f114887a.f114885h.clear();
                    AppMonitor.getInstance().commitStat(new AssembleMonitor(this.f114887a.f114879b, String.valueOf(this.f114887a.f114883f)));
                }
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
