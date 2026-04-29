package anet.channel.detect;

import anet.channel.strategy.C2701l;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IConnStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2625j implements IConnStrategy {

    /* renamed from: a */
    final /* synthetic */ C2701l.e f2073a;

    /* renamed from: b */
    final /* synthetic */ ConnProtocol f2074b;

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

    public C2625j(C2701l.e eVar, ConnProtocol connProtocol) {
        this.f2073a = eVar;
        this.f2074b = connProtocol;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getConnectionTimeout() {
        return this.f2073a.f2407b.f2378c;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public String getIp() {
        return this.f2073a.f2406a;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getPort() {
        return this.f2073a.f2407b.f2376a;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public ConnProtocol getProtocol() {
        return this.f2074b;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getReadTimeout() {
        return this.f2073a.f2407b.f2379d;
    }
}
