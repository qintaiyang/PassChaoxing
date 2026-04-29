package anet.channel.strategy;

import anet.channel.AwcnConfig;
import anet.channel.entity.ConnType;
import anet.channel.p014e.C2435a;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2501h implements IStrategyFilter {

    /* renamed from: a */
    final /* synthetic */ C2500g f1639a;

    public C2501h(C2500g c2500g) {
        this.f1639a = c2500g;
    }

    @Override // anet.channel.strategy.IStrategyFilter
    public boolean accept(IConnStrategy iConnStrategy) {
        String str = iConnStrategy.getProtocol().protocol;
        if (!ConnType.QUIC.equals(str) && !ConnType.QUIC_PLAIN.equals(str)) {
            boolean zIsHttp3Enable = AwcnConfig.isHttp3Enable();
            boolean zM1500b = C2435a.m1500b();
            if ((zIsHttp3Enable && zM1500b) || (!ConnType.HTTP3.equals(str) && !ConnType.HTTP3_PLAIN.equals(str))) {
                return true;
            }
            ALog.m1719i("awcn.StrategyCenter", "http3 strategy disabled", null, "strategy", iConnStrategy);
            return false;
        }
        ALog.m1719i("awcn.StrategyCenter", "gquic strategy disabled", null, "strategy", iConnStrategy);
        return false;
    }
}
