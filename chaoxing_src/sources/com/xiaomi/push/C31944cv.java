package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.service.C32203q;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cv */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31944cv {

    /* renamed from: a */
    private final String f122230a = "power_consumption_stats";

    /* renamed from: b */
    private final String f122231b = "off_up_ct";

    /* renamed from: c */
    private final String f122232c = "off_dn_ct";

    /* renamed from: d */
    private final String f122233d = "off_ping_ct";

    /* renamed from: e */
    private final String f122234e = "off_pong_ct";

    /* renamed from: f */
    private final String f122235f = "off_dur";

    /* renamed from: g */
    private final String f122236g = "on_up_ct";

    /* renamed from: h */
    private final String f122237h = "on_dn_ct";

    /* renamed from: i */
    private final String f122238i = "on_ping_ct";

    /* renamed from: j */
    private final String f122239j = "on_pong_ct";

    /* renamed from: k */
    private final String f122240k = "on_dur";

    /* renamed from: l */
    private final String f122241l = "start_time";

    /* renamed from: m */
    private final String f122242m = "end_time";

    /* renamed from: n */
    private final String f122243n = "xmsf_vc";

    /* renamed from: o */
    private final String f122244o = "android_vc";

    /* renamed from: p */
    private final String f122245p = "uuid";

    /* renamed from: a */
    public void m129102a(Context context, C31943cu c31943cu) {
        if (c31943cu == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("off_up_ct", Integer.valueOf(c31943cu.m129074a()));
        map.put("off_dn_ct", Integer.valueOf(c31943cu.m129078b()));
        map.put("off_ping_ct", Integer.valueOf(c31943cu.m129082c()));
        map.put("off_pong_ct", Integer.valueOf(c31943cu.m129086d()));
        map.put("off_dur", Long.valueOf(c31943cu.m129075a()));
        map.put("on_up_ct", Integer.valueOf(c31943cu.m129090e()));
        map.put("on_dn_ct", Integer.valueOf(c31943cu.m129092f()));
        map.put("on_ping_ct", Integer.valueOf(c31943cu.m129094g()));
        map.put("on_pong_ct", Integer.valueOf(c31943cu.m129096h()));
        map.put("on_dur", Long.valueOf(c31943cu.m129079b()));
        map.put("start_time", Long.valueOf(c31943cu.m129083c()));
        map.put("end_time", Long.valueOf(c31943cu.m129087d()));
        map.put("xmsf_vc", Integer.valueOf(c31943cu.m129098i()));
        map.put("android_vc", Integer.valueOf(c31943cu.m129100j()));
        map.put("uuid", C32203q.m131099a(context));
        C31984eh.m129478a().mo129477a("power_consumption_stats", map);
    }
}
