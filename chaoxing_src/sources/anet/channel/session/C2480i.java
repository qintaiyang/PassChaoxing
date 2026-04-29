package anet.channel.session;

import anet.channel.IAuth;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.statist.SessionStatistic;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2480i implements IAuth.AuthCallback {

    /* renamed from: a */
    final /* synthetic */ TnetSpdySession f1536a;

    public C2480i(TnetSpdySession tnetSpdySession) {
        this.f1536a = tnetSpdySession;
    }

    @Override // anet.channel.IAuth.AuthCallback
    public void onAuthFail(int i9, String str) {
        this.f1536a.notifyStatus(5, null);
        SessionStatistic sessionStatistic = this.f1536a.f1239q;
        if (sessionStatistic != null) {
            sessionStatistic.closeReason = "Accs_Auth_Fail:" + i9;
            this.f1536a.f1239q.errorCode = (long) i9;
        }
        this.f1536a.close();
    }

    @Override // anet.channel.IAuth.AuthCallback
    public void onAuthSuccess() {
        this.f1536a.notifyStatus(4, null);
        this.f1536a.f1515z = System.currentTimeMillis();
        TnetSpdySession tnetSpdySession = this.f1536a;
        IHeartbeat iHeartbeat = tnetSpdySession.f1506D;
        if (iHeartbeat != null) {
            iHeartbeat.start(tnetSpdySession);
        }
        TnetSpdySession tnetSpdySession2 = this.f1536a;
        SessionStatistic sessionStatistic = tnetSpdySession2.f1239q;
        sessionStatistic.ret = 1;
        ALog.m1716d("awcn.TnetSpdySession", "spdyOnStreamResponse", tnetSpdySession2.f1238p, "authTime", Long.valueOf(sessionStatistic.authTime));
        TnetSpdySession tnetSpdySession3 = this.f1536a;
        if (tnetSpdySession3.f1503A > 0) {
            tnetSpdySession3.f1239q.authTime = System.currentTimeMillis() - this.f1536a.f1503A;
        }
    }
}
