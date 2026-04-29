package com.huawei.hms.framework.network.grs.p310f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p309e.C27369a;
import com.huawei.hms.framework.network.grs.p311g.C27378b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.f.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27376e {

    /* renamed from: a */
    private static final String f103089a = "e";

    /* renamed from: b */
    public static final Set<String> f103090b = Collections.unmodifiableSet(new a(16));

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.framework.network.grs.f.e$a */
    public class a extends HashSet<String> {
        public a(int i11) {
            super(i11);
            add("ser_country");
            add("reg_country");
            add("issue_country");
            add("geo_ip");
        }
    }

    /* renamed from: a */
    private static String m109978a(Context context, C27369a c27369a, String str, GrsBaseInfo grsBaseInfo, boolean z11) throws NumberFormatException {
        String serCountry = grsBaseInfo.getSerCountry();
        String regCountry = grsBaseInfo.getRegCountry();
        String issueCountry = grsBaseInfo.getIssueCountry();
        for (String str2 : str.split(">")) {
            if (f103090b.contains(str2.trim())) {
                if ("ser_country".equals(str2.trim()) && !TextUtils.isEmpty(serCountry) && !"UNKNOWN".equals(serCountry)) {
                    Logger.m109878i(f103089a, "current route_by is serCountry and routerCountry is: " + serCountry);
                    return serCountry;
                }
                if ("reg_country".equals(str2.trim()) && !TextUtils.isEmpty(regCountry) && !"UNKNOWN".equals(regCountry)) {
                    Logger.m109878i(f103089a, "current route_by is regCountry and routerCountry is: " + regCountry);
                    return regCountry;
                }
                if ("issue_country".equals(str2.trim()) && !TextUtils.isEmpty(issueCountry) && !"UNKNOWN".equals(issueCountry)) {
                    Logger.m109878i(f103089a, "current route_by is issueCountry and routerCountry is: " + issueCountry);
                    return issueCountry;
                }
                if ("geo_ip".equals(str2.trim())) {
                    String strM109987a = new C27378b(context, c27369a, grsBaseInfo).m109987a(z11);
                    Logger.m109878i(f103089a, "current route_by is geo_ip and routerCountry is: " + strM109987a);
                    return strM109987a;
                }
            }
        }
        return "";
    }

    /* renamed from: b */
    public static String m109979b(Context context, C27369a c27369a, String str, GrsBaseInfo grsBaseInfo, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            Logger.m109882w(f103089a, "routeBy must be not empty string or null.");
            return null;
        }
        if (!"no_route".equals(str) && !"unconditional".equals(str)) {
            return m109978a(context, c27369a, str, grsBaseInfo, z11);
        }
        Logger.m109880v(f103089a, "routeBy equals NO_ROUTE_POLICY");
        return "no_route_country";
    }
}
