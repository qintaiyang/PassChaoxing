package anet.channel.strategy;

import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2504k implements Comparator<IPConnStrategy> {

    /* renamed from: a */
    final /* synthetic */ StrategyList f1645a;

    public C2504k(StrategyList strategyList) {
        this.f1645a = strategyList;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
        int i2;
        int i3;
        ConnHistoryItem connHistoryItem = (ConnHistoryItem) this.f1645a.f1597b.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
        ConnHistoryItem connHistoryItem2 = (ConnHistoryItem) this.f1645a.f1597b.get(Integer.valueOf(iPConnStrategy2.getUniqueId()));
        int iM1627a = connHistoryItem.m1627a();
        int iM1627a2 = connHistoryItem2.m1627a();
        if (iM1627a != iM1627a2) {
            return iM1627a - iM1627a2;
        }
        if (iPConnStrategy.f1575a != iPConnStrategy2.f1575a) {
            i2 = iPConnStrategy.f1575a;
            i3 = iPConnStrategy2.f1575a;
        } else {
            i2 = iPConnStrategy.protocol.isHttp;
            i3 = iPConnStrategy2.protocol.isHttp;
        }
        return i2 - i3;
    }
}
