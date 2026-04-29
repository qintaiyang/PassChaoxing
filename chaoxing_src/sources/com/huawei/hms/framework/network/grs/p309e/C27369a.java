package com.huawei.hms.framework.network.grs.p309e;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.C27365a;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p311g.C27380d;
import com.huawei.hms.framework.network.grs.p311g.C27383g;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27388c;
import com.huawei.hms.framework.network.grs.p314h.C27394e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27369a {

    /* renamed from: e */
    private static final String f103071e = "a";

    /* renamed from: f */
    private static final Map<String, Map<String, Map<String, String>>> f103072f = new ConcurrentHashMap(16);

    /* renamed from: a */
    private final Map<String, Long> f103073a = new ConcurrentHashMap(16);

    /* renamed from: b */
    private final C27371c f103074b;

    /* renamed from: c */
    private final C27371c f103075c;

    /* renamed from: d */
    private final C27383g f103076d;

    /* renamed from: a */
    public C27371c m109936a() {
        return this.f103074b;
    }

    /* renamed from: b */
    public C27383g m109940b() {
        return this.f103076d;
    }

    /* renamed from: a */
    public Map<String, String> m109937a(GrsBaseInfo grsBaseInfo, String str, C27370b c27370b, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        Map<String, Map<String, Map<String, String>>> map = f103072f;
        Map<String, Map<String, String>> map2 = map.get(grsParasKey);
        if (map2 != null && !map2.isEmpty()) {
            m109934a(grsBaseInfo, c27370b, context, str);
            return map2.get(str);
        }
        Logger.m109873d(f103071e, "Cache size is: " + map.size());
        return new HashMap();
    }

    /* renamed from: b */
    public void m109941b(GrsBaseInfo grsBaseInfo, Context context) throws NumberFormatException {
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        String strM109946a = this.f103074b.m109946a(grsParasKey, "");
        String strM109946a2 = this.f103074b.m109946a(grsParasKey + "time", "0");
        long j11 = 0;
        if (!TextUtils.isEmpty(strM109946a2) && strM109946a2.matches("\\d+")) {
            try {
                j11 = Long.parseLong(strM109946a2);
            } catch (NumberFormatException e11) {
                Logger.m109883w(f103071e, "convert urlParamKey from String to Long catch NumberFormatException.", e11);
            }
        }
        Map<String, Map<String, Map<String, String>>> map = f103072f;
        map.put(grsParasKey, C27365a.m109897a(strM109946a));
        Logger.m109873d(f103071e, "Cache size is: " + map.size());
        this.f103073a.put(grsParasKey, Long.valueOf(j11));
        m109935a(grsBaseInfo, grsParasKey, context);
    }

    /* renamed from: c */
    public C27371c m109942c() {
        return this.f103075c;
    }

    public C27369a(C27371c c27371c, C27371c c27371c2, C27383g c27383g) {
        this.f103075c = c27371c2;
        this.f103074b = c27371c;
        this.f103076d = c27383g;
        c27383g.m110040a(this);
    }

    /* renamed from: a */
    public void m109938a(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        this.f103074b.m109950b(grsParasKey + "time", "0");
        this.f103073a.remove(grsParasKey + "time");
        Map<String, Map<String, Map<String, String>>> map = f103072f;
        map.remove(grsParasKey);
        Logger.m109873d(f103071e, "Cache size is: " + map.size());
        this.f103076d.m110042a(grsParasKey);
    }

    /* renamed from: a */
    private void m109934a(GrsBaseInfo grsBaseInfo, C27370b c27370b, Context context, String str) {
        Long l11 = this.f103073a.get(grsBaseInfo.getGrsParasKey(true, true, context));
        if (C27394e.m110073a(l11)) {
            c27370b.m109943a(2);
            return;
        }
        if (C27394e.m110074a(l11, 300000L)) {
            this.f103076d.m110041a(new C27388c(grsBaseInfo, context), null, str, this.f103075c, -1);
        }
        c27370b.m109943a(1);
    }

    /* renamed from: a */
    public void m109939a(GrsBaseInfo grsBaseInfo, C27380d c27380d, Context context, C27388c c27388c) {
        if (c27380d.m110022f() == 2) {
            Logger.m109882w(f103071e, "update cache from server failed");
            return;
        }
        if (c27388c.m110054d().size() == 0) {
            String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
            if (c27380d.m110029m()) {
                f103072f.put(grsParasKey, C27365a.m109897a(this.f103074b.m109946a(grsParasKey, "")));
            } else {
                this.f103074b.m109950b(grsParasKey, c27380d.m110026j());
                f103072f.put(grsParasKey, C27365a.m109897a(c27380d.m110026j()));
            }
            if (!TextUtils.isEmpty(c27380d.m110021e())) {
                this.f103074b.m109950b(grsParasKey + HttpHeaders.ETAG, c27380d.m110021e());
            }
            this.f103074b.m109950b(grsParasKey + "time", c27380d.m110012a());
            this.f103073a.put(grsParasKey, Long.valueOf(Long.parseLong(c27380d.m110012a())));
        } else {
            this.f103074b.m109950b("geoipCountryCode", c27380d.m110026j());
            this.f103074b.m109950b("geoipCountryCodetime", c27380d.m110012a());
        }
        Logger.m109873d(f103071e, "Cache size is: " + f103072f.size());
    }

    /* renamed from: a */
    private void m109935a(GrsBaseInfo grsBaseInfo, String str, Context context) {
        if (C27394e.m110074a(this.f103073a.get(str), 300000L)) {
            this.f103076d.m110041a(new C27388c(grsBaseInfo, context), null, null, this.f103075c, -1);
        }
    }
}
