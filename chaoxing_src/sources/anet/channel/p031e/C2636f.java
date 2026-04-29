package anet.channel.p031e;

import anet.channel.Session;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.C2639b;
import anet.channel.entity.EventCb;
import anet.channel.statist.Http3DetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2636f implements EventCb {

    /* renamed from: a */
    final /* synthetic */ IConnStrategy f2102a;

    /* renamed from: b */
    final /* synthetic */ RunnableC2635e f2103b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i11, C2639b c2639b) {
        ?? r02 = i11 != 1 ? 0 : 1;
        C2631a.f2087a.m2444a(NetworkStatusHelper.getUniqueId(this.f2103b.f2101b), r02);
        session.close(false);
        Http3DetectStat http3DetectStat = new Http3DetectStat(C2631a.f2088b, this.f2102a);
        http3DetectStat.ret = r02;
        AppMonitor.getInstance().commitStat(http3DetectStat);
    }

    public C2636f(RunnableC2635e runnableC2635e, IConnStrategy iConnStrategy) {
        this.f2103b = runnableC2635e;
        this.f2102a = iConnStrategy;
    }
}
