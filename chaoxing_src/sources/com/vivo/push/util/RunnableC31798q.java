package com.vivo.push.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.util.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31798q implements Runnable {

    /* renamed from: a */
    final /* synthetic */ List f121685a;

    /* renamed from: b */
    final /* synthetic */ AsyncTaskC31797p f121686b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31798q(AsyncTaskC31797p asyncTaskC31797p, List list) {
        this.f121686b = asyncTaskC31797p;
        this.f121685a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f121686b.f121679b != null) {
            C31779ad.m128040b().m128084a("com.vivo.push.notify_key", this.f121686b.f121680c);
            NotifyAdapterUtil.pushNotification(this.f121686b.f121678a, this.f121685a, this.f121686b.f121679b, this.f121686b.f121680c, this.f121686b.f121682e, this.f121686b.f121683f, this.f121686b.f121684g);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
