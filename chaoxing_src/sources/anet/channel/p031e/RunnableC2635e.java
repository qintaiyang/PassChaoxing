package anet.channel.p031e;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.entity.C2638a;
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
class RunnableC2635e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ List f2100a;

    /* renamed from: b */
    final /* synthetic */ NetworkStatusHelper.NetworkStatus f2101b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2635e(List list, NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f2100a = list;
        this.f2101b = networkStatus;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        IConnStrategy iConnStrategy = (IConnStrategy) this.f2100a.get(0);
        TnetSpdySession tnetSpdySession = new TnetSpdySession(GlobalAppRuntimeInfo.getContext(), new C2638a("https://" + C2631a.f2088b, "Http3Detect" + C2631a.f2094h.getAndIncrement(), C2631a.m2435b(iConnStrategy)));
        tnetSpdySession.registerEventcb(257, new C2636f(this, iConnStrategy));
        tnetSpdySession.f1969q.isCommitted = true;
        tnetSpdySession.connect();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
