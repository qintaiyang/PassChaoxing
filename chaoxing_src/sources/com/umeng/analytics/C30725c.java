package com.umeng.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.C30754ax;
import com.umeng.analytics.pro.C30836f;
import com.umeng.common.C30874b;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.MLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import org.json.JSONTokener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30725c {

    /* renamed from: a */
    private static final int f117683a = 20;

    /* renamed from: b */
    private static final String f117684b = "umeng_pcp";

    /* renamed from: c */
    private static final String f117685c = "mob";

    /* renamed from: d */
    private static final String f117686d = "em";

    /* renamed from: e */
    private static final String f117687e = "cp";

    /* renamed from: f */
    private static final String f117688f = "pk";

    /* renamed from: g */
    private static final String f117689g = "pv";

    /* renamed from: h */
    private static String[] f117690h = new String[2];

    /* renamed from: i */
    private static Object f117691i = new Object();

    /* renamed from: j */
    private static Map<String, Object> f117692j = new HashMap();

    /* renamed from: a */
    public static void m125064a(Context context, String str, String str2) {
        String[] strArr = f117690h;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            C30874b.m125900a(context).m125907a(str, str2);
        }
    }

    /* renamed from: b */
    public static void m125070b(Context context) {
        String[] strArr = f117690h;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            C30874b.m125900a(context).m125909b();
        }
    }

    /* renamed from: c */
    public static Map<String, Object> m125072c(Context context) throws JSONException {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f117684b, 0);
        String string = sharedPreferences.getString("cp", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            String str = new String(C30754ax.m125201a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
            if (str.length() <= 0) {
                return null;
            }
            HashMap map = new HashMap();
            try {
                JSONArray jSONArray = (JSONArray) new JSONTokener(str).nextValue();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    map.put(jSONObject.getString("pk"), jSONObject.get("pv"));
                }
                sharedPreferences.edit().putString("cp", "").apply();
                return map;
            } catch (Throwable unused) {
                return map;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public static String[] m125068a(Context context) {
        String[] strArrM125908a;
        if (!TextUtils.isEmpty(f117690h[0]) && !TextUtils.isEmpty(f117690h[1])) {
            return f117690h;
        }
        if (context == null || (strArrM125908a = C30874b.m125900a(context).m125908a()) == null) {
            return null;
        }
        String[] strArr = f117690h;
        strArr[0] = strArrM125908a[0];
        strArr[1] = strArrM125908a[1];
        return strArr;
    }

    /* renamed from: b */
    public static void m125071b(String str) {
        String strEncodeToString;
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(f117684b, 0);
                byte[] bArrM125201a = C30754ax.m125201a(str.getBytes(), UMConfigure.sAppkey.getBytes());
                if (bArrM125201a.length == 0) {
                    strEncodeToString = C30836f.f118324Q;
                } else {
                    strEncodeToString = Base64.encodeToString(bArrM125201a, 0);
                }
                sharedPreferences.edit().putString("em", strEncodeToString).apply();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m125066a(String str) {
        String strEncodeToString;
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(f117684b, 0);
                byte[] bArrM125201a = C30754ax.m125201a(str.getBytes(), UMConfigure.sAppkey.getBytes());
                if (bArrM125201a.length == 0) {
                    strEncodeToString = C30836f.f118324Q;
                } else {
                    strEncodeToString = Base64.encodeToString(bArrM125201a, 0);
                }
                sharedPreferences.edit().putString(f117685c, strEncodeToString).apply();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static String m125069b() {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(f117684b, 0);
                String string = sharedPreferences.getString("em", "");
                if (C30836f.f118324Q.equals(string)) {
                    sharedPreferences.edit().putString("em", "").apply();
                    return "";
                }
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                sharedPreferences.edit().putString("em", "").apply();
                return new String(C30754ax.m125201a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m125063a() {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(f117684b, 0);
                String string = sharedPreferences.getString(f117685c, "");
                if (C30836f.f118324Q.equals(string)) {
                    sharedPreferences.edit().putString(f117685c, "").apply();
                    return "";
                }
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                sharedPreferences.edit().putString(f117685c, "").apply();
                return new String(C30754ax.m125201a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m125065a(Context context, Map<String, Object> map) {
        if (map != null) {
            JSONStringer jSONStringer = new JSONStringer();
            try {
                synchronized (f117691i) {
                    try {
                        jSONStringer.array();
                        for (String str : map.keySet()) {
                            jSONStringer.object();
                            jSONStringer.key("pk");
                            jSONStringer.value((Object) str);
                            jSONStringer.key("pv");
                            jSONStringer.value(map.get(str));
                            jSONStringer.endObject();
                        }
                        jSONStringer.endArray();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences(f117684b, 0);
                sharedPreferences.edit().putString("cp", Base64.encodeToString(C30754ax.m125201a(jSONStringer.toString().getBytes(), UMConfigure.sAppkey.getBytes()), 0)).apply();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m125067a(String str, Object obj) {
        synchronized (f117691i) {
            try {
                if (f117692j.containsKey(str)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "更新账号自定义KV: key=" + str + "; val=" + obj);
                    f117692j.put(str, obj);
                    m125065a(UMGlobalContext.getAppContext(), f117692j);
                } else {
                    if (f117692j.size() >= 20) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "设置账号自定义KV: 已经设置20个KV键值对，忽略设置请求。");
                        MLog.m126142e("userProfile: Only 20 user-defined key-value pairs can be configured, please check!");
                        return;
                    }
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "设置账号自定义KV: key=" + str + "; val=" + obj);
                    f117692j.put(str, obj);
                    m125065a(UMGlobalContext.getAppContext(), f117692j);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
