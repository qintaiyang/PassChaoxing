package anet.channel;

import anet.channel.entity.C2639b;
import anet.channel.entity.EventCb;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.StrategyCenter;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2644g implements EventCb {

    /* renamed from: a */
    final /* synthetic */ Session f2129a;

    /* renamed from: b */
    final /* synthetic */ SessionRequest f2130b;

    public C2644g(SessionRequest sessionRequest, Session session) {
        this.f2130b = sessionRequest;
        this.f2129a = session;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i11, C2639b c2639b) {
        ALog.m2652d("awcn.SessionRequest", "Receive session event", null, "eventType", Integer.valueOf(i11));
        ConnEvent connEvent = new ConnEvent();
        if (i11 == 512) {
            connEvent.isSuccess = true;
        }
        SessionInfo sessionInfo = this.f2130b.f1993c;
        if (sessionInfo != null) {
            connEvent.isAccs = sessionInfo.isAccs;
        }
        StrategyCenter.getInstance().notifyConnEvent(this.f2129a.getRealHost(), this.f2129a.getConnStrategy(), connEvent);
    }
}
