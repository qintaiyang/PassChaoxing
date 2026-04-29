package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27154f implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ HonorPushCallback f102251a;

    /* renamed from: b */
    public final /* synthetic */ boolean f102252b;

    /* renamed from: c */
    public final /* synthetic */ C27169l f102253c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27154f(C27169l c27169l, HonorPushCallback honorPushCallback, boolean z11) {
        this.f102253c = c27169l;
        this.f102251a = honorPushCallback;
        this.f102252b = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C27183s c27183s = this.f102253c.f102286d;
        c27183s.m109305a(new CallableC27171m(c27183s, this.f102252b), this.f102251a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
