package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.entity.C2639b;
import anet.channel.request.Request;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.session.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2671e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Request f2258a;

    /* renamed from: b */
    final /* synthetic */ C2670d f2259b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2671e(C2670d c2670d, Request request) {
        this.f2259b = c2670d;
        this.f2258a = request;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = C2668b.m2540a(this.f2258a, (RequestCb) null).f2251a;
        if (i11 > 0) {
            this.f2259b.notifyStatus(4, new C2639b(1));
        } else {
            this.f2259b.handleCallbacks(256, new C2639b(256, i11, "Http connect fail"));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
