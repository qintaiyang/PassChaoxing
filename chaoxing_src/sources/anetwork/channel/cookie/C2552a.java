package anetwork.channel.cookie;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.webkit.CookieManager;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anetwork.channel.http.NetworkSdkSetting;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p291o.C6301b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.cookie.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2552a {

    /* renamed from: a */
    public static final String f1833a = "anet.CookieManager";

    /* renamed from: b */
    public static volatile boolean f1834b = false;

    /* renamed from: c */
    public static CookieManager f1835c = null;

    /* renamed from: d */
    public static boolean f1836d = true;

    /* renamed from: e */
    public static a f1837e;

    /* renamed from: f */
    public static SharedPreferences f1838f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.cookie.a$a */
    public static class a {

        /* renamed from: a */
        public String f1839a;

        /* renamed from: b */
        public String f1840b;

        /* renamed from: c */
        public String f1841c;

        /* renamed from: d */
        public String f1842d;

        /* renamed from: e */
        public long f1843e;

        /* renamed from: a */
        public void m1806a() throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cookieName", this.f1839a);
                jSONObject.put("cookieText", this.f1840b);
                jSONObject.put("setCookie", this.f1841c);
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f1843e = jCurrentTimeMillis;
                jSONObject.put("time", jCurrentTimeMillis);
                jSONObject.put(DispatchConstants.DOMAIN, this.f1842d);
                C2552a.f1838f.edit().putString("networksdk_cookie_monitor", jSONObject.toString()).apply();
            } catch (Exception e10) {
                ALog.m1717e(C2552a.f1833a, "cookie json save error.", null, e10, new Object[0]);
            }
        }

        public a(String str) {
            this.f1839a = str;
            String string = C2552a.f1838f.getString("networksdk_cookie_monitor", null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (!TextUtils.isEmpty(this.f1839a) && this.f1839a.equals(jSONObject.getString("cookieName"))) {
                        this.f1843e = jSONObject.getLong("time");
                        if (System.currentTimeMillis() - this.f1843e < 86400000) {
                            this.f1840b = jSONObject.getString("cookieText");
                            this.f1841c = jSONObject.getString("setCookie");
                            this.f1842d = jSONObject.getString(DispatchConstants.DOMAIN);
                        } else {
                            this.f1843e = 0L;
                            C2552a.f1838f.edit().remove("networksdk_cookie_monitor").apply();
                        }
                    }
                } catch (JSONException e10) {
                    ALog.m1717e(C2552a.f1833a, "cookie json parse error.", null, e10, new Object[0]);
                }
            }
        }
    }

    /* renamed from: c */
    public static void m1794c(String str) {
        ThreadPoolExecutorFactory.submitCookieMonitor(new RunnableC2554c(str));
    }

    /* renamed from: d */
    public static void m1795d(String str, String str2) {
        ThreadPoolExecutorFactory.submitCookieMonitor(new RunnableC2555d(str, str2));
    }

    /* renamed from: g */
    public static boolean m1798g() {
        if (!f1834b && NetworkSdkSetting.getContext() != null) {
            m1805n(NetworkSdkSetting.getContext());
        }
        return f1834b;
    }

    /* renamed from: h */
    public static void m1799h() {
        ThreadPoolExecutorFactory.submitCookieMonitor(new RunnableC2553b());
    }

    /* renamed from: i */
    public static String m1800i() {
        SharedPreferences sharedPreferences = f1838f;
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString("networksdk_target_cookie_name", null);
    }

    /* renamed from: j */
    public static synchronized String m1801j(String str) {
        String cookie = null;
        if (!C6301b.m21036l()) {
            return null;
        }
        if (!m1798g() || !f1836d) {
            return null;
        }
        try {
            cookie = f1835c.getCookie(str);
        } catch (Throwable th) {
            ALog.m1717e(f1833a, "get cookie failed. url=" + str, null, th, new Object[0]);
        }
        m1795d(str, cookie);
        return cookie;
    }

    /* renamed from: k */
    public static synchronized void m1802k(String str, String str2) {
        if (C6301b.m21036l()) {
            if (m1798g() && f1836d) {
                try {
                    f1835c.setCookie(str, str2);
                    f1835c.flush();
                } catch (Throwable th) {
                    ALog.m1717e(f1833a, "set cookie failed.", null, th, "url", str, "cookies", str2);
                }
            }
        }
    }

    /* renamed from: m */
    public static void m1804m(String str) {
        SharedPreferences sharedPreferences;
        if (str == null || (sharedPreferences = f1838f) == null) {
            return;
        }
        sharedPreferences.edit().putString("networksdk_target_cookie_name", str).apply();
    }

    /* renamed from: n */
    public static synchronized void m1805n(Context context) {
        if (C6301b.m21036l()) {
            if (f1834b) {
                return;
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                CookieManager cookieManager = CookieManager.getInstance();
                f1835c = cookieManager;
                cookieManager.setAcceptCookie(true);
                f1838f = PreferenceManager.getDefaultSharedPreferences(context);
                m1799h();
                ALog.m1718e(f1833a, "CookieManager setup.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                f1836d = false;
                ALog.m1717e(f1833a, "Cookie Manager setup failed!!!", null, th, new Object[0]);
            }
            f1834b = true;
        }
    }

    /* renamed from: l */
    public static void m1803l(String str, Map<String, List<String>> map) {
        if (C6301b.m21036l() && str != null && map != null) {
            try {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null && (key.equalsIgnoreCase(HttpConstant.SET_COOKIE) || key.equalsIgnoreCase(HttpConstant.SET_COOKIE2))) {
                        for (String str2 : entry.getValue()) {
                            m1802k(str, str2);
                            m1794c(str2);
                        }
                    }
                }
            } catch (Exception e10) {
                ALog.m1717e(f1833a, "set cookie failed", null, e10, "url", str, "\nheaders", map);
            }
        }
    }
}
