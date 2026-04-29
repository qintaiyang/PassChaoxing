package com.umeng.message.proguard;

import android.app.Activity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.o9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31196o9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f120126a;

    /* renamed from: b */
    public final /* synthetic */ C31199p1 f120127b;

    /* renamed from: c */
    public final /* synthetic */ C31199p1 f120128c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31196o9(C31199p1 c31199p1, Activity activity, C31199p1 c31199p12) {
        this.f120128c = c31199p1;
        this.f120126a = activity;
        this.f120127b = c31199p12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31199p1 c31199p1 = this.f120128c;
            C31207p9.m126795a(c31199p1.f120136e, this.f120126a, c31199p1.f120134c, this.f120127b, c31199p1.f120135d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("show interstitial dialog failed:", th2.getMessage()));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
