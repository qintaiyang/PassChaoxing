package anet.channel.p014e;

import anet.channel.Session;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.C2443b;
import anet.channel.entity.EventCb;
import anet.channel.statist.Http3DetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2440f implements EventCb {

    /* renamed from: a */
    final /* synthetic */ IConnStrategy f1372a;

    /* renamed from: b */
    final /* synthetic */ RunnableC2439e f1373b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i2, C2443b c2443b) {
        ?? r0 = i2 != 1 ? 0 : 1;
        C2435a.f1357a.m1508a(NetworkStatusHelper.getUniqueId(this.f1373b.f1371b), r0);
        session.close(false);
        Http3DetectStat http3DetectStat = new Http3DetectStat(C2435a.f1358b, this.f1372a);
        http3DetectStat.ret = r0;
        AppMonitor.getInstance().commitStat(http3DetectStat);
    }

    public C2440f(RunnableC2439e runnableC2439e, IConnStrategy iConnStrategy) {
        this.f1373b = runnableC2439e;
        this.f1372a = iConnStrategy;
    }
}
