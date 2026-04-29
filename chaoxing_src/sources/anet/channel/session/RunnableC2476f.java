package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.session.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2476f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Request f1530a;

    /* renamed from: b */
    final /* synthetic */ RequestCb f1531b;

    /* renamed from: c */
    final /* synthetic */ RequestStatistic f1532c;

    /* renamed from: d */
    final /* synthetic */ C2474d f1533d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2476f(C2474d c2474d, Request request, RequestCb requestCb, RequestStatistic requestStatistic) {
        this.f1533d = c2474d;
        this.f1530a = request;
        this.f1531b = requestCb;
        this.f1532c = requestStatistic;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f1530a.f1456a.sendBeforeTime = System.currentTimeMillis() - this.f1530a.f1456a.reqStart;
        C2472b.m1604a(this.f1530a, new C2477g(this));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
