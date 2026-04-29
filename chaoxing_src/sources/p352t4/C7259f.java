package p352t4;

import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import anet.channel.util.HttpConstant;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7259f {
    /* renamed from: b */
    public static List<Cookie> m24371b(@NonNull HttpUrl url) {
        ArrayList arrayList = new ArrayList();
        String strM24370a = m24370a(url.toString());
        if (strM24370a != null) {
            for (String str : strM24370a.split(C6273f.f19308b)) {
                Cookie cookie = Cookie.parse(url, str);
                if (cookie != null) {
                    arrayList.add(cookie);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m24370a(@NonNull String url) {
        return CookieManager.getInstance().getCookie(url);
    }

    /* renamed from: c */
    public static void m24372c(@NonNull String url, @NonNull List<String> cookies) {
        CookieManager.getInstance().setAcceptCookie(true);
        for (String str : cookies) {
            if (str != null) {
                CookieManager.getInstance().setCookie(url, str);
            }
        }
        CookieManager.getInstance().flush();
    }

    /* renamed from: d */
    public static void m24373d(@NonNull URLConnection urlConnection) {
        List<String> list;
        Map<String, List<String>> headerFields = urlConnection.getHeaderFields();
        if (headerFields != null) {
            list = headerFields.get(HttpConstant.SET_COOKIE);
        } else {
            list = null;
        }
        if (list != null) {
            m24372c(urlConnection.getURL().toString(), list);
        }
    }

    /* renamed from: e */
    public static void m24374e(@NonNull HttpUrl url, @NonNull List<Cookie> cookies) {
        CookieManager.getInstance().setAcceptCookie(true);
        for (Cookie cookie : cookies) {
            if (cookie != null) {
                CookieManager.getInstance().setCookie(url.toString(), cookie.toString());
            }
        }
        CookieManager.getInstance().flush();
    }
}
