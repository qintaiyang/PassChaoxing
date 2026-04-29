package anet.channel.detect;

import androidx.core.app.NotificationCompat;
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
class C2428i implements RequestCb {

    /* renamed from: a */
    final /* synthetic */ C2427h f1342a;

    public C2428i(C2427h c2427h) {
        this.f1342a = c2427h;
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i2, String str, RequestStatistic requestStatistic) {
        ALog.m1719i("anet.HorseRaceDetector", "LongLinkTask request finish", this.f1342a.f1338c, "statusCode", Integer.valueOf(i2), NotificationCompat.CATEGORY_MESSAGE, str);
        if (this.f1342a.f1336a.reqErrorCode == 0) {
            this.f1342a.f1336a.reqErrorCode = i2;
        } else {
            HorseRaceStat horseRaceStat = this.f1342a.f1336a;
            horseRaceStat.reqRet = horseRaceStat.reqErrorCode == 200 ? 1 : 0;
        }
        HorseRaceStat horseRaceStat2 = this.f1342a.f1336a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2427h c2427h = this.f1342a;
        horseRaceStat2.reqTime = (jCurrentTimeMillis - c2427h.f1337b) + c2427h.f1336a.connTime;
        synchronized (this.f1342a.f1336a) {
            this.f1342a.f1336a.notify();
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i2, Map<String, List<String>> map) {
        this.f1342a.f1336a.reqErrorCode = i2;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
    }
}
