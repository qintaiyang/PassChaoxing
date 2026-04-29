package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.utils.C2708d;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class StrategyConfig implements Serializable {
    public static final String NO_RESULT = "No_Result";

    /* renamed from: a */
    private SerialLruCache<String, String> f2317a = null;

    /* renamed from: b */
    private Map<String, String> f2318b = null;

    /* renamed from: c */
    private transient StrategyInfoHolder f2319c = null;

    /* renamed from: a */
    public StrategyConfig m2570a() {
        StrategyConfig strategyConfig = new StrategyConfig();
        synchronized (this) {
            strategyConfig.f2317a = new SerialLruCache<>(this.f2317a, 256);
            strategyConfig.f2318b = new ConcurrentHashMap(this.f2318b);
            strategyConfig.f2319c = this.f2319c;
        }
        return strategyConfig;
    }

    /* renamed from: b */
    public void m2575b() {
        if (this.f2317a == null) {
            this.f2317a = new SerialLruCache<>(256);
        }
        if (this.f2318b == null) {
            this.f2318b = new ConcurrentHashMap();
        }
    }

    /* renamed from: b */
    public String m2574b(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this) {
            str2 = this.f2318b.get(str);
        }
        return str2;
    }

    /* renamed from: a */
    public void m2572a(StrategyInfoHolder strategyInfoHolder) {
        this.f2319c = strategyInfoHolder;
    }

    /* renamed from: a */
    public void m2573a(C2701l.d dVar) {
        if (dVar.f2399b == null) {
            return;
        }
        synchronized (this) {
            TreeMap treeMap = null;
            int i11 = 0;
            while (true) {
                try {
                    C2701l.b[] bVarArr = dVar.f2399b;
                    if (i11 >= bVarArr.length) {
                        break;
                    }
                    C2701l.b bVar = bVarArr[i11];
                    if (bVar.f2393j) {
                        this.f2317a.remove(bVar.f2384a);
                    } else if (bVar.f2387d != null) {
                        if (treeMap == null) {
                            treeMap = new TreeMap();
                        }
                        treeMap.put(bVar.f2384a, bVar.f2387d);
                    } else {
                        if (!"http".equalsIgnoreCase(bVar.f2386c) && !"https".equalsIgnoreCase(bVar.f2386c)) {
                            this.f2317a.put(bVar.f2384a, NO_RESULT);
                        } else {
                            this.f2317a.put(bVar.f2384a, bVar.f2386c);
                        }
                        if (!TextUtils.isEmpty(bVar.f2388e)) {
                            this.f2318b.put(bVar.f2384a, bVar.f2388e);
                        } else {
                            this.f2318b.remove(bVar.f2384a);
                        }
                    }
                    i11++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (treeMap != null) {
                for (Map.Entry entry : treeMap.entrySet()) {
                    String str = (String) entry.getValue();
                    if (this.f2317a.containsKey(str)) {
                        this.f2317a.put(entry.getKey(), this.f2317a.get(str));
                    } else {
                        this.f2317a.put(entry.getKey(), NO_RESULT);
                    }
                }
            }
        }
        if (ALog.isPrintLog(1)) {
            ALog.m2652d("awcn.StrategyConfig", "", null, "SchemeMap", this.f2317a.toString());
            ALog.m2652d("awcn.StrategyConfig", "", null, "UnitMap", this.f2318b.toString());
        }
    }

    /* renamed from: a */
    public String m2571a(String str) {
        String str2;
        if (TextUtils.isEmpty(str) || !C2708d.m2648c(str)) {
            return null;
        }
        synchronized (this) {
            try {
                str2 = this.f2317a.get(str);
                if (str2 == null) {
                    this.f2317a.put(str, NO_RESULT);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (str2 == null) {
            this.f2319c.m2585d().m2597a(str, false);
            return str2;
        }
        if (NO_RESULT.equals(str2)) {
            return null;
        }
        return str2;
    }
}
