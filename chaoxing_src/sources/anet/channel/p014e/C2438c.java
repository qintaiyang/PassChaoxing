package anet.channel.p014e;

import android.content.SharedPreferences;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.C2506l;
import anet.channel.strategy.IStrategyListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2438c implements IStrategyListener {
    @Override // anet.channel.strategy.IStrategyListener
    public void onStrategyUpdated(C2506l.d dVar) {
        String str;
        if (dVar == null || dVar.f1669b == null) {
            return;
        }
        int i9 = 0;
        loop0: while (true) {
            C2506l.b[] bVarArr = dVar.f1669b;
            if (i9 >= bVarArr.length) {
                return;
            }
            C2506l.b bVar = bVarArr[i9];
            str = bVar.f1654a;
            C2506l.a[] aVarArr = bVar.f1661h;
            if (aVarArr != null && aVarArr.length > 0) {
                for (C2506l.a aVar : aVarArr) {
                    String str2 = aVar.f1647b;
                    if (ConnType.HTTP3.equals(str2) || ConnType.HTTP3_PLAIN.equals(str2)) {
                        break loop0;
                    }
                }
            }
            i9++;
        }
        if (!str.equals(C2436a.f1358b)) {
            String unused = C2436a.f1358b = str;
            SharedPreferences.Editor editorEdit = C2436a.f1362f.edit();
            editorEdit.putString("http3_detector_host", C2436a.f1358b);
            editorEdit.apply();
        }
        C2436a.m1497a(NetworkStatusHelper.getStatus());
    }
}
