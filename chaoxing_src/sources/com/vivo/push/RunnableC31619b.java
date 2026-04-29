package com.vivo.push;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.listener.IPushQueryActionListener;
import com.vivo.push.restructure.C31723a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31619b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IPushQueryActionListener f121314a;

    /* renamed from: b */
    final /* synthetic */ C31615a f121315b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31619b(C31615a c31615a, IPushQueryActionListener iPushQueryActionListener) {
        this.f121315b = c31615a;
        this.f121314a = iPushQueryActionListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        String strMo127852b = C31723a.m127910a().m127918h().mo127852b();
        IPushQueryActionListener iPushQueryActionListener = this.f121314a;
        if (iPushQueryActionListener != null) {
            iPushQueryActionListener.onSuccess(strMo127852b);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
