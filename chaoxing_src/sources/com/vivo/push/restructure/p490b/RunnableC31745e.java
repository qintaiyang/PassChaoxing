package com.vivo.push.restructure.p490b;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.PushConfig;
import com.vivo.push.util.C31782ag;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.restructure.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31745e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f121564a;

    /* renamed from: b */
    final /* synthetic */ PushConfig f121565b;

    /* renamed from: c */
    final /* synthetic */ C31744d f121566c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31745e(C31744d c31744d, Context context, PushConfig pushConfig) {
        this.f121566c = c31744d;
        this.f121564a = context;
        this.f121565b = pushConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Context context = this.f121564a;
        C31782ag.m128058a(context, context.getPackageName(), this.f121565b.isAgreePrivacyStatement());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
