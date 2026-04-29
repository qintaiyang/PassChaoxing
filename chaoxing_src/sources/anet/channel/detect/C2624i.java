package anet.channel.detect;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.HorseRaceStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2624i implements RequestCb {

    /* renamed from: a */
    final /* synthetic */ C2623h f2072a;

    public C2624i(C2623h c2623h) {
        this.f2072a = c2623h;
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
        ALog.m2655i("anet.HorseRaceDetector", "LongLinkTask request finish", this.f2072a.f2068c, HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(i11), "msg", str);
        if (this.f2072a.f2066a.reqErrorCode == 0) {
            this.f2072a.f2066a.reqErrorCode = i11;
        } else {
            HorseRaceStat horseRaceStat = this.f2072a.f2066a;
            horseRaceStat.reqRet = horseRaceStat.reqErrorCode == 200 ? 1 : 0;
        }
        HorseRaceStat horseRaceStat2 = this.f2072a.f2066a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2623h c2623h = this.f2072a;
        horseRaceStat2.reqTime = (jCurrentTimeMillis - c2623h.f2067b) + c2623h.f2066a.connTime;
        synchronized (this.f2072a.f2066a) {
            this.f2072a.f2066a.notify();
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i11, Map<String, List<String>> map) {
        this.f2072a.f2066a.reqErrorCode = i11;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z11) {
    }
}
