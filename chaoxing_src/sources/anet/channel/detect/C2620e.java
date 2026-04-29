package anet.channel.detect;

import anet.channel.AwcnConfig;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.IStrategyListener;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2620e implements IStrategyListener {

    /* renamed from: a */
    final /* synthetic */ C2619d f2063a;

    public C2620e(C2619d c2619d) {
        this.f2063a = c2619d;
    }

    @Override // anet.channel.strategy.IStrategyListener
    public void onStrategyUpdated(C2701l.d dVar) {
        C2701l.c[] cVarArr;
        int i11 = 0;
        ALog.m2655i("anet.HorseRaceDetector", "onStrategyUpdated", null, new Object[0]);
        if (!AwcnConfig.isHorseRaceEnable() || (cVarArr = dVar.f2400c) == null || cVarArr.length == 0) {
            return;
        }
        synchronized (this.f2063a.f2061a) {
            while (true) {
                try {
                    C2701l.c[] cVarArr2 = dVar.f2400c;
                    if (i11 < cVarArr2.length) {
                        C2701l.c cVar = cVarArr2[i11];
                        this.f2063a.f2061a.put(cVar.f2396a, cVar);
                        i11++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
