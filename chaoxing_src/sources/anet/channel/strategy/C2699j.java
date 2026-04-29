package anet.channel.strategy;

import anet.channel.strategy.C2701l;
import anet.channel.strategy.StrategyList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2699j implements StrategyList.Predicate<IPConnStrategy> {

    /* renamed from: a */
    final /* synthetic */ C2701l.a f2371a;

    /* renamed from: b */
    final /* synthetic */ String f2372b;

    /* renamed from: c */
    final /* synthetic */ ConnProtocol f2373c;

    /* renamed from: d */
    final /* synthetic */ StrategyList f2374d;

    public C2699j(StrategyList strategyList, C2701l.a aVar, String str, ConnProtocol connProtocol) {
        this.f2374d = strategyList;
        this.f2371a = aVar;
        this.f2372b = str;
        this.f2373c = connProtocol;
    }

    @Override // anet.channel.strategy.StrategyList.Predicate
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean apply(IPConnStrategy iPConnStrategy) {
        if (iPConnStrategy.getPort() == this.f2371a.f2376a && iPConnStrategy.getIp().equals(this.f2372b) && iPConnStrategy.protocol.equals(this.f2373c)) {
            return true;
        }
        return false;
    }
}
