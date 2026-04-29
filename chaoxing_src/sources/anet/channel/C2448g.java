package anet.channel;

import anet.channel.entity.C2443b;
import anet.channel.entity.EventCb;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.StrategyCenter;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2448g implements EventCb {

    /* renamed from: a */
    final /* synthetic */ Session f1399a;

    /* renamed from: b */
    final /* synthetic */ SessionRequest f1400b;

    public C2448g(SessionRequest sessionRequest, Session session) {
        this.f1400b = sessionRequest;
        this.f1399a = session;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i2, C2443b c2443b) {
        ALog.m1716d("awcn.SessionRequest", "Receive session event", null, "eventType", Integer.valueOf(i2));
        ConnEvent connEvent = new ConnEvent();
        if (i2 == 512) {
            connEvent.isSuccess = true;
        }
        SessionInfo sessionInfo = this.f1400b.f1263c;
        if (sessionInfo != null) {
            connEvent.isAccs = sessionInfo.isAccs;
        }
        StrategyCenter.getInstance().notifyConnEvent(this.f1399a.getRealHost(), this.f1399a.getConnStrategy(), connEvent);
    }
}
