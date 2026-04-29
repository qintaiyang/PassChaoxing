package anet.channel.p014e;

import anet.channel.Session;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.C2444b;
import anet.channel.entity.EventCb;
import anet.channel.statist.Http3DetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2441f implements EventCb {

    /* renamed from: a */
    final /* synthetic */ IConnStrategy f1372a;

    /* renamed from: b */
    final /* synthetic */ RunnableC2440e f1373b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i9, C2444b c2444b) {
        ?? r02 = i9 != 1 ? 0 : 1;
        C2436a.f1357a.m1508a(NetworkStatusHelper.getUniqueId(this.f1373b.f1371b), r02);
        session.close(false);
        Http3DetectStat http3DetectStat = new Http3DetectStat(C2436a.f1358b, this.f1372a);
        http3DetectStat.ret = r02;
        AppMonitor.getInstance().commitStat(http3DetectStat);
    }

    public C2441f(RunnableC2440e runnableC2440e, IConnStrategy iConnStrategy) {
        this.f1373b = runnableC2440e;
        this.f1372a = iConnStrategy;
    }
}
