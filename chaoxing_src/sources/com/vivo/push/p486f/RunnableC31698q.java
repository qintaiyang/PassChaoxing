package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.p481b.C31632m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31698q implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C31632m f121451a;

    /* renamed from: b */
    final /* synthetic */ C31697p f121452b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31698q(C31697p c31697p, C31632m c31632m) {
        this.f121452b = c31697p;
        this.f121451a = c31632m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31697p c31697p = this.f121452b;
        ((AbstractC31673aa) c31697p).f121419b.onListTags(((AbstractRunnableC31762s) c31697p).f121596a, this.f121451a.m127718i(), this.f121451a.m127693d(), this.f121451a.m127717h());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
