package com.toofifi.mobile.p456ui.activity;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30645b0 implements Runnable {

    /* renamed from: a */
    final /* synthetic */ ServerScreenNewActivity f117259a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30645b0(ServerScreenNewActivity serverScreenNewActivity) {
        this.f117259a = serverScreenNewActivity;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        ServerScreenNewActivity serverScreenNewActivity = this.f117259a;
        serverScreenNewActivity.f117163l1 = serverScreenNewActivity.f117140V0.getMeasuredWidth();
        ServerScreenNewActivity serverScreenNewActivity2 = this.f117259a;
        serverScreenNewActivity2.f117164m1 = serverScreenNewActivity2.f117140V0.getMeasuredHeight();
        C30685a.m124438h("ServerScreenNewActivity", "mRootView.post() screenWidth = " + this.f117259a.f117163l1 + " , screenHeight = " + this.f117259a.f117164m1);
        if (this.f117259a.f117163l1 < this.f117259a.f117164m1) {
            int i11 = this.f117259a.f117164m1;
            ServerScreenNewActivity serverScreenNewActivity3 = this.f117259a;
            serverScreenNewActivity3.f117164m1 = serverScreenNewActivity3.f117163l1;
            this.f117259a.f117163l1 = i11;
            C30685a.m124438h("ServerScreenNewActivity", "mRootView.post() after switch : screenWidth = " + this.f117259a.f117163l1 + " , screenHeight = " + this.f117259a.f117164m1);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
