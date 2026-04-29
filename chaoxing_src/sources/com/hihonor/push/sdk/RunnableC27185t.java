package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27185t implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ HonorPushCallback f102314a;

    /* renamed from: b */
    public final /* synthetic */ Object f102315b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27185t(C27183s c27183s, HonorPushCallback honorPushCallback, Object obj) {
        this.f102314a = honorPushCallback;
        this.f102315b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        HonorPushCallback honorPushCallback = this.f102314a;
        if (honorPushCallback != null) {
            honorPushCallback.onSuccess(this.f102315b);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
