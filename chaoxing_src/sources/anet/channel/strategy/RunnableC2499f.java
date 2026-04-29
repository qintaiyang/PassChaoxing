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
class RunnableC2499f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Map.Entry f1632a;

    /* renamed from: b */
    final /* synthetic */ StrategyInfoHolder.LruStrategyMap f1633b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2499f(StrategyInfoHolder.LruStrategyMap lruStrategyMap, Map.Entry entry) {
        this.f1633b = lruStrategyMap;
        this.f1632a = entry;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        StrategyTable strategyTable = (StrategyTable) this.f1632a.getValue();
        if (strategyTable.f1604d) {
            StrategyStatObject strategyStatObject = new StrategyStatObject(1);
            strategyStatObject.writeStrategyFileId = strategyTable.f1601a;
            C2506m.m1697a((Serializable) this.f1632a.getValue(), strategyTable.f1601a, strategyStatObject);
            strategyTable.f1604d = false;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
