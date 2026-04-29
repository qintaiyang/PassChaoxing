package anet.channel.detect;

import anet.channel.strategy.C2506l;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IConnStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2430j implements IConnStrategy {

    /* renamed from: a */
    final /* synthetic */ C2506l.e f1343a;

    /* renamed from: b */
    final /* synthetic */ ConnProtocol f1344b;

    @Override // anet.channel.strategy.IConnStrategy
    public int getHeartbeat() {
        return 0;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getIpSource() {
        return 2;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getIpType() {
        return 1;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getRetryTimes() {
        return 0;
    }

    public C2430j(C2506l.e eVar, ConnProtocol connProtocol) {
        this.f1343a = eVar;
        this.f1344b = connProtocol;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getConnectionTimeout() {
        return this.f1343a.f1677b.f1648c;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public String getIp() {
        return this.f1343a.f1676a;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getPort() {
        return this.f1343a.f1677b.f1646a;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public ConnProtocol getProtocol() {
        return this.f1344b;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getReadTimeout() {
        return this.f1343a.f1677b.f1649d;
    }
}
