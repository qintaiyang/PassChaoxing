package cn.fly.verify;

import android.text.TextUtils;
import anet.channel.entity.ConnType;
import cn.fly.FlySDK;
import cn.fly.tools.network.NetCommunicator;

/* renamed from: cn.fly.verify.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3593r {
    /* renamed from: a */
    public static String m8937a(int i11, C3596u c3596u) {
        String strM8938a;
        String str;
        String str2 = "api";
        if (i11 == 1) {
            strM8938a = m8938a("http://api-auth.zztfly.com");
            str = "api/initSec";
        } else if (i11 == 2) {
            strM8938a = m8938a("http://conf-auth.zztfly.com");
            str = "api/usedMobile";
            str2 = "conf";
        } else if (i11 == 3) {
            strM8938a = m8938a("http://cdn-api-auth.zztfly.com");
            str = "api/initSecCdn/1/";
            str2 = ConnType.PK_CDN;
        } else if (i11 == 4) {
            strM8938a = m8938a("http://log-auth.zztfly.com");
            str = "api/log";
            str2 = "log";
        } else {
            if (i11 != 5) {
                return null;
            }
            strM8938a = m8938a("http://api-auth.zztfly.com");
            str = "api/pv";
        }
        return m8939a(strM8938a, str, str2, false, c3596u);
    }

    /* renamed from: a */
    private static String m8938a(String str) {
        if (TextUtils.isEmpty(str) || str.endsWith("/")) {
            return str;
        }
        return str + "/";
    }

    /* renamed from: a */
    private static String m8939a(String str, String str2, String str3, boolean z11, C3596u c3596u) {
        String strM8938a;
        String strDynamicModifyUrl;
        if (c3596u != null) {
            try {
                c3596u.m9010a((String) null, (String) null, "bsdm_start", str3);
            } catch (Throwable th2) {
                C3634v.m9148a(th2);
                strM8938a = null;
            }
        }
        strM8938a = FlySDK.syncGetBSDM("FLYVERIFY", str3, str, z11);
        if (c3596u != null) {
            c3596u.m9010a((String) null, (String) null, "bsdm_end", str3);
        }
        if (TextUtils.isEmpty(strM8938a)) {
            strM8938a = str;
        } else if (!strM8938a.startsWith("http://")) {
            strM8938a = m8938a("http://" + strM8938a);
        }
        try {
            strDynamicModifyUrl = NetCommunicator.dynamicModifyUrl(strM8938a + str2);
        } catch (Throwable th3) {
            C3634v.m9148a(th3);
            strDynamicModifyUrl = "https://" + str + str2;
        }
        if (c3596u != null) {
            c3596u.m9010a((String) null, (String) null, strDynamicModifyUrl.startsWith("https") ? "ck_is_https" : "ck_is_http", str3);
        }
        return strDynamicModifyUrl;
    }
}
