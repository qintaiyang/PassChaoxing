package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.x3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31289x3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ RunnableC31290x4 f120355a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31289x3(RunnableC31290x4 runnableC31290x4) {
        this.f120355a = runnableC31290x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31292x6.m126886a(this.f120355a.f120357b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            UPLog.m126625e("Log", th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
