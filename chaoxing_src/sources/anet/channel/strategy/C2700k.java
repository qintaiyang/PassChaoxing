package anet.channel.strategy;

import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2700k implements Comparator<IPConnStrategy> {

    /* renamed from: a */
    final /* synthetic */ StrategyList f2375a;

    public C2700k(StrategyList strategyList) {
        this.f2375a = strategyList;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
        int i11;
        int i12;
        ConnHistoryItem connHistoryItem = (ConnHistoryItem) this.f2375a.f2327b.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
        ConnHistoryItem connHistoryItem2 = (ConnHistoryItem) this.f2375a.f2327b.get(Integer.valueOf(iPConnStrategy2.getUniqueId()));
        int iM2563a = connHistoryItem.m2563a();
        int iM2563a2 = connHistoryItem2.m2563a();
        if (iM2563a != iM2563a2) {
            return iM2563a - iM2563a2;
        }
        if (iPConnStrategy.f2305a != iPConnStrategy2.f2305a) {
            i11 = iPConnStrategy.f2305a;
            i12 = iPConnStrategy2.f2305a;
        } else {
            i11 = iPConnStrategy.protocol.isHttp;
            i12 = iPConnStrategy2.protocol.isHttp;
        }
        return i11 - i12;
    }
}
