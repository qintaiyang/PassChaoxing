package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.entity.C2443b;
import anet.channel.request.Request;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.session.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2475e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Request f1528a;

    /* renamed from: b */
    final /* synthetic */ C2474d f1529b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2475e(C2474d c2474d, Request request) {
        this.f1529b = c2474d;
        this.f1528a = request;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i2 = C2472b.m1604a(this.f1528a, (RequestCb) null).f1521a;
        if (i2 > 0) {
            this.f1529b.notifyStatus(4, new C2443b(1));
        } else {
            this.f1529b.handleCallbacks(256, new C2443b(256, i2, "Http connect fail"));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
