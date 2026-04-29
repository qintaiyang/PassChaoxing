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
class RunnableC2432m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ NetworkStatusHelper.NetworkStatus f1347a;

    /* renamed from: b */
    final /* synthetic */ C2431l f1348b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2432m(C2431l c2431l, NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f1348b = c2431l;
        this.f1347a = networkStatus;
    }

    @Override // java.lang.Runnable
    public void run() {
        NetworkStatusHelper.NetworkStatus networkStatus;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            networkStatus = this.f1347a;
        } catch (Throwable th) {
            ALog.m1717e("anet.MTUDetector", "MTU detecet fail.", null, th, new Object[0]);
        }
        if (networkStatus != NetworkStatusHelper.NetworkStatus.NO && networkStatus != NetworkStatusHelper.NetworkStatus.NONE) {
            this.f1348b.f1346a.m1483a(NetworkStatusHelper.getUniqueId(networkStatus));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
