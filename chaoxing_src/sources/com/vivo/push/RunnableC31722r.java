package com.vivo.push;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.C31715m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31722r implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f121520a;

    /* renamed from: b */
    final /* synthetic */ C31715m f121521b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31722r(C31715m c31715m, String str) {
        this.f121521b = c31715m;
        this.f121520a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31715m.a aVarM127865b = this.f121521b.m127865b(this.f121520a);
        if (aVarM127865b != null) {
            aVarM127865b.m127895a(1003, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
