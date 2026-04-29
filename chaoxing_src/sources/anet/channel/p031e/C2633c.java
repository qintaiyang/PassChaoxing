package anet.channel.p031e;

import android.content.SharedPreferences;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.IStrategyListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2633c implements IStrategyListener {
    @Override // anet.channel.strategy.IStrategyListener
    public void onStrategyUpdated(C2701l.d dVar) {
        String str;
        if (dVar == null || dVar.f2399b == null) {
            return;
        }
        int i11 = 0;
        loop0: while (true) {
            C2701l.b[] bVarArr = dVar.f2399b;
            if (i11 >= bVarArr.length) {
                return;
            }
            C2701l.b bVar = bVarArr[i11];
            str = bVar.f2384a;
            C2701l.a[] aVarArr = bVar.f2391h;
            if (aVarArr != null && aVarArr.length > 0) {
                for (C2701l.a aVar : aVarArr) {
                    String str2 = aVar.f2377b;
                    if (ConnType.HTTP3.equals(str2) || ConnType.HTTP3_PLAIN.equals(str2)) {
                        break loop0;
                    }
                }
            }
            i11++;
        }
        if (!str.equals(C2631a.f2088b)) {
            String unused = C2631a.f2088b = str;
            SharedPreferences.Editor editorEdit = C2631a.f2092f.edit();
            editorEdit.putString("http3_detector_host", C2631a.f2088b);
            editorEdit.apply();
        }
        C2631a.m2433a(NetworkStatusHelper.getStatus());
    }
}
