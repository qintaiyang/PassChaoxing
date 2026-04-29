package com.toofifi.mobile.p456ui.activity;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30665s implements Runnable {

    /* renamed from: a */
    final /* synthetic */ RemoteControlActivity f117282a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30665s(RemoteControlActivity remoteControlActivity) {
        this.f117282a = remoteControlActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        RemoteControlActivity.m124308a6(this.f117282a);
        this.f117282a.f117037K.performClick();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
