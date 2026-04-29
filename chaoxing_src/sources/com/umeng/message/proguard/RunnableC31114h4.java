package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.h4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31114h4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31115h5 f119934a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31114h4(C31115h5 c31115h5) {
        this.f119934a = c31115h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C31257u4 c31257u4;
        NBSRunnableInstrumentation.preRunMethod(this);
        SurfaceHolderCallbackC31224r4 surfaceHolderCallbackC31224r4 = this.f119934a.f119935a.f119938e;
        if (surfaceHolderCallbackC31224r4 != null && (c31257u4 = surfaceHolderCallbackC31224r4.f120199a) != null) {
            synchronized (c31257u4) {
                try {
                    c31257u4.m126837c();
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            surfaceHolderCallbackC31224r4.f120200b = true;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
