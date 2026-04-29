package anetwork.channel.unified;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionGetCallback;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2581j implements SessionGetCallback {

    /* renamed from: a */
    public final /* synthetic */ RequestStatistic f1961a;

    /* renamed from: b */
    public final /* synthetic */ long f1962b;

    /* renamed from: c */
    public final /* synthetic */ Request f1963c;

    /* renamed from: d */
    public final /* synthetic */ SessionCenter f1964d;

    /* renamed from: e */
    public final /* synthetic */ HttpUrl f1965e;

    /* renamed from: f */
    public final /* synthetic */ boolean f1966f;

    /* renamed from: g */
    public final /* synthetic */ C2578g f1967g;

    public C2581j(C2578g c2578g, RequestStatistic requestStatistic, long j9, Request request, SessionCenter sessionCenter, HttpUrl httpUrl, boolean z9) {
        this.f1967g = c2578g;
        this.f1961a = requestStatistic;
        this.f1962b = j9;
        this.f1963c = request;
        this.f1964d = sessionCenter;
        this.f1965e = httpUrl;
        this.f1966f = z9;
    }

    @Override // anet.channel.SessionGetCallback
    public void onSessionGetFail() {
        ALog.m1718e(C2578g.TAG, "onSessionGetFail", this.f1967g.f1938a.f1973c, "url", this.f1961a.url);
        this.f1961a.connWaitTime = System.currentTimeMillis() - this.f1962b;
        C2578g c2578g = this.f1967g;
        c2578g.m1906a(c2578g.m1901a(null, this.f1964d, this.f1965e, this.f1966f), this.f1963c);
    }

    @Override // anet.channel.SessionGetCallback
    public void onSessionGetSuccess(Session session) {
        ALog.m1719i(C2578g.TAG, "onSessionGetSuccess", this.f1967g.f1938a.f1973c, "Session", session);
        this.f1961a.connWaitTime = System.currentTimeMillis() - this.f1962b;
        this.f1961a.spdyRequestSend = true;
        this.f1967g.m1906a(session, this.f1963c);
    }
}
