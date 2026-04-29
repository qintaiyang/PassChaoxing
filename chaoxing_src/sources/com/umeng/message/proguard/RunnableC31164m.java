package com.umeng.message.proguard;

import android.app.Activity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31164m implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        NBSRunnableInstrumentation.preRunMethod(this);
        WeakReference weakReference = AbstractC31175n.f120088b;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        AbstractC31175n.f120089c = null;
        AbstractC31175n.m126785a(activity);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
