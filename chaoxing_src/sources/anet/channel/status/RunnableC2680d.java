package anet.channel.status;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.status.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2680d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ NetworkStatusMonitor$2 f2301a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2680d(NetworkStatusMonitor$2 networkStatusMonitor$2) {
        this.f2301a = networkStatusMonitor$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C2678b.m2556d();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
