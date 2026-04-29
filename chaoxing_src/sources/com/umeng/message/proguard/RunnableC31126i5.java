package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.i5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31126i5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31119h9 f119973a;

    /* renamed from: b */
    public final /* synthetic */ int f119974b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31126i5(C31119h9 c31119h9, int i11) {
        this.f119973a = c31119h9;
        this.f119974b = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC31172m7.m126776b(new RunnableC31133j1(this.f119973a, 2, this.f119974b, null, null));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
