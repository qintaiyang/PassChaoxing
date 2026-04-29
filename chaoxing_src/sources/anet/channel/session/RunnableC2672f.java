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
class RunnableC2672f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Request f2260a;

    /* renamed from: b */
    final /* synthetic */ RequestCb f2261b;

    /* renamed from: c */
    final /* synthetic */ RequestStatistic f2262c;

    /* renamed from: d */
    final /* synthetic */ C2670d f2263d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2672f(C2670d c2670d, Request request, RequestCb requestCb, RequestStatistic requestStatistic) {
        this.f2263d = c2670d;
        this.f2260a = request;
        this.f2261b = requestCb;
        this.f2262c = requestStatistic;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f2260a.f2186a.sendBeforeTime = System.currentTimeMillis() - this.f2260a.f2186a.reqStart;
        C2668b.m2540a(this.f2260a, new C2673g(this));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
