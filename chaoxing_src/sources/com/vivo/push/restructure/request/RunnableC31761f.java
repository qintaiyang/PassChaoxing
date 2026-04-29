package com.vivo.push.restructure.request;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.restructure.request.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31761f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C31757b f121594a;

    /* renamed from: b */
    final /* synthetic */ HandlerC31760e f121595b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31761f(HandlerC31760e handlerC31760e, C31757b c31757b) {
        this.f121595b = handlerC31760e;
        this.f121594a = c31757b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31757b c31757b = this.f121594a;
        if (c31757b != null && c31757b.m127993b() != null) {
            this.f121594a.m127993b().mo127779a(1003);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
