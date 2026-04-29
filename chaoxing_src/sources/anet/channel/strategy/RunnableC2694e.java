package anet.channel.strategy;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.strategy.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2694e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f2360a;

    /* renamed from: b */
    final /* synthetic */ StrategyInfoHolder f2361b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2694e(StrategyInfoHolder strategyInfoHolder, String str) {
        this.f2361b = strategyInfoHolder;
        this.f2360a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f2361b.m2582a(this.f2360a, true);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
