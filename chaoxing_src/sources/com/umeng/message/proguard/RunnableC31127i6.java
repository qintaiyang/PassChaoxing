package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.i6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31127i6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31119h9 f119975a;

    /* renamed from: b */
    public final /* synthetic */ int f119976b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31127i6(C31119h9 c31119h9, int i11) {
        this.f119975a = c31119h9;
        this.f119976b = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC31172m7.m126776b(new RunnableC31133j1(this.f119975a, 1, this.f119976b, null, null));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
