package anet.channel.detect;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.HorseRaceStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2429i implements RequestCb {

    /* renamed from: a */
    final /* synthetic */ C2428h f1342a;

    public C2429i(C2428h c2428h) {
        this.f1342a = c2428h;
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i9, String str, RequestStatistic requestStatistic) {
        ALog.m1719i("anet.HorseRaceDetector", "LongLinkTask request finish", this.f1342a.f1338c, "statusCode", Integer.valueOf(i9), "msg", str);
        if (this.f1342a.f1336a.reqErrorCode == 0) {
            this.f1342a.f1336a.reqErrorCode = i9;
        } else {
            HorseRaceStat horseRaceStat = this.f1342a.f1336a;
            horseRaceStat.reqRet = horseRaceStat.reqErrorCode == 200 ? 1 : 0;
        }
        HorseRaceStat horseRaceStat2 = this.f1342a.f1336a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2428h c2428h = this.f1342a;
        horseRaceStat2.reqTime = (jCurrentTimeMillis - c2428h.f1337b) + c2428h.f1336a.connTime;
        synchronized (this.f1342a.f1336a) {
            this.f1342a.f1336a.notify();
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i9, Map<String, List<String>> map) {
        this.f1342a.f1336a.reqErrorCode = i9;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z9) {
    }
}
