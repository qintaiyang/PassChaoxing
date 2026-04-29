package p360u2;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: u2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RunnableC7363c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C7362b f22931a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC7363c(C7362b c7362b) {
        this.f22931a = c7362b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f22931a.m24575d();
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Exception e10) {
            C7364d.m24578c(e10);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
