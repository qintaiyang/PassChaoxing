package p1078x9;

import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import anet.channel.util.HttpConstant;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: x9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41341a {
    /* renamed from: a */
    public static String m167338a(@NonNull String url) {
        if (url != null) {
            return CookieManager.getInstance().getCookie(url);
        }
        return null;
    }

    /* renamed from: b */
    public static void m167339b(@NonNull String url, @NonNull List<String> cookies) {
        CookieManager.getInstance().setAcceptCookie(true);
        for (String str : cookies) {
            if (str != null) {
                CookieManager.getInstance().setCookie(url, str);
            }
        }
        CookieManager.getInstance().flush();
    }

    /* renamed from: c */
    public static void m167340c(URLConnection urlConnection) {
        List<String> list;
        Map<String, List<String>> headerFields = urlConnection.getHeaderFields();
        if (headerFields != null) {
            list = headerFields.get(HttpConstant.SET_COOKIE);
        } else {
            list = null;
        }
        if (list != null) {
            m167339b(urlConnection.getURL().toString(), list);
        }
    }
}
