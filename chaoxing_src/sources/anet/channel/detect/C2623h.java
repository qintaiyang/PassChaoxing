package anet.channel.detect;

import anet.channel.Session;
import anet.channel.entity.C2639b;
import anet.channel.entity.EventCb;
import anet.channel.request.Request;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.strategy.C2701l;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2623h implements EventCb {

    /* renamed from: a */
    final /* synthetic */ HorseRaceStat f2066a;

    /* renamed from: b */
    final /* synthetic */ long f2067b;

    /* renamed from: c */
    final /* synthetic */ String f2068c;

    /* renamed from: d */
    final /* synthetic */ C2701l.e f2069d;

    /* renamed from: e */
    final /* synthetic */ TnetSpdySession f2070e;

    /* renamed from: f */
    final /* synthetic */ C2619d f2071f;

    public C2623h(C2619d c2619d, HorseRaceStat horseRaceStat, long j11, String str, C2701l.e eVar, TnetSpdySession tnetSpdySession) {
        this.f2071f = c2619d;
        this.f2066a = horseRaceStat;
        this.f2067b = j11;
        this.f2068c = str;
        this.f2069d = eVar;
        this.f2070e = tnetSpdySession;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i11, C2639b c2639b) {
        if (this.f2066a.connTime != 0) {
            return;
        }
        this.f2066a.connTime = System.currentTimeMillis() - this.f2067b;
        if (i11 != 1) {
            this.f2066a.connErrorCode = c2639b.f2111b;
            synchronized (this.f2066a) {
                this.f2066a.notify();
            }
            return;
        }
        ALog.m2655i("anet.HorseRaceDetector", "tnetSpdySession connect success", this.f2068c, new Object[0]);
        this.f2066a.connRet = 1;
        HttpUrl httpUrl = HttpUrl.parse(session.getHost() + this.f2069d.f2408c);
        if (httpUrl == null) {
            return;
        }
        this.f2070e.request(new Request.Builder().setUrl(httpUrl).setReadTimeout(this.f2069d.f2407b.f2379d).setRedirectEnable(false).setSeq(this.f2068c).build(), new C2624i(this));
    }
}
