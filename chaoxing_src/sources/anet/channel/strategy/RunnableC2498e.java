package anet.channel.strategy;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.strategy.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2498e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1630a;

    /* renamed from: b */
    final /* synthetic */ StrategyInfoHolder f1631b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2498e(StrategyInfoHolder strategyInfoHolder, String str) {
        this.f1631b = strategyInfoHolder;
        this.f1630a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f1631b.m1646a(this.f1630a, true);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
