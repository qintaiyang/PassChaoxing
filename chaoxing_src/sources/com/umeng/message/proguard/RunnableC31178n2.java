package com.umeng.message.proguard;

import android.app.Activity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.n2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31178n2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f120090a;

    /* renamed from: b */
    public final /* synthetic */ C31180n4 f120091b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31178n2(C31180n4 c31180n4, Activity activity) {
        this.f120091b = c31180n4;
        this.f120090a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31180n4 c31180n4 = this.f120091b;
            C31187o0.m126791a(c31180n4.f120098f, this.f120090a, c31180n4.f120095c, c31180n4.f120096d, (AbstractC31096f8) c31180n4.f120097e.get());
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("show float action ad failed:", th2.getMessage()));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
