package com.taobao.accs.net;

import anet.channel.entity.ConnType;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.dispatch.HttpDispatcher;
import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30221h {

    /* renamed from: a */
    private int f114976a = 0;

    /* renamed from: b */
    private List<IConnStrategy> f114977b = new ArrayList();

    /* renamed from: a */
    public List<IConnStrategy> m122407a(String str) {
        List<IConnStrategy> connStrategyListByHost;
        if ((this.f114976a == 0 || this.f114977b.isEmpty()) && (connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(str)) != null && !connStrategyListByHost.isEmpty()) {
            this.f114977b.clear();
            for (IConnStrategy iConnStrategy : connStrategyListByHost) {
                ConnType connTypeValueOf = ConnType.valueOf(iConnStrategy.getProtocol());
                if (connTypeValueOf.getTypeLevel() == ConnType.TypeLevel.SPDY && connTypeValueOf.isSSL()) {
                    this.f114977b.add(iConnStrategy);
                }
            }
        }
        return this.f114977b;
    }

    /* renamed from: b */
    public void m122408b() {
        this.f114976a++;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m122465d("HttpDnsProvider", "updateStrategyPos StrategyPos:" + this.f114976a, new Object[0]);
        }
    }

    /* renamed from: c */
    public int m122410c() {
        return this.f114976a;
    }

    public C30221h(String str) {
        HttpDispatcher.getInstance().addListener(new C30222i(this));
        m122407a(str);
    }

    /* renamed from: b */
    public void m122409b(String str) {
        StrategyCenter.getInstance().forceRefreshStrategy(str);
    }

    /* renamed from: a */
    public IConnStrategy m122405a() {
        return m122406a(this.f114977b);
    }

    /* renamed from: a */
    public IConnStrategy m122406a(List<IConnStrategy> list) {
        if (list != null && !list.isEmpty()) {
            int i11 = this.f114976a;
            if (i11 < 0 || i11 >= list.size()) {
                this.f114976a = 0;
            }
            return list.get(this.f114976a);
        }
        ALog.m122465d("HttpDnsProvider", "strategys null or 0", new Object[0]);
        return null;
    }
}
