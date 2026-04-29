package anet.channel.detect;

import anet.channel.AwcnConfig;
import anet.channel.strategy.C2505l;
import anet.channel.strategy.IStrategyListener;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2424e implements IStrategyListener {

    /* renamed from: a */
    final /* synthetic */ C2423d f1333a;

    public C2424e(C2423d c2423d) {
        this.f1333a = c2423d;
    }

    @Override // anet.channel.strategy.IStrategyListener
    public void onStrategyUpdated(C2505l.d dVar) {
        C2505l.c[] cVarArr;
        int i2 = 0;
        ALog.m1719i("anet.HorseRaceDetector", "onStrategyUpdated", null, new Object[0]);
        if (!AwcnConfig.isHorseRaceEnable() || (cVarArr = dVar.f1670c) == null || cVarArr.length == 0) {
            return;
        }
        synchronized (this.f1333a.f1331a) {
            while (true) {
                try {
                    C2505l.c[] cVarArr2 = dVar.f1670c;
                    if (i2 < cVarArr2.length) {
                        C2505l.c cVar = cVarArr2[i2];
                        this.f1333a.f1331a.put(cVar.f1666a, cVar);
                        i2++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
