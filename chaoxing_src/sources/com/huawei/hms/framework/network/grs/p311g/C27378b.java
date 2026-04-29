package com.huawei.hms.framework.network.grs.p311g;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.C27365a;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p309e.C27369a;
import com.huawei.hms.framework.network.grs.p309e.C27371c;
import com.huawei.hms.framework.network.grs.p311g.p313j.C27388c;
import com.huawei.hms.framework.network.grs.p314h.C27394e;
import org.json.JSONException;
import org.slf4j.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27378b {

    /* renamed from: a */
    private final Context f103099a;

    /* renamed from: b */
    private final GrsBaseInfo f103100b;

    /* renamed from: c */
    private final C27369a f103101c;

    /* renamed from: a */
    public String m109987a(boolean z11) throws NumberFormatException {
        String strM110043a;
        String str = C27365a.m109899a(this.f103101c.m109936a().m109946a("geoipCountryCode", ""), "geoip.countrycode").get(Logger.ROOT_LOGGER_NAME);
        com.huawei.hms.framework.common.Logger.m109878i("GeoipCountry", "geoIpCountry is: " + str);
        String strM109946a = this.f103101c.m109936a().m109946a("geoipCountryCodetime", "0");
        long j11 = 0;
        if (!TextUtils.isEmpty(strM109946a) && strM109946a.matches("\\d+")) {
            try {
                j11 = Long.parseLong(strM109946a);
            } catch (NumberFormatException e11) {
                com.huawei.hms.framework.common.Logger.m109883w("GeoipCountry", "convert urlParamKey from String to Long catch NumberFormatException.", e11);
            }
        }
        if (TextUtils.isEmpty(str) || C27394e.m110073a(Long.valueOf(j11))) {
            C27388c c27388c = new C27388c(this.f103100b, this.f103099a);
            c27388c.m110051a("geoip.countrycode");
            C27371c c27371cM109942c = this.f103101c.m109942c();
            if (c27371cM109942c != null) {
                try {
                    strM110043a = C27384h.m110043a(c27371cM109942c.m109946a("services", ""), c27388c.m110053c());
                } catch (JSONException e12) {
                    com.huawei.hms.framework.common.Logger.m109884w("GeoipCountry", "getGeoipCountry merge services occure jsonException. %s", StringUtils.anonymizeMessage(e12.getMessage()));
                    strM110043a = null;
                }
                if (!TextUtils.isEmpty(strM110043a)) {
                    c27371cM109942c.m109950b("services", strM110043a);
                }
            }
            if (z11) {
                C27380d c27380dM110039a = this.f103101c.m109940b().m110039a(c27388c, "geoip.countrycode", c27371cM109942c, -1);
                if (c27380dM110039a != null) {
                    str = C27365a.m109899a(c27380dM110039a.m110026j(), "geoip.countrycode").get(Logger.ROOT_LOGGER_NAME);
                }
                com.huawei.hms.framework.common.Logger.m109878i("GeoipCountry", "sync request to query geoip.countrycode is:" + str);
            } else {
                com.huawei.hms.framework.common.Logger.m109878i("GeoipCountry", "async request to query geoip.countrycode");
                this.f103101c.m109940b().m110041a(c27388c, null, "geoip.countrycode", c27371cM109942c, -1);
            }
        }
        return str;
    }

    public C27378b(Context context, C27369a c27369a, GrsBaseInfo grsBaseInfo) {
        this.f103099a = context;
        this.f103100b = grsBaseInfo;
        this.f103101c = c27369a;
    }
}
