package anet.channel.strategy;

import anet.channel.strategy.C2505l;
import anet.channel.strategy.StrategyList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2503j implements StrategyList.Predicate<IPConnStrategy> {

    /* renamed from: a */
    final /* synthetic */ C2505l.a f1641a;

    /* renamed from: b */
    final /* synthetic */ String f1642b;

    /* renamed from: c */
    final /* synthetic */ ConnProtocol f1643c;

    /* renamed from: d */
    final /* synthetic */ StrategyList f1644d;

    public C2503j(StrategyList strategyList, C2505l.a aVar, String str, ConnProtocol connProtocol) {
        this.f1644d = strategyList;
        this.f1641a = aVar;
        this.f1642b = str;
        this.f1643c = connProtocol;
    }

    @Override // anet.channel.strategy.StrategyList.Predicate
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean apply(IPConnStrategy iPConnStrategy) {
        if (iPConnStrategy.getPort() == this.f1641a.f1646a && iPConnStrategy.getIp().equals(this.f1642b) && iPConnStrategy.protocol.equals(this.f1643c)) {
            return true;
        }
        return false;
    }
}
