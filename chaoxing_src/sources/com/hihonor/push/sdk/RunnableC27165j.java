package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27165j implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ HonorPushCallback f102278a;

    /* renamed from: b */
    public final /* synthetic */ C27169l f102279b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27165j(C27169l c27169l, HonorPushCallback honorPushCallback) {
        this.f102279b = c27169l;
        this.f102278a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C27183s c27183s = this.f102279b.f102286d;
        c27183s.m109305a(new CallableC27179q(c27183s), this.f102278a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
