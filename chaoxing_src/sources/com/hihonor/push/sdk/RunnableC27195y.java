package com.hihonor.push.sdk;

import com.hihonor.push.sdk.C27197z;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27195y implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f102337a;

    /* renamed from: b */
    public final /* synthetic */ C27197z.a f102338b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27195y(C27197z.a aVar, int i11) {
        this.f102338b = aVar;
        this.f102337a = i11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f102338b.m109312a(HonorPushErrorEnum.fromCode(this.f102337a));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
