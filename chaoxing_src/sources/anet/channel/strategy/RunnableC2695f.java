package anet.channel.strategy;

import anet.channel.statist.StrategyStatObject;
import anet.channel.strategy.StrategyInfoHolder;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.Serializable;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.strategy.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2695f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Map.Entry f2362a;

    /* renamed from: b */
    final /* synthetic */ StrategyInfoHolder.LruStrategyMap f2363b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2695f(StrategyInfoHolder.LruStrategyMap lruStrategyMap, Map.Entry entry) {
        this.f2363b = lruStrategyMap;
        this.f2362a = entry;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        StrategyTable strategyTable = (StrategyTable) this.f2362a.getValue();
        if (strategyTable.f2334d) {
            StrategyStatObject strategyStatObject = new StrategyStatObject(1);
            strategyStatObject.writeStrategyFileId = strategyTable.f2331a;
            C2702m.m2633a((Serializable) this.f2362a.getValue(), strategyTable.f2331a, strategyStatObject);
            strategyTable.f2334d = false;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
