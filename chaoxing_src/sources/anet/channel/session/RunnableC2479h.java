package anet.channel.session;

import anet.channel.Session;
import anet.channel.statist.SessionStatistic;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.StrategyCenter;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.session.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2479h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ TnetSpdySession f1535a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2479h(TnetSpdySession tnetSpdySession) {
        this.f1535a = tnetSpdySession;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f1535a.f1514y) {
            TnetSpdySession tnetSpdySession = this.f1535a;
            ALog.m1718e("awcn.TnetSpdySession", "send msg time out!", tnetSpdySession.f1238p, "pingUnRcv:", Boolean.valueOf(tnetSpdySession.f1514y));
            try {
                this.f1535a.handleCallbacks(2048, null);
                SessionStatistic sessionStatistic = this.f1535a.f1239q;
                if (sessionStatistic != null) {
                    sessionStatistic.closeReason = "ping time out";
                }
                ConnEvent connEvent = new ConnEvent();
                connEvent.isSuccess = false;
                connEvent.isAccs = this.f1535a.f1511I;
                StrategyCenter.getInstance().notifyConnEvent(((Session) this.f1535a).f1226d, ((Session) this.f1535a).f1233k, connEvent);
                this.f1535a.close(true);
            } catch (Exception unused) {
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
