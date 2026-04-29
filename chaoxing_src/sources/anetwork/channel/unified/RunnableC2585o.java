package anetwork.channel.unified;

import anetwork.channel.unified.C2583m.a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.unified.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2585o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2583m f1983a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2585o(C2583m c2583m) {
        this.f1983a = c2583m;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C2583m c2583m = this.f1983a;
        c2583m.new a(0, c2583m.f1977a.f1971a.m1870a(), this.f1983a.f1977a.f1972b).mo1918a(this.f1983a.f1977a.f1971a.m1870a(), this.f1983a.f1977a.f1972b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
