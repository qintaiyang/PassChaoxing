package com.umeng.message.proguard;

import android.app.Activity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31065d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31087f f119848a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31065d(C31087f c31087f) {
        this.f119848a = c31087f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        NBSRunnableInstrumentation.preRunMethod(this);
        C31265v1 c31265v1 = C31265v1.f120288h;
        if (c31265v1.f120290b) {
            WeakReference weakReference = c31265v1.f120289a;
            if (weakReference != null) {
                activity = (Activity) weakReference.get();
            } else {
                activity = null;
            }
            if (activity != null) {
                this.f119848a.m126716a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
