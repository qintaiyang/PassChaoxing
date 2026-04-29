package anet.channel.strategy;

import anet.channel.AwcnConfig;
import anet.channel.entity.ConnType;
import anet.channel.p031e.C2631a;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2697h implements IStrategyFilter {

    /* renamed from: a */
    final /* synthetic */ C2696g f2369a;

    public C2697h(C2696g c2696g) {
        this.f2369a = c2696g;
    }

    @Override // anet.channel.strategy.IStrategyFilter
    public boolean accept(IConnStrategy iConnStrategy) {
        String str = iConnStrategy.getProtocol().protocol;
        if (!ConnType.QUIC.equals(str) && !ConnType.QUIC_PLAIN.equals(str)) {
            boolean zIsHttp3Enable = AwcnConfig.isHttp3Enable();
            boolean zM2436b = C2631a.m2436b();
            if ((zIsHttp3Enable && zM2436b) || (!ConnType.HTTP3.equals(str) && !ConnType.HTTP3_PLAIN.equals(str))) {
                return true;
            }
            ALog.m2655i("awcn.StrategyCenter", "http3 strategy disabled", null, Constants.KEY_STRATEGY, iConnStrategy);
            return false;
        }
        ALog.m2655i("awcn.StrategyCenter", "gquic strategy disabled", null, Constants.KEY_STRATEGY, iConnStrategy);
        return false;
    }
}
