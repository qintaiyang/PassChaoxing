package anet.channel;

import anet.channel.SessionRequest;
import anet.channel.entity.C2639b;
import anet.channel.entity.EventCb;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2641f implements EventCb {

    /* renamed from: a */
    final /* synthetic */ SessionRequest.IConnCb f2116a;

    /* renamed from: b */
    final /* synthetic */ long f2117b;

    /* renamed from: c */
    final /* synthetic */ SessionRequest f2118c;

    public C2641f(SessionRequest sessionRequest, SessionRequest.IConnCb iConnCb, long j11) {
        this.f2118c = sessionRequest;
        this.f2116a = iConnCb;
        this.f2117b = j11;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i11, C2639b c2639b) {
        if (session == null) {
            return;
        }
        int i12 = c2639b == null ? 0 : c2639b.f2111b;
        String str = c2639b == null ? "" : c2639b.f2112c;
        if (i11 == 2) {
            ALog.m2652d("awcn.SessionRequest", null, session.f1968p, "Session", session, "EventType", Integer.valueOf(i11), "Event", c2639b);
            this.f2118c.m2373a(session, i12, str);
            SessionRequest sessionRequest = this.f2118c;
            if (sessionRequest.f1992b.m2428c(sessionRequest, session)) {
                this.f2116a.onDisConnect(session, this.f2117b, i11);
                return;
            } else {
                this.f2116a.onFailed(session, this.f2117b, i11, i12);
                return;
            }
        }
        if (i11 == 256) {
            ALog.m2652d("awcn.SessionRequest", null, session.f1968p, "Session", session, "EventType", Integer.valueOf(i11), "Event", c2639b);
            this.f2116a.onFailed(session, this.f2117b, i11, i12);
        } else {
            if (i11 != 512) {
                return;
            }
            ALog.m2652d("awcn.SessionRequest", null, session.f1968p, "Session", session, "EventType", Integer.valueOf(i11), "Event", c2639b);
            this.f2118c.m2373a(session, 0, (String) null);
            this.f2116a.onSuccess(session, this.f2117b);
        }
    }
}
