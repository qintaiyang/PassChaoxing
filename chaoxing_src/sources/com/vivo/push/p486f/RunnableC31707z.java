package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.p481b.C31637r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31707z implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C31637r f121459a;

    /* renamed from: b */
    final /* synthetic */ C31706y f121460b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31707z(C31706y c31706y, C31637r c31637r) {
        this.f121460b = c31706y;
        this.f121459a = c31637r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31706y c31706y = this.f121460b;
        ((AbstractC31673aa) c31706y).f121419b.onPublish(((AbstractRunnableC31762s) c31706y).f121596a, this.f121459a.m127718i(), this.f121459a.m127717h());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
