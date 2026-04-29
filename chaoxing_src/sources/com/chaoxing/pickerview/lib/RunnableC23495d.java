package com.chaoxing.pickerview.lib;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.pickerview.lib.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class RunnableC23495d implements Runnable {
    final WheelView loopView;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC23495d(WheelView loopview) {
        this.loopView = loopview;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        WheelView wheelView = this.loopView;
        wheelView.f87153e.mo51030a(wheelView.getCurrentItem());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
