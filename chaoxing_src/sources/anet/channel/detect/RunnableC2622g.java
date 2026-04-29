package anet.channel.detect;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.detect.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2622g implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2621f f2065a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2622g(C2621f c2621f) {
        this.f2065a = c2621f;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f2065a.f2064a.m2415a();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
