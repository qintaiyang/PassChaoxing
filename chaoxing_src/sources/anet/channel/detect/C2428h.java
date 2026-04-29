package anet.channel.detect;

import anet.channel.Session;
import anet.channel.entity.C2444b;
import anet.channel.entity.EventCb;
import anet.channel.request.Request;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.strategy.C2506l;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2428h implements EventCb {

    /* renamed from: a */
    final /* synthetic */ HorseRaceStat f1336a;

    /* renamed from: b */
    final /* synthetic */ long f1337b;

    /* renamed from: c */
    final /* synthetic */ String f1338c;

    /* renamed from: d */
    final /* synthetic */ C2506l.e f1339d;

    /* renamed from: e */
    final /* synthetic */ TnetSpdySession f1340e;

    /* renamed from: f */
    final /* synthetic */ C2424d f1341f;

    public C2428h(C2424d c2424d, HorseRaceStat horseRaceStat, long j9, String str, C2506l.e eVar, TnetSpdySession tnetSpdySession) {
        this.f1341f = c2424d;
        this.f1336a = horseRaceStat;
        this.f1337b = j9;
        this.f1338c = str;
        this.f1339d = eVar;
        this.f1340e = tnetSpdySession;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i9, C2444b c2444b) {
        if (this.f1336a.connTime != 0) {
            return;
        }
        this.f1336a.connTime = System.currentTimeMillis() - this.f1337b;
        if (i9 != 1) {
            this.f1336a.connErrorCode = c2444b.f1381b;
            synchronized (this.f1336a) {
                this.f1336a.notify();
            }
            return;
        }
        ALog.m1719i("anet.HorseRaceDetector", "tnetSpdySession connect success", this.f1338c, new Object[0]);
        this.f1336a.connRet = 1;
        HttpUrl httpUrl = HttpUrl.parse(session.getHost() + this.f1339d.f1678c);
        if (httpUrl == null) {
            return;
        }
        this.f1340e.request(new Request.Builder().setUrl(httpUrl).setReadTimeout(this.f1339d.f1677b.f1649d).setRedirectEnable(false).setSeq(this.f1338c).build(), new C2429i(this));
    }
}
