package anet.channel.detect;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.detect.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2617b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2616a f2058a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2617b(C2616a c2616a) {
        this.f2058a = c2616a;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f2058a.f2057a.f2047e.clear();
        this.f2058a.f2057a.f2043a = 0L;
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
