package anet.channel;

import anet.channel.SessionRequest;
import anet.channel.util.C2720f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2649i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Session f2143a;

    /* renamed from: b */
    final /* synthetic */ SessionRequest.C2596a f2144b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2649i(SessionRequest.C2596a c2596a, Session session) {
        this.f2144b = c2596a;
        this.f2143a = session;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            SessionRequest.C2596a c2596a = this.f2144b;
            SessionRequest.this.m2370a(c2596a.f2005c, this.f2143a.getConnType().getType(), C2720f.m2666a(SessionRequest.this.f1991a.f1982c), (SessionGetCallback) null, 0L);
        } catch (Exception unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
