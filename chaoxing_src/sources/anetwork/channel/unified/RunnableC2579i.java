package anetwork.channel.unified;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.C2444c;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.HttpUrl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.unified.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2579i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ SessionCenter f1955a;

    /* renamed from: b */
    final /* synthetic */ HttpUrl f1956b;

    /* renamed from: c */
    final /* synthetic */ RequestStatistic f1957c;

    /* renamed from: d */
    final /* synthetic */ HttpUrl f1958d;

    /* renamed from: e */
    final /* synthetic */ boolean f1959e;

    /* renamed from: f */
    final /* synthetic */ C2577g f1960f;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2579i(C2577g c2577g, SessionCenter sessionCenter, HttpUrl httpUrl, RequestStatistic requestStatistic, HttpUrl httpUrl2, boolean z) {
        this.f1960f = c2577g;
        this.f1955a = sessionCenter;
        this.f1956b = httpUrl;
        this.f1957c = requestStatistic;
        this.f1958d = httpUrl2;
        this.f1959e = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        NBSRunnableInstrumentation.preRunMethod(this);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Session session = this.f1955a.get(this.f1956b, C2444c.f1383a, 3000L);
        this.f1957c.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis;
        RequestStatistic requestStatistic = this.f1957c;
        if (session != null) {
            z = true;
        } else {
            z = false;
        }
        requestStatistic.spdyRequestSend = z;
        Session sessionM1901a = this.f1960f.m1901a(session, this.f1955a, this.f1958d, this.f1959e);
        C2577g c2577g = this.f1960f;
        c2577g.m1906a(sessionM1901a, c2577g.f1938a.f1971a.m1870a());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
