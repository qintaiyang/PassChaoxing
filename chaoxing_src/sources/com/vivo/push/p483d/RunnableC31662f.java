package com.vivo.push.p483d;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.d.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31662f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f121394a;

    /* renamed from: b */
    final /* synthetic */ IPushRequestCallback f121395b;

    /* renamed from: c */
    final /* synthetic */ C31660d f121396c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31662f(C31660d c31660d, String str, IPushRequestCallback iPushRequestCallback) {
        this.f121396c = c31660d;
        this.f121394a = str;
        this.f121395b = iPushRequestCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31802u.m128146b("delete profileId");
        C31660d.m127778a(this.f121396c, this.f121394a, this.f121395b, 2);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
