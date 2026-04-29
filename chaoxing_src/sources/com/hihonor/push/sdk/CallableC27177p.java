package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CallableC27177p implements Callable<Void> {

    /* renamed from: a */
    public final /* synthetic */ C27183s f102298a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CallableC27177p(C27183s c27183s) {
        this.f102298a = c27183s;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f102298a.f102308b.m109258a(true);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
