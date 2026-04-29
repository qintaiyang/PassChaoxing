package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.p481b.C31628i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31678af implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C31628i f121431a;

    /* renamed from: b */
    final /* synthetic */ C31677ae f121432b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31678af(C31677ae c31677ae, C31628i c31628i) {
        this.f121432b = c31677ae;
        this.f121431a = c31628i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31677ae c31677ae = this.f121432b;
        ((AbstractC31673aa) c31677ae).f121419b.onUnBind(((AbstractRunnableC31762s) c31677ae).f121596a, this.f121431a.m127718i(), this.f121431a.m127687d());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
