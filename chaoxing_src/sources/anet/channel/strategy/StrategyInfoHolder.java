package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.StrategyStatObject;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.utils.C2705a;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class StrategyInfoHolder implements NetworkStatusHelper.INetworkStatusChangeListener {

    /* renamed from: a */
    Map<String, StrategyTable> f2320a = new LruStrategyMap();

    /* renamed from: b */
    volatile StrategyConfig f2321b = null;

    /* renamed from: c */
    final C2684a f2322c = new C2684a();

    /* renamed from: d */
    private final StrategyTable f2323d = new StrategyTable("Unknown");

    /* renamed from: e */
    private final Set<String> f2324e = new HashSet();

    /* renamed from: f */
    private volatile String f2325f = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LruStrategyMap extends SerialLruCache<String, StrategyTable> {
        public LruStrategyMap() {
            super(3);
        }

        @Override // anet.channel.strategy.utils.SerialLruCache
        public boolean entryRemoved(Map.Entry<String, StrategyTable> entry) {
            C2705a.m2640a(new RunnableC2695f(this, entry));
            return true;
        }
    }

    /* renamed from: a */
    public static StrategyInfoHolder m2576a() {
        return new StrategyInfoHolder();
    }

    /* renamed from: g */
    private void m2580g() {
        ALog.m2655i("awcn.StrategyInfoHolder", "restore", null, new Object[0]);
        String str = this.f2325f;
        if (!AwcnConfig.isAsyncLoadStrategyEnable()) {
            if (!TextUtils.isEmpty(str)) {
                m2582a(str, true);
            }
            this.f2321b = (StrategyConfig) C2702m.m2630a("StrategyConfig", null);
            if (this.f2321b != null) {
                this.f2321b.m2575b();
                this.f2321b.m2572a(this);
            }
        }
        C2705a.m2640a(new RunnableC2687d(this, str));
    }

    /* renamed from: c */
    public void m2584c() {
        synchronized (this) {
            try {
                for (StrategyTable strategyTable : this.f2320a.values()) {
                    if (strategyTable.f2334d) {
                        StrategyStatObject strategyStatObject = new StrategyStatObject(1);
                        String str = strategyTable.f2331a;
                        strategyStatObject.writeStrategyFileId = str;
                        C2702m.m2633a(strategyTable, str, strategyStatObject);
                        strategyTable.f2334d = false;
                    }
                }
                C2702m.m2633a(this.f2321b.m2570a(), "StrategyConfig", null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    private void m2579f() {
        Iterator<Map.Entry<String, StrategyTable>> it = this.f2320a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().m2595a();
        }
        synchronized (this) {
            try {
                if (this.f2321b == null) {
                    StrategyConfig strategyConfig = new StrategyConfig();
                    strategyConfig.m2575b();
                    strategyConfig.m2572a(this);
                    this.f2321b = strategyConfig;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m2582a(String str, boolean z11) {
        StrategyStatObject strategyStatObject;
        synchronized (this.f2324e) {
            if (this.f2324e.contains(str)) {
                return;
            }
            this.f2324e.add(str);
            if (z11) {
                strategyStatObject = new StrategyStatObject(0);
                strategyStatObject.readStrategyFileId = str;
            } else {
                strategyStatObject = null;
            }
            StrategyTable strategyTable = (StrategyTable) C2702m.m2630a(str, strategyStatObject);
            if (strategyTable != null) {
                strategyTable.m2595a();
                synchronized (this.f2320a) {
                    this.f2320a.put(strategyTable.f2331a, strategyTable);
                }
            }
            synchronized (this.f2324e) {
                this.f2324e.remove(str);
            }
            if (z11) {
                strategyStatObject.isSucceed = strategyTable != null ? 1 : 0;
                AppMonitor.getInstance().commitStat(strategyStatObject);
            }
        }
    }

    /* renamed from: d */
    public StrategyTable m2585d() {
        StrategyTable strategyTable;
        StrategyTable strategyTable2 = this.f2323d;
        String str = this.f2325f;
        if (TextUtils.isEmpty(str)) {
            return strategyTable2;
        }
        synchronized (this.f2320a) {
            strategyTable = this.f2320a.get(str);
            if (strategyTable == null) {
                strategyTable = new StrategyTable(str);
                this.f2320a.put(str, strategyTable);
            }
        }
        return strategyTable;
    }

    @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
    public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f2322c.m2601a();
        this.f2325f = m2577a(networkStatus);
        String str = this.f2325f;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f2320a) {
            try {
                if (!this.f2320a.containsKey(str)) {
                    C2705a.m2640a(new RunnableC2694e(this, str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private StrategyInfoHolder() {
        try {
            m2578e();
            m2580g();
            m2579f();
        } catch (Throwable unused) {
            m2579f();
        }
    }

    /* renamed from: e */
    private void m2578e() {
        NetworkStatusHelper.addStatusChangeListener(this);
        this.f2325f = m2577a(NetworkStatusHelper.getStatus());
    }

    /* renamed from: b */
    public void m2583b() {
        NetworkStatusHelper.removeStatusChangeListener(this);
    }

    /* renamed from: a */
    private String m2577a(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (networkStatus.isWifi()) {
            String strMd5ToHex = StringUtils.md5ToHex(NetworkStatusHelper.getWifiBSSID());
            return "WIFI$" + (TextUtils.isEmpty(strMd5ToHex) ? "" : strMd5ToHex);
        }
        if (!networkStatus.isMobile()) {
            return "";
        }
        return networkStatus.getType() + "$" + NetworkStatusHelper.getApn();
    }

    /* renamed from: a */
    public void m2581a(C2701l.d dVar) {
        int i11 = dVar.f2404g;
        if (i11 != 0) {
            AmdcRuntimeInfo.updateAmdcLimit(i11, dVar.f2405h);
        }
        m2585d().update(dVar);
        this.f2321b.m2573a(dVar);
    }
}
