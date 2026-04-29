package p678j9;

import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import anet.channel.util.HttpConstant;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35094e {
    /* renamed from: b */
    public static List<Cookie> m139215b(@NonNull HttpUrl httpUrl) {
        ArrayList arrayList = new ArrayList();
        String strM139214a = m139214a(httpUrl.toString());
        if (strM139214a != null) {
            for (String str : strM139214a.split(";")) {
                Cookie cookie = Cookie.parse(httpUrl, str);
                if (cookie != null) {
                    arrayList.add(cookie);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m139214a(@NonNull String str) {
        return CookieManager.getInstance().getCookie(str);
    }

    /* renamed from: c */
    public static void m139216c(@NonNull String str, @NonNull List<String> list) {
        CookieManager.getInstance().setAcceptCookie(true);
        for (String str2 : list) {
            if (str2 != null) {
                CookieManager.getInstance().setCookie(str, str2);
            }
        }
        CookieManager.getInstance().flush();
    }

    /* renamed from: d */
    public static void m139217d(@NonNull URLConnection uRLConnection) {
        List<String> list;
        Map<String, List<String>> headerFields = uRLConnection.getHeaderFields();
        if (headerFields != null) {
            list = headerFields.get(HttpConstant.SET_COOKIE);
        } else {
            list = null;
        }
        if (list != null) {
            m139216c(uRLConnection.getURL().toString(), list);
        }
    }

    /* renamed from: e */
    public static void m139218e(@NonNull HttpUrl httpUrl, @NonNull List<Cookie> list) {
        CookieManager.getInstance().setAcceptCookie(true);
        for (Cookie cookie : list) {
            if (cookie != null) {
                CookieManager.getInstance().setCookie(httpUrl.toString(), cookie.toString());
            }
        }
        CookieManager.getInstance().flush();
    }
}
