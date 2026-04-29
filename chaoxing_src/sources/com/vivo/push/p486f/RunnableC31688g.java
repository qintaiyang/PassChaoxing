package com.vivo.push.p486f;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.model.UPSNotificationMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31688g implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UPSNotificationMessage f121436a;

    /* renamed from: b */
    final /* synthetic */ C31686e f121437b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31688g(C31686e c31686e, UPSNotificationMessage uPSNotificationMessage) {
        this.f121437b = c31686e;
        this.f121436a = uPSNotificationMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31686e c31686e = this.f121437b;
        ((AbstractC31673aa) c31686e).f121419b.onNotificationMessageClicked(((AbstractRunnableC31762s) c31686e).f121596a, this.f121436a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
