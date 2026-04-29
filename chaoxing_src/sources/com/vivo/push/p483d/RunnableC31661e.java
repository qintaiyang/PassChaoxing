package com.vivo.push.p483d;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31661e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f121391a;

    /* renamed from: b */
    final /* synthetic */ IPushRequestCallback f121392b;

    /* renamed from: c */
    final /* synthetic */ C31660d f121393c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31661e(C31660d c31660d, String str, IPushRequestCallback iPushRequestCallback) {
        this.f121393c = c31660d;
        this.f121391a = str;
        this.f121392b = iPushRequestCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31802u.m128146b("add profileId");
        C31660d.m127778a(this.f121393c, this.f121391a, this.f121392b, 1);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
