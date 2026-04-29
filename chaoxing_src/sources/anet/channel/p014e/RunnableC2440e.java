package anet.channel.p014e;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.entity.C2443a;
import anet.channel.session.TnetSpdySession;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2440e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ List f1370a;

    /* renamed from: b */
    final /* synthetic */ NetworkStatusHelper.NetworkStatus f1371b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2440e(List list, NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f1370a = list;
        this.f1371b = networkStatus;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        IConnStrategy iConnStrategy = (IConnStrategy) this.f1370a.get(0);
        TnetSpdySession tnetSpdySession = new TnetSpdySession(GlobalAppRuntimeInfo.getContext(), new C2443a("https://" + C2436a.f1358b, "Http3Detect" + C2436a.f1364h.getAndIncrement(), C2436a.m1499b(iConnStrategy)));
        tnetSpdySession.registerEventcb(257, new C2441f(this, iConnStrategy));
        tnetSpdySession.f1239q.isCommitted = true;
        tnetSpdySession.connect();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
