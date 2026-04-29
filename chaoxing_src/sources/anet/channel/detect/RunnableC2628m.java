package anet.channel.detect;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.detect.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2628m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ NetworkStatusHelper.NetworkStatus f2077a;

    /* renamed from: b */
    final /* synthetic */ C2627l f2078b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2628m(C2627l c2627l, NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f2078b = c2627l;
        this.f2077a = networkStatus;
    }

    @Override // java.lang.Runnable
    public void run() {
        NetworkStatusHelper.NetworkStatus networkStatus;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            networkStatus = this.f2077a;
        } catch (Throwable th2) {
            ALog.m2653e("anet.MTUDetector", "MTU detecet fail.", null, th2, new Object[0]);
        }
        if (networkStatus != NetworkStatusHelper.NetworkStatus.NO && networkStatus != NetworkStatusHelper.NetworkStatus.NONE) {
            this.f2078b.f2076a.m2419a(NetworkStatusHelper.getUniqueId(networkStatus));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
