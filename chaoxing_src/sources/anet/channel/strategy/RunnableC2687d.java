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
class RunnableC2687d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f2344a;

    /* renamed from: b */
    final /* synthetic */ StrategyInfoHolder f2345b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2687d(StrategyInfoHolder strategyInfoHolder, String str) {
        this.f2345b = strategyInfoHolder;
        this.f2344a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis;
        File[] fileArrM2635b;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            ALog.m2655i("awcn.StrategyInfoHolder", "start loading strategy files", null, new Object[0]);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (AwcnConfig.isAsyncLoadStrategyEnable()) {
                ALog.m2655i("awcn.StrategyInfoHolder", "load strategy async", null, new Object[0]);
                if (!TextUtils.isEmpty(this.f2344a)) {
                    this.f2345b.m2582a(this.f2344a, true);
                }
                StrategyConfig strategyConfig = (StrategyConfig) C2702m.m2630a("StrategyConfig", null);
                if (strategyConfig != null) {
                    strategyConfig.m2575b();
                    strategyConfig.m2572a(this.f2345b);
                    synchronized (this.f2345b) {
                        try {
                            this.f2345b.f2321b = strategyConfig;
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                }
            }
            fileArrM2635b = C2702m.m2635b();
        } catch (Exception unused) {
        }
        if (fileArrM2635b == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < fileArrM2635b.length && i11 < 2; i12++) {
            File file = fileArrM2635b[i12];
            if (!file.isDirectory()) {
                String name = file.getName();
                if (!name.equals(this.f2344a) && !name.startsWith("StrategyConfig")) {
                    this.f2345b.m2582a(name, false);
                    i11++;
                }
            }
        }
        ALog.m2655i("awcn.StrategyInfoHolder", "end loading strategy files", null, "total cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
