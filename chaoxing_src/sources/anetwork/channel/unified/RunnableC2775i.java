package anetwork.channel.unified;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.C2640c;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.HttpUrl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.unified.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2775i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ SessionCenter f2685a;

    /* renamed from: b */
    final /* synthetic */ HttpUrl f2686b;

    /* renamed from: c */
    final /* synthetic */ RequestStatistic f2687c;

    /* renamed from: d */
    final /* synthetic */ HttpUrl f2688d;

    /* renamed from: e */
    final /* synthetic */ boolean f2689e;

    /* renamed from: f */
    final /* synthetic */ C2773g f2690f;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2775i(C2773g c2773g, SessionCenter sessionCenter, HttpUrl httpUrl, RequestStatistic requestStatistic, HttpUrl httpUrl2, boolean z11) {
        this.f2690f = c2773g;
        this.f2685a = sessionCenter;
        this.f2686b = httpUrl;
        this.f2687c = requestStatistic;
        this.f2688d = httpUrl2;
        this.f2689e = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z11;
        NBSRunnableInstrumentation.preRunMethod(this);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Session session = this.f2685a.get(this.f2686b, C2640c.f2113a, 3000L);
        this.f2687c.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis;
        RequestStatistic requestStatistic = this.f2687c;
        if (session != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        requestStatistic.spdyRequestSend = z11;
        Session sessionM2837a = this.f2690f.m2837a(session, this.f2685a, this.f2688d, this.f2689e);
        C2773g c2773g = this.f2690f;
        c2773g.m2842a(sessionM2837a, c2773g.f2668a.f2701a.m2806a());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
