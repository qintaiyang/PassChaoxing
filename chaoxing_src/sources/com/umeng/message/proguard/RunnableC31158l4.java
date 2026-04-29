package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.l4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31158l4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31159l5 f120055a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31158l4(C31159l5 c31159l5) {
        this.f120055a = c31159l5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("DLMonitor"), AbstractC31242t0.m126822a("jump lp: " + this.f120055a.f120059d.f119945b.optString("lp")));
        AbstractC31091f3.m126720a(AbstractC31236s5.m126817a(), this.f120055a.f120059d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
