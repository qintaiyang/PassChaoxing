package com.umeng.message.proguard;

import android.app.Activity;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.e4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31081e4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f119872a;

    /* renamed from: b */
    public final /* synthetic */ C31086e9 f119873b;

    /* renamed from: c */
    public final /* synthetic */ long f119874c;

    /* renamed from: d */
    public final /* synthetic */ C31151k8 f119875d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31081e4(Activity activity, C31086e9 c31086e9, long j11, C31151k8 c31151k8) {
        this.f119872a = activity;
        this.f119873b = c31086e9;
        this.f119874c = j11;
        this.f119875d = c31151k8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Activity activityM126695a = C31063c8.f119840g.m126695a();
            if (activityM126695a == null || this.f119872a == activityM126695a) {
                AbstractC31082e5.m126711a(this.f119872a, this.f119873b, this.f119874c, this.f119875d);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("activity not top skip."));
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = this.f119873b.f119884a;
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2004));
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
