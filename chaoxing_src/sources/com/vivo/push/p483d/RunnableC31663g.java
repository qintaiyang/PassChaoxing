package com.vivo.push.p483d;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31663g implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IPushRequestCallback f121397a;

    /* renamed from: b */
    final /* synthetic */ C31660d f121398b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31663g(C31660d c31660d, IPushRequestCallback iPushRequestCallback) {
        this.f121398b = c31660d;
        this.f121397a = iPushRequestCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31802u.m128146b("delete all profileIds");
        C31660d.m127778a(this.f121398b, "", this.f121397a, 3);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
