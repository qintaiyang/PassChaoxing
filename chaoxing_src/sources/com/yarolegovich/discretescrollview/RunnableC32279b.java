package com.yarolegovich.discretescrollview;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yarolegovich.discretescrollview.DiscreteScrollView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.yarolegovich.discretescrollview.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC32279b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DiscreteScrollView.C32277d f124542a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC32279b(DiscreteScrollView.C32277d c32277d) {
        this.f124542a = c32277d;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        DiscreteScrollView.m131534e(DiscreteScrollView.this);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
