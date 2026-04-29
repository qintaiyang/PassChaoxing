package anet.channel.session;

import anet.channel.IAuth;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.statist.SessionStatistic;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2675i implements IAuth.AuthCallback {

    /* renamed from: a */
    final /* synthetic */ TnetSpdySession f2266a;

    public C2675i(TnetSpdySession tnetSpdySession) {
        this.f2266a = tnetSpdySession;
    }

    @Override // anet.channel.IAuth.AuthCallback
    public void onAuthFail(int i11, String str) {
        this.f2266a.notifyStatus(5, null);
        SessionStatistic sessionStatistic = this.f2266a.f1969q;
        if (sessionStatistic != null) {
            sessionStatistic.closeReason = "Accs_Auth_Fail:" + i11;
            this.f2266a.f1969q.errorCode = (long) i11;
        }
        this.f2266a.close();
    }

    @Override // anet.channel.IAuth.AuthCallback
    public void onAuthSuccess() {
        this.f2266a.notifyStatus(4, null);
        this.f2266a.f2245z = System.currentTimeMillis();
        TnetSpdySession tnetSpdySession = this.f2266a;
        IHeartbeat iHeartbeat = tnetSpdySession.f2236D;
        if (iHeartbeat != null) {
            iHeartbeat.start(tnetSpdySession);
        }
        TnetSpdySession tnetSpdySession2 = this.f2266a;
        SessionStatistic sessionStatistic = tnetSpdySession2.f1969q;
        sessionStatistic.ret = 1;
        ALog.m2652d("awcn.TnetSpdySession", "spdyOnStreamResponse", tnetSpdySession2.f1968p, "authTime", Long.valueOf(sessionStatistic.authTime));
        TnetSpdySession tnetSpdySession3 = this.f2266a;
        if (tnetSpdySession3.f2233A > 0) {
            tnetSpdySession3.f1969q.authTime = System.currentTimeMillis() - this.f2266a.f2233A;
        }
    }
}
