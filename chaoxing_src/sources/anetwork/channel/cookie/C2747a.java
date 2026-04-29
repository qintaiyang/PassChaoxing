package anetwork.channel.cookie;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.webkit.CookieManager;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anetwork.channel.http.NetworkSdkSetting;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p796o.C38032b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.cookie.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2747a {

    /* renamed from: a */
    public static final String f2563a = "anet.CookieManager";

    /* renamed from: b */
    public static volatile boolean f2564b = false;

    /* renamed from: c */
    public static CookieManager f2565c = null;

    /* renamed from: d */
    public static boolean f2566d = true;

    /* renamed from: e */
    public static a f2567e;

    /* renamed from: f */
    public static SharedPreferences f2568f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.cookie.a$a */
    public static class a {

        /* renamed from: a */
        public String f2569a;

        /* renamed from: b */
        public String f2570b;

        /* renamed from: c */
        public String f2571c;

        /* renamed from: d */
        public String f2572d;

        /* renamed from: e */
        public long f2573e;

        /* renamed from: a */
        public void m2742a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cookieName", this.f2569a);
                jSONObject.put("cookieText", this.f2570b);
                jSONObject.put("setCookie", this.f2571c);
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f2573e = jCurrentTimeMillis;
                jSONObject.put("time", jCurrentTimeMillis);
                jSONObject.put("domain", this.f2572d);
                C2747a.f2568f.edit().putString("networksdk_cookie_monitor", jSONObject.toString()).apply();
            } catch (Exception e11) {
                ALog.m2653e(C2747a.f2563a, "cookie json save error.", null, e11, new Object[0]);
            }
        }

        public a(String str) {
            this.f2569a = str;
            String string = C2747a.f2568f.getString("networksdk_cookie_monitor", null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (!TextUtils.isEmpty(this.f2569a) && this.f2569a.equals(jSONObject.getString("cookieName"))) {
                        this.f2573e = jSONObject.getLong("time");
                        if (System.currentTimeMillis() - this.f2573e < 86400000) {
                            this.f2570b = jSONObject.getString("cookieText");
                            this.f2571c = jSONObject.getString("setCookie");
                            this.f2572d = jSONObject.getString("domain");
                        } else {
                            this.f2573e = 0L;
                            C2747a.f2568f.edit().remove("networksdk_cookie_monitor").apply();
                        }
                    }
                } catch (JSONException e11) {
                    ALog.m2653e(C2747a.f2563a, "cookie json parse error.", null, e11, new Object[0]);
                }
            }
        }
    }

    /* renamed from: c */
    public static void m2730c(String str) {
        ThreadPoolExecutorFactory.submitCookieMonitor(new RunnableC2749c(str));
    }

    /* renamed from: d */
    public static void m2731d(String str, String str2) {
        ThreadPoolExecutorFactory.submitCookieMonitor(new RunnableC2750d(str, str2));
    }

    /* renamed from: g */
    public static boolean m2734g() {
        if (!f2564b && NetworkSdkSetting.getContext() != null) {
            m2741n(NetworkSdkSetting.getContext());
        }
        return f2564b;
    }

    /* renamed from: h */
    public static void m2735h() {
        ThreadPoolExecutorFactory.submitCookieMonitor(new RunnableC2748b());
    }

    /* renamed from: i */
    public static String m2736i() {
        SharedPreferences sharedPreferences = f2568f;
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString("networksdk_target_cookie_name", null);
    }

    /* renamed from: j */
    public static synchronized String m2737j(String str) {
        String cookie = null;
        if (!C38032b.m156685l()) {
            return null;
        }
        if (!m2734g() || !f2566d) {
            return null;
        }
        try {
            cookie = f2565c.getCookie(str);
        } catch (Throwable th2) {
            ALog.m2653e(f2563a, "get cookie failed. url=" + str, null, th2, new Object[0]);
        }
        m2731d(str, cookie);
        return cookie;
    }

    /* renamed from: k */
    public static synchronized void m2738k(String str, String str2) {
        if (C38032b.m156685l()) {
            if (m2734g() && f2566d) {
                try {
                    f2565c.setCookie(str, str2);
                    f2565c.flush();
                } catch (Throwable th2) {
                    ALog.m2653e(f2563a, "set cookie failed.", null, th2, "url", str, "cookies", str2);
                }
            }
        }
    }

    /* renamed from: m */
    public static void m2740m(String str) {
        SharedPreferences sharedPreferences;
        if (str == null || (sharedPreferences = f2568f) == null) {
            return;
        }
        sharedPreferences.edit().putString("networksdk_target_cookie_name", str).apply();
    }

    /* renamed from: n */
    public static synchronized void m2741n(Context context) {
        if (C38032b.m156685l()) {
            if (f2564b) {
                return;
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                CookieManager cookieManager = CookieManager.getInstance();
                f2565c = cookieManager;
                cookieManager.setAcceptCookie(true);
                f2568f = PreferenceManager.getDefaultSharedPreferences(context);
                m2735h();
                ALog.m2654e(f2563a, "CookieManager setup.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th2) {
                f2566d = false;
                ALog.m2653e(f2563a, "Cookie Manager setup failed!!!", null, th2, new Object[0]);
            }
            f2564b = true;
        }
    }

    /* renamed from: l */
    public static void m2739l(String str, Map<String, List<String>> map) {
        if (C38032b.m156685l() && str != null && map != null) {
            try {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null && (key.equalsIgnoreCase(HttpConstant.SET_COOKIE) || key.equalsIgnoreCase(HttpConstant.SET_COOKIE2))) {
                        for (String str2 : entry.getValue()) {
                            m2738k(str, str2);
                            m2730c(str2);
                        }
                    }
                }
            } catch (Exception e11) {
                ALog.m2653e(f2563a, "set cookie failed", null, e11, "url", str, "\nheaders", map);
            }
        }
    }
}
