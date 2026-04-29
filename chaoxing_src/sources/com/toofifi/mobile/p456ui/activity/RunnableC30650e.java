package com.toofifi.mobile.p456ui.activity;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.common.AppStatusManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30650e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ MainActivityNew f117266a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30650e(MainActivityNew mainActivityNew) {
        this.f117266a = mainActivityNew;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (AppStatusManager.m123665i() || AppStatusManager.m123664h()) {
            this.f117266a.m123572U4();
            this.f117266a.m123591x5(C30454R.string.touping_success);
            this.f117266a.m124239H5(1);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
