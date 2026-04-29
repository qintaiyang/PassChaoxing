package anetwork.channel.unified;

import anetwork.channel.unified.C2779m.a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.unified.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2781o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2779m f2713a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2781o(C2779m c2779m) {
        this.f2713a = c2779m;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C2779m c2779m = this.f2713a;
        c2779m.new a(0, c2779m.f2707a.f2701a.m2806a(), this.f2713a.f2707a.f2702b).mo2854a(this.f2713a.f2707a.f2701a.m2806a(), this.f2713a.f2707a.f2702b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
