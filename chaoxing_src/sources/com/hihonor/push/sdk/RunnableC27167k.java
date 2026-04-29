package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27167k implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ HonorPushCallback f102280a;

    /* renamed from: b */
    public final /* synthetic */ C27169l f102281b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27167k(C27169l c27169l, HonorPushCallback honorPushCallback) {
        this.f102281b = c27169l;
        this.f102280a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C27183s c27183s = this.f102281b.f102286d;
        HonorPushCallback honorPushCallback = this.f102280a;
        c27183s.getClass();
        if (honorPushCallback != null) {
            C27140a1 c27140a1M109266a = C27141b.m109266a(new CallableC27178p0(c27183s.f102307a));
            C27181r c27181r = new C27181r(c27183s, honorPushCallback);
            c27140a1M109266a.getClass();
            c27140a1M109266a.m109259a(new C27186t0(C27176o0.f102295c.f102296a, c27181r));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
