package cn.fly.verify;

import android.text.TextUtils;
import anet.channel.entity.ConnType;
import cn.fly.FlySDK;
import cn.fly.tools.network.NetCommunicator;

/* renamed from: cn.fly.verify.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3077r {
    /* renamed from: a */
    public static String m5646a(int i9, C3080u c3080u) {
        String strM5647a;
        String str;
        String str2 = "api";
        if (i9 == 1) {
            strM5647a = m5647a("http://api-auth.zztfly.com");
            str = "api/initSec";
        } else if (i9 == 2) {
            strM5647a = m5647a("http://conf-auth.zztfly.com");
            str = "api/usedMobile";
            str2 = "conf";
        } else if (i9 == 3) {
            strM5647a = m5647a("http://cdn-api-auth.zztfly.com");
            str = "api/initSecCdn/1/";
            str2 = ConnType.PK_CDN;
        } else if (i9 == 4) {
            strM5647a = m5647a("http://log-auth.zztfly.com");
            str = "api/log";
            str2 = "log";
        } else {
            if (i9 != 5) {
                return null;
            }
            strM5647a = m5647a("http://api-auth.zztfly.com");
            str = "api/pv";
        }
        return m5648a(strM5647a, str, str2, false, c3080u);
    }

    /* renamed from: a */
    private static String m5647a(String str) {
        if (TextUtils.isEmpty(str) || str.endsWith("/")) {
            return str;
        }
        return str + "/";
    }

    /* renamed from: a */
    private static String m5648a(String str, String str2, String str3, boolean z9, C3080u c3080u) {
        String strM5647a;
        String strDynamicModifyUrl;
        if (c3080u != null) {
            try {
                c3080u.m5719a((String) null, (String) null, "bsdm_start", str3);
            } catch (Throwable th) {
                C3118v.m5857a(th);
                strM5647a = null;
            }
        }
        strM5647a = FlySDK.syncGetBSDM("FLYVERIFY", str3, str, z9);
        if (c3080u != null) {
            c3080u.m5719a((String) null, (String) null, "bsdm_end", str3);
        }
        if (TextUtils.isEmpty(strM5647a)) {
            strM5647a = str;
        } else if (!strM5647a.startsWith("http://")) {
            strM5647a = m5647a("http://" + strM5647a);
        }
        try {
            strDynamicModifyUrl = NetCommunicator.dynamicModifyUrl(strM5647a + str2);
        } catch (Throwable th2) {
            C3118v.m5857a(th2);
            strDynamicModifyUrl = "https://" + str + str2;
        }
        if (c3080u != null) {
            c3080u.m5719a((String) null, (String) null, strDynamicModifyUrl.startsWith("https") ? "ck_is_https" : "ck_is_http", str3);
        }
        return strDynamicModifyUrl;
    }
}
