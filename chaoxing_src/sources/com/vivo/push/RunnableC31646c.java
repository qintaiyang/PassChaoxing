package com.vivo.push;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.restructure.C31723a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31646c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IPushActionListener f121371a;

    /* renamed from: b */
    final /* synthetic */ C31615a f121372b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31646c(C31615a c31615a, IPushActionListener iPushActionListener) {
        this.f121372b = c31615a;
        this.f121371a = iPushActionListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        int iMo127848a = C31723a.m127910a().m127918h().mo127848a();
        IPushActionListener iPushActionListener = this.f121371a;
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(iMo127848a);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
