package anet.channel.strategy.dispatch;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.C2705a;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.dispatch.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2689a {
    public static final String TAG = "awcn.AmdcThreadPoolExecutor";

    /* renamed from: b */
    private static Random f2353b = new Random();

    /* renamed from: a */
    private Map<String, Object> f2354a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: anet.channel.strategy.dispatch.a$a */
    public class a implements Runnable {

        /* renamed from: b */
        private Map<String, Object> f2356b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Map<String, Object> map) {
            this.f2356b = map;
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Map<String, Object> map;
            Map<String, Object> map2;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                map = this.f2356b;
                if (map == null) {
                    synchronized (C2689a.class) {
                        try {
                            map2 = C2689a.this.f2354a;
                            C2689a.this.f2354a = null;
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                    map = map2;
                }
            } catch (Exception e11) {
                ALog.m2653e(C2689a.TAG, "exec amdc task failed.", null, e11, new Object[0]);
            }
            if (!NetworkStatusHelper.isConnected()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else if (GlobalAppRuntimeInfo.getEnv() != map.get("Env")) {
                ALog.m2657w(C2689a.TAG, "task's env changed", null, new Object[0]);
            } else {
                C2690b.m2619a(C2692d.m2622a(map));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* renamed from: a */
    public void m2612a(Map<String, Object> map) {
        try {
            map.put("Env", GlobalAppRuntimeInfo.getEnv());
            synchronized (this) {
                try {
                    Map<String, Object> map2 = this.f2354a;
                    if (map2 == null) {
                        this.f2354a = map;
                        int iNextInt = f2353b.nextInt(3000) + 2000;
                        ALog.m2655i(TAG, "merge amdc request", null, "delay", Integer.valueOf(iNextInt));
                        C2705a.m2641a(new a(), iNextInt);
                    } else {
                        Set set = (Set) map2.get(DispatchConstants.HOSTS);
                        Set set2 = (Set) map.get(DispatchConstants.HOSTS);
                        if (map.get("Env") != this.f2354a.get("Env")) {
                            this.f2354a = map;
                        } else if (set.size() + set2.size() <= 40) {
                            set2.addAll(set);
                            this.f2354a = map;
                        } else {
                            C2705a.m2640a(new a(map));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception unused) {
        }
    }
}
