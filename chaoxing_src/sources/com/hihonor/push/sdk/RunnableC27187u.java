package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27187u implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ HonorPushCallback f102319a;

    /* renamed from: b */
    public final /* synthetic */ int f102320b;

    /* renamed from: c */
    public final /* synthetic */ String f102321c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27187u(C27183s c27183s, HonorPushCallback honorPushCallback, int i11, String str) {
        this.f102319a = honorPushCallback;
        this.f102320b = i11;
        this.f102321c = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        HonorPushCallback honorPushCallback = this.f102319a;
        if (honorPushCallback != null) {
            honorPushCallback.onFailure(this.f102320b, this.f102321c);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
