package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31165m0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC31233s2 f120074a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31165m0(C31067d1 c31067d1) {
        this.f120074a = c31067d1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f120074a.mo126700b();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
