package anet.channel.strategy;

import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.PolicyVersionStat;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.util.ALog;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class StrategyCollection implements Serializable {

    /* renamed from: a */
    String f2309a;

    /* renamed from: b */
    volatile long f2310b;

    /* renamed from: c */
    volatile String f2311c;

    /* renamed from: d */
    boolean f2312d;

    /* renamed from: e */
    int f2313e;

    /* renamed from: f */
    private StrategyList f2314f;

    /* renamed from: g */
    private transient long f2315g;

    /* renamed from: h */
    private transient boolean f2316h;

    public StrategyCollection() {
        this.f2314f = null;
        this.f2310b = 0L;
        this.f2311c = null;
        this.f2312d = false;
        this.f2313e = 0;
        this.f2315g = 0L;
        this.f2316h = true;
    }

    public synchronized void checkInit() {
        if (System.currentTimeMillis() - this.f2310b > 172800000) {
            this.f2314f = null;
            return;
        }
        StrategyList strategyList = this.f2314f;
        if (strategyList != null) {
            strategyList.checkInit();
        }
    }

    public synchronized void notifyConnEvent(IConnStrategy iConnStrategy, ConnEvent connEvent) {
        StrategyList strategyList = this.f2314f;
        if (strategyList != null) {
            strategyList.notifyConnEvent(iConnStrategy, connEvent);
            if (!connEvent.isSuccess && this.f2314f.shouldRefresh()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f2315g > 60000) {
                    StrategyCenter.getInstance().forceRefreshStrategy(this.f2309a);
                    this.f2315g = jCurrentTimeMillis;
                }
            }
        }
    }

    public synchronized List<IConnStrategy> queryStrategyList() {
        if (this.f2314f == null) {
            return Collections.EMPTY_LIST;
        }
        if (this.f2316h) {
            this.f2316h = false;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.f2309a, this.f2313e);
            policyVersionStat.reportType = 0;
            AppMonitor.getInstance().commitStat(policyVersionStat);
        }
        return this.f2314f.getStrategyList();
    }

    public synchronized void update(C2701l.b bVar) {
        C2701l.e[] eVarArr;
        C2701l.a[] aVarArr;
        this.f2310b = System.currentTimeMillis() + (bVar.f2385b * 1000);
        if (!bVar.f2384a.equalsIgnoreCase(this.f2309a)) {
            ALog.m2654e("StrategyCollection", "update error!", null, "host", this.f2309a, "dnsInfo.host", bVar.f2384a);
            return;
        }
        int i11 = this.f2313e;
        int i12 = bVar.f2395l;
        if (i11 != i12) {
            this.f2313e = i12;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.f2309a, i12);
            policyVersionStat.reportType = 1;
            AppMonitor.getInstance().commitStat(policyVersionStat);
        }
        this.f2311c = bVar.f2387d;
        String[] strArr = bVar.f2389f;
        if ((strArr != null && strArr.length != 0 && (aVarArr = bVar.f2391h) != null && aVarArr.length != 0) || ((eVarArr = bVar.f2392i) != null && eVarArr.length != 0)) {
            if (this.f2314f == null) {
                this.f2314f = new StrategyList();
            }
            this.f2314f.update(bVar);
            return;
        }
        this.f2314f = null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("\nStrategyList = ");
        sb2.append(this.f2310b);
        StrategyList strategyList = this.f2314f;
        if (strategyList != null) {
            sb2.append(strategyList.toString());
        } else if (this.f2311c != null) {
            sb2.append('[');
            sb2.append(this.f2309a);
            sb2.append("=>");
            sb2.append(this.f2311c);
            sb2.append(']');
        } else {
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        }
        return sb2.toString();
    }

    public boolean isExpired() {
        if (System.currentTimeMillis() > this.f2310b) {
            return true;
        }
        return false;
    }

    public StrategyCollection(String str) {
        this.f2314f = null;
        this.f2310b = 0L;
        this.f2311c = null;
        this.f2312d = false;
        this.f2313e = 0;
        this.f2315g = 0L;
        this.f2316h = true;
        this.f2309a = str;
        this.f2312d = DispatchConstants.isAmdcServerDomain(str);
    }
}
