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
public class C2776j implements SessionGetCallback {

    /* renamed from: a */
    public final /* synthetic */ RequestStatistic f2691a;

    /* renamed from: b */
    public final /* synthetic */ long f2692b;

    /* renamed from: c */
    public final /* synthetic */ Request f2693c;

    /* renamed from: d */
    public final /* synthetic */ SessionCenter f2694d;

    /* renamed from: e */
    public final /* synthetic */ HttpUrl f2695e;

    /* renamed from: f */
    public final /* synthetic */ boolean f2696f;

    /* renamed from: g */
    public final /* synthetic */ C2773g f2697g;

    public C2776j(C2773g c2773g, RequestStatistic requestStatistic, long j11, Request request, SessionCenter sessionCenter, HttpUrl httpUrl, boolean z11) {
        this.f2697g = c2773g;
        this.f2691a = requestStatistic;
        this.f2692b = j11;
        this.f2693c = request;
        this.f2694d = sessionCenter;
        this.f2695e = httpUrl;
        this.f2696f = z11;
    }

    @Override // anet.channel.SessionGetCallback
    public void onSessionGetFail() {
        ALog.m2654e(C2773g.TAG, "onSessionGetFail", this.f2697g.f2668a.f2703c, "url", this.f2691a.url);
        this.f2691a.connWaitTime = System.currentTimeMillis() - this.f2692b;
        C2773g c2773g = this.f2697g;
        c2773g.m2842a(c2773g.m2837a(null, this.f2694d, this.f2695e, this.f2696f), this.f2693c);
    }

    @Override // anet.channel.SessionGetCallback
    public void onSessionGetSuccess(Session session) {
        ALog.m2655i(C2773g.TAG, "onSessionGetSuccess", this.f2697g.f2668a.f2703c, "Session", session);
        this.f2691a.connWaitTime = System.currentTimeMillis() - this.f2692b;
        this.f2691a.spdyRequestSend = true;
        this.f2697g.m2842a(session, this.f2693c);
    }
}
