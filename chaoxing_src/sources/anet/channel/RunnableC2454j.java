package anet.channel;

import anet.channel.p011b.C2409a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p051n.C2893a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2454j implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C2409a c2409a = new C2409a();
            c2409a.m1448a();
            C2893a.m4164a(c2409a, new C2455k(this), 1);
        } catch (Exception unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
