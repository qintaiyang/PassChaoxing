package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.strategy.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2492d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1614a;

    /* renamed from: b */
    final /* synthetic */ StrategyInfoHolder f1615b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2492d(StrategyInfoHolder strategyInfoHolder, String str) {
        this.f1615b = strategyInfoHolder;
        this.f1614a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis;
        File[] fileArrM1699b;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            ALog.m1719i("awcn.StrategyInfoHolder", "start loading strategy files", null, new Object[0]);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (AwcnConfig.isAsyncLoadStrategyEnable()) {
                ALog.m1719i("awcn.StrategyInfoHolder", "load strategy async", null, new Object[0]);
                if (!TextUtils.isEmpty(this.f1614a)) {
                    this.f1615b.m1646a(this.f1614a, true);
                }
                StrategyConfig strategyConfig = (StrategyConfig) C2507m.m1694a("StrategyConfig", null);
                if (strategyConfig != null) {
                    strategyConfig.m1639b();
                    strategyConfig.m1636a(this.f1615b);
                    synchronized (this.f1615b) {
                        try {
                            this.f1615b.f1591b = strategyConfig;
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                }
            }
            fileArrM1699b = C2507m.m1699b();
        } catch (Exception unused) {
        }
        if (fileArrM1699b == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < fileArrM1699b.length && i9 < 2; i10++) {
            File file = fileArrM1699b[i10];
            if (!file.isDirectory()) {
                String name = file.getName();
                if (!name.equals(this.f1614a) && !name.startsWith("StrategyConfig")) {
                    this.f1615b.m1646a(name, false);
                    i9++;
                }
            }
        }
        ALog.m1719i("awcn.StrategyInfoHolder", "end loading strategy files", null, "total cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
