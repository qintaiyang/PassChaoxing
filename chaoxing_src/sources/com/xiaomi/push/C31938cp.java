package com.xiaomi.push;

import android.content.Context;
import com.chaoxing.mobile.chat.C8560b;
import com.ksyun.media.player.KSYMediaMeta;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.push.service.C32203q;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cp */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31938cp {

    /* renamed from: a */
    private final String f122186a = "disconnection_event";

    /* renamed from: b */
    private final String f122187b = "count";

    /* renamed from: c */
    private final String f122188c = "host";

    /* renamed from: d */
    private final String f122189d = "network_state";

    /* renamed from: e */
    private final String f122190e = C8560b.f28065B;

    /* renamed from: f */
    private final String f122191f = "ping_interval";

    /* renamed from: g */
    private final String f122192g = C30777bt.f117943T;

    /* renamed from: h */
    private final String f122193h = "wifi_digest";

    /* renamed from: i */
    private final String f122194i = "duration";

    /* renamed from: j */
    private final String f122195j = "disconnect_time";

    /* renamed from: k */
    private final String f122196k = KSYMediaMeta.IJKM_KEY_HTTP_CONNECT_TIME;

    /* renamed from: l */
    private final String f122197l = "xmsf_vc";

    /* renamed from: m */
    private final String f122198m = "android_vc";

    /* renamed from: n */
    private final String f122199n = "uuid";

    /* renamed from: a */
    public void m129036a(Context context, List<C31937co> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        C31936cn.m129006a("upload size = " + list.size());
        String strM131099a = C32203q.m131099a(context);
        for (C31937co c31937co : list) {
            HashMap map = new HashMap();
            map.put("count", Integer.valueOf(c31937co.m129010a()));
            map.put("host", c31937co.m129012a());
            map.put("network_state", Integer.valueOf(c31937co.m129016b()));
            map.put(C8560b.f28065B, Integer.valueOf(c31937co.m129022c()));
            map.put("ping_interval", Long.valueOf(c31937co.m129011a()));
            map.put(C30777bt.f117943T, Integer.valueOf(c31937co.m129026d()));
            map.put("wifi_digest", c31937co.m129018b());
            map.put("connected_network_type", Integer.valueOf(c31937co.m129030e()));
            map.put("duration", Long.valueOf(c31937co.m129017b()));
            map.put("disconnect_time", Long.valueOf(c31937co.m129023c()));
            map.put(KSYMediaMeta.IJKM_KEY_HTTP_CONNECT_TIME, Long.valueOf(c31937co.m129027d()));
            map.put("xmsf_vc", Integer.valueOf(c31937co.m129032f()));
            map.put("android_vc", Integer.valueOf(c31937co.m129034g()));
            map.put("uuid", strM131099a);
            C31984eh.m129478a().mo129477a("disconnection_event", map);
        }
    }
}
