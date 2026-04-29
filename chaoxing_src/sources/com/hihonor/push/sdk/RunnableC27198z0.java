package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class RunnableC27198z0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C27174n0 f102350a;

    /* renamed from: b */
    public final /* synthetic */ Callable f102351b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27198z0(C27174n0 c27174n0, Callable callable) {
        this.f102350a = c27174n0;
        this.f102351b = callable;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f102350a.m109303a((C27174n0) this.f102351b.call());
        } catch (Exception e11) {
            this.f102350a.m109302a(e11);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
