package com.toofifi.mobile.p456ui.activity;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30648d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ ServerScreenNewActivity f117264a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30648d(ServerScreenNewActivity serverScreenNewActivity) {
        this.f117264a = serverScreenNewActivity;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        ServerScreenNewActivity.m124351Z5(this.f117264a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
