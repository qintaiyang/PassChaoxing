package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.m6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31171m6 implements Runnable {

    /* renamed from: a */
    public final Runnable f120080a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31171m6(Runnable runnable) {
        this.f120080a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Runnable runnable = this.f120080a;
            if (runnable != null) {
                runnable.run();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } catch (Throwable th2) {
            UPLog.m126625e("Executors", th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
