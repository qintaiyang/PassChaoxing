package com.vivo.push;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.p481b.C31621b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31719o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C31621b f121513a;

    /* renamed from: b */
    final /* synthetic */ String f121514b;

    /* renamed from: c */
    final /* synthetic */ C31715m f121515c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31719o(C31715m c31715m, C31621b c31621b, String str) {
        this.f121515c = c31715m;
        this.f121513a = c31621b;
        this.f121514b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f121515c.m127873a(this.f121513a);
        this.f121515c.m127868c(this.f121514b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
