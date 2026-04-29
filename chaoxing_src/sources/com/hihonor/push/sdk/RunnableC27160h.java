package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27160h implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ HonorPushCallback f102269a;

    /* renamed from: b */
    public final /* synthetic */ C27169l f102270b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27160h(C27169l c27169l, HonorPushCallback honorPushCallback) {
        this.f102270b = c27169l;
        this.f102269a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C27183s c27183s = this.f102270b.f102286d;
        c27183s.m109305a(new CallableC27175o(c27183s), this.f102269a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
