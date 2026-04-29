package p975u2;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: u2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RunnableC40419c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C40418b f147368a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC40419c(C40418b c40418b) {
        this.f147368a = c40418b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f147368a.m164293d();
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Exception e11) {
            C40420d.m164296c(e11);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
