package com.chaoxing.mobile.contentcenter.video;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.fanzhou.util.C26112r;
import java.util.HashMap;
import mt.C37816f;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VideoBradcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals(C37816f.f139616i)) {
            int intExtra = intent.getIntExtra("module", -1);
            String stringExtra = intent.getStringExtra("videoId");
            String stringExtra2 = intent.getStringExtra("seriesId");
            HashMap map = new HashMap();
            map.put("videoId", stringExtra);
            map.put("seriesId", stringExtra2);
            if (intExtra == 1) {
                String stringExtra3 = intent.getStringExtra("videoName");
                String stringExtra4 = intent.getStringExtra("seriesName");
                map.put("videoName", stringExtra3);
                map.put("seriesName", stringExtra4);
                C26112r.m106746a0(context, C41488a.m167902b(map));
                return;
            }
            if (intExtra == 3) {
                C26112r.m106730M0(context, C41488a.m167902b(map));
                return;
            } else if (intExtra == 4) {
                C26112r.m106756f0(context, C41488a.m167902b(map));
                return;
            } else {
                if (intExtra == 6) {
                    C26112r.m106732N0(context, C41488a.m167902b(map));
                    return;
                }
                return;
            }
        }
        if (intent.getAction().equals(C37816f.f139617j)) {
            if (intent.getIntExtra("module", -1) == 1) {
                String stringExtra5 = intent.getStringExtra("videoId");
                HashMap map2 = new HashMap();
                map2.put("videoId", stringExtra5);
                if (stringExtra5 != null) {
                    C26112r.m106744Z(context, C41488a.m167902b(map2));
                    return;
                }
                return;
            }
            return;
        }
        if (intent.getAction().equals(C37816f.f139618k)) {
            String stringExtra6 = intent.getStringExtra("seriesId");
            String stringExtra7 = intent.getStringExtra("audioId");
            HashMap map3 = new HashMap();
            map3.put("seriesId", stringExtra6);
            map3.put("audioId", stringExtra7);
            C26112r.m106737S(context, C41488a.m167902b(map3));
        }
    }
}
