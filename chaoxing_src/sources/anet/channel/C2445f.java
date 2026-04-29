package anet.channel;

import anet.channel.SessionRequest;
import anet.channel.entity.C2443b;
import anet.channel.entity.EventCb;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2445f implements EventCb {

    /* renamed from: a */
    final /* synthetic */ SessionRequest.IConnCb f1386a;

    /* renamed from: b */
    final /* synthetic */ long f1387b;

    /* renamed from: c */
    final /* synthetic */ SessionRequest f1388c;

    public C2445f(SessionRequest sessionRequest, SessionRequest.IConnCb iConnCb, long j2) {
        this.f1388c = sessionRequest;
        this.f1386a = iConnCb;
        this.f1387b = j2;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i2, C2443b c2443b) {
        if (session == null) {
            return;
        }
        int i3 = c2443b == null ? 0 : c2443b.f1381b;
        String str = c2443b == null ? "" : c2443b.f1382c;
        if (i2 == 2) {
            ALog.m1716d("awcn.SessionRequest", null, session.f1238p, "Session", session, "EventType", Integer.valueOf(i2), "Event", c2443b);
            this.f1388c.m1437a(session, i3, str);
            SessionRequest sessionRequest = this.f1388c;
            if (sessionRequest.f1262b.m1492c(sessionRequest, session)) {
                this.f1386a.onDisConnect(session, this.f1387b, i2);
                return;
            } else {
                this.f1386a.onFailed(session, this.f1387b, i2, i3);
                return;
            }
        }
        if (i2 == 256) {
            ALog.m1716d("awcn.SessionRequest", null, session.f1238p, "Session", session, "EventType", Integer.valueOf(i2), "Event", c2443b);
            this.f1386a.onFailed(session, this.f1387b, i2, i3);
        } else {
            if (i2 != 512) {
                return;
            }
            ALog.m1716d("awcn.SessionRequest", null, session.f1238p, "Session", session, "EventType", Integer.valueOf(i2), "Event", c2443b);
            this.f1388c.m1437a(session, 0, (String) null);
            this.f1386a.onSuccess(session, this.f1387b);
        }
    }
}
