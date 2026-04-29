package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.entity.ConnType;
import anet.channel.p031e.C2631a;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.C2708d;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class StrategyTable implements Serializable {

    /* renamed from: e */
    protected static Comparator<StrategyCollection> f2330e = new C2704o();

    /* renamed from: a */
    protected String f2331a;

    /* renamed from: b */
    protected volatile String f2332b;

    /* renamed from: c */
    Map<String, Long> f2333c;

    /* renamed from: d */
    protected transient boolean f2334d = false;

    /* renamed from: f */
    private HostLruCache f2335f;

    /* renamed from: g */
    private volatile transient int f2336g;

    /* renamed from: b */
    private void m2592b() {
        if (HttpDispatcher.getInstance().isInitHostsChanged(this.f2331a)) {
            for (String str : HttpDispatcher.getInstance().getInitHosts()) {
                this.f2335f.put(str, new StrategyCollection(str));
            }
        }
    }

    /* renamed from: a */
    public void m2595a() {
        if (this.f2335f == null) {
            this.f2335f = new HostLruCache(256);
            m2592b();
        }
        Iterator<StrategyCollection> it = this.f2335f.values().iterator();
        while (it.hasNext()) {
            it.next().checkInit();
        }
        ALog.m2655i("awcn.StrategyTable", "strategy map", null, "size", Integer.valueOf(this.f2335f.size()));
        this.f2336g = GlobalAppRuntimeInfo.isTargetProcess() ? 0 : -1;
        if (this.f2333c == null) {
            this.f2333c = new ConcurrentHashMap();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class HostLruCache extends SerialLruCache<String, StrategyCollection> {
        public HostLruCache(int i11) {
            super(i11);
        }

        @Override // anet.channel.strategy.utils.SerialLruCache
        public boolean entryRemoved(Map.Entry<String, StrategyCollection> entry) {
            if (!entry.getValue().f2312d) {
                return true;
            }
            Iterator<Map.Entry<String, StrategyCollection>> it = entrySet().iterator();
            while (it.hasNext()) {
                if (!it.next().getValue().f2312d) {
                    it.remove();
                    return false;
                }
            }
            return false;
        }
    }

    public void update(C2701l.d dVar) {
        C2701l.b[] bVarArr;
        String str;
        ALog.m2655i("awcn.StrategyTable", "update strategyTable with httpDns response", this.f2331a, new Object[0]);
        try {
            this.f2332b = dVar.f2398a;
            this.f2336g = dVar.f2403f;
            bVarArr = dVar.f2399b;
        } catch (Throwable th2) {
            ALog.m2653e("awcn.StrategyTable", "fail to update strategyTable", this.f2331a, th2, new Object[0]);
        }
        if (bVarArr == null) {
            return;
        }
        synchronized (this.f2335f) {
            for (C2701l.b bVar : bVarArr) {
                try {
                    if (bVar != null && (str = bVar.f2384a) != null) {
                        if (bVar.f2393j) {
                            this.f2335f.remove(str);
                        } else {
                            StrategyCollection strategyCollection = this.f2335f.get(str);
                            if (strategyCollection == null) {
                                strategyCollection = new StrategyCollection(bVar.f2384a);
                                this.f2335f.put(bVar.f2384a, strategyCollection);
                            }
                            strategyCollection.update(bVar);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.f2334d = true;
        if (ALog.isPrintLog(1)) {
            StringBuilder sb2 = new StringBuilder("uniqueId : ");
            sb2.append(this.f2331a);
            sb2.append("\n-------------------------domains:------------------------------------");
            ALog.m2652d("awcn.StrategyTable", sb2.toString(), null, new Object[0]);
            synchronized (this.f2335f) {
                try {
                    for (Map.Entry<String, StrategyCollection> entry : this.f2335f.entrySet()) {
                        sb2.setLength(0);
                        sb2.append(entry.getKey());
                        sb2.append(" = ");
                        sb2.append(entry.getValue().toString());
                        ALog.m2652d("awcn.StrategyTable", sb2.toString(), null, new Object[0]);
                    }
                } finally {
                }
            }
        }
    }

    public StrategyTable(String str) {
        this.f2331a = str;
        m2595a();
    }

    /* renamed from: c */
    private void m2594c() {
        TreeSet treeSet;
        try {
            if (HttpDispatcher.getInstance().isInitHostsChanged(this.f2331a)) {
                synchronized (this.f2335f) {
                    try {
                        treeSet = null;
                        for (String str : HttpDispatcher.getInstance().getInitHosts()) {
                            if (!this.f2335f.containsKey(str)) {
                                this.f2335f.put(str, new StrategyCollection(str));
                                if (treeSet == null) {
                                    treeSet = new TreeSet();
                                }
                                treeSet.add(str);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (treeSet != null) {
                    m2591a(treeSet);
                }
            }
        } catch (Exception e11) {
            ALog.m2653e("awcn.StrategyTable", "checkInitHost failed", this.f2331a, e11, new Object[0]);
        }
    }

    public String getCnameByHost(String str) {
        StrategyCollection strategyCollection;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f2335f) {
            strategyCollection = this.f2335f.get(str);
        }
        if (strategyCollection != null && strategyCollection.isExpired() && AmdcRuntimeInfo.getAmdcLimitLevel() == 0) {
            m2590a(str);
        }
        if (strategyCollection == null) {
            return null;
        }
        return strategyCollection.f2311c;
    }

    public List<IConnStrategy> queryByHost(String str) {
        StrategyCollection strategyCollection;
        if (!TextUtils.isEmpty(str) && C2708d.m2648c(str)) {
            m2594c();
            synchronized (this.f2335f) {
                try {
                    strategyCollection = this.f2335f.get(str);
                    if (strategyCollection == null) {
                        strategyCollection = new StrategyCollection(str);
                        this.f2335f.put(str, strategyCollection);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (strategyCollection.f2310b == 0 || (strategyCollection.isExpired() && AmdcRuntimeInfo.getAmdcLimitLevel() == 0)) {
                m2590a(str);
            }
            return strategyCollection.queryStrategyList();
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: b */
    private void m2593b(Set<String> set) {
        TreeSet treeSet = new TreeSet(f2330e);
        synchronized (this.f2335f) {
            treeSet.addAll(this.f2335f.values());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            StrategyCollection strategyCollection = (StrategyCollection) it.next();
            if (!strategyCollection.isExpired() || set.size() >= 40) {
                return;
            }
            strategyCollection.f2310b = 30000 + jCurrentTimeMillis;
            set.add(strategyCollection.f2309a);
        }
    }

    /* renamed from: a */
    private void m2590a(String str) {
        TreeSet treeSet = new TreeSet();
        treeSet.add(str);
        m2591a(treeSet);
    }

    /* renamed from: a */
    public void m2597a(String str, boolean z11) {
        StrategyCollection strategyCollection;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f2335f) {
            try {
                strategyCollection = this.f2335f.get(str);
                if (strategyCollection == null) {
                    strategyCollection = new StrategyCollection(str);
                    this.f2335f.put(str, strategyCollection);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11 || strategyCollection.f2310b == 0 || (strategyCollection.isExpired() && AmdcRuntimeInfo.getAmdcLimitLevel() == 0)) {
            m2590a(str);
        }
    }

    /* renamed from: a */
    private void m2591a(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        if ((GlobalAppRuntimeInfo.isAppBackground() && AppLifecycle.lastEnterBackgroundTime > 0) || !NetworkStatusHelper.isConnected()) {
            ALog.m2655i("awcn.StrategyTable", "app in background or no network", this.f2331a, new Object[0]);
            return;
        }
        int amdcLimitLevel = AmdcRuntimeInfo.getAmdcLimitLevel();
        if (amdcLimitLevel == 3) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f2335f) {
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    StrategyCollection strategyCollection = this.f2335f.get(it.next());
                    if (strategyCollection != null) {
                        strategyCollection.f2310b = 30000 + jCurrentTimeMillis;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (amdcLimitLevel == 0) {
            m2593b(set);
        }
        HttpDispatcher.getInstance().sendAmdcRequest(set, this.f2336g);
    }

    /* renamed from: a */
    public void m2596a(String str, IConnStrategy iConnStrategy, ConnEvent connEvent) {
        StrategyCollection strategyCollection;
        if (ALog.isPrintLog(1)) {
            ALog.m2652d("awcn.StrategyTable", "[notifyConnEvent]", null, "Host", str, "IConnStrategy", iConnStrategy, "ConnEvent", connEvent);
        }
        String str2 = iConnStrategy.getProtocol().protocol;
        if (ConnType.HTTP3.equals(str2) || ConnType.HTTP3_PLAIN.equals(str2)) {
            C2631a.m2434a(connEvent.isSuccess);
            ALog.m2654e("awcn.StrategyTable", "enable http3", null, "uniqueId", this.f2331a, "enable", Boolean.valueOf(connEvent.isSuccess));
        }
        if (!connEvent.isSuccess && C2708d.m2647b(iConnStrategy.getIp())) {
            this.f2333c.put(str, Long.valueOf(System.currentTimeMillis()));
            ALog.m2654e("awcn.StrategyTable", "disable ipv6", null, "uniqueId", this.f2331a, "host", str);
        }
        synchronized (this.f2335f) {
            strategyCollection = this.f2335f.get(str);
        }
        if (strategyCollection != null) {
            strategyCollection.notifyConnEvent(iConnStrategy, connEvent);
        }
    }

    /* renamed from: a */
    public boolean m2598a(String str, long j11) {
        Long l11 = this.f2333c.get(str);
        if (l11 == null) {
            return false;
        }
        if (l11.longValue() + j11 >= System.currentTimeMillis()) {
            return true;
        }
        this.f2333c.remove(str);
        return false;
    }
}
