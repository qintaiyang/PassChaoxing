package com.umeng.crash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import p693js.C35196j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30980j {
    /* renamed from: a */
    public static boolean m126539a(Context context, File file) {
        boolean z11;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String string = sharedPreferences.getString("k_upload", null);
            UCrash.m126512a().mo126526a("UCrash.Upload", "get upload cfg: ".concat(String.valueOf(string)));
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            boolean zM126553d = C30981k.m126553d(file.getPath());
            String str = CrashHianalyticsData.EVENT_ID_CRASH;
            if (!zM126553d && !C30981k.m126552c(file.getPath()) && !C30981k.m126549b(file.getPath())) {
                if (!C30981k.m126554e(file.getPath())) {
                    return false;
                }
                str = "custom";
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (jSONObjectOptJSONObject == null) {
                    return true;
                }
                if ("custom".equals(str)) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("ts", 0L);
                    int iOptInt = jSONObjectOptJSONObject.optInt(C35196j.f132967g, 0);
                    if (!m126537a(System.currentTimeMillis(), jOptLong)) {
                        iOptInt = 0;
                    }
                    return iOptInt < C30973c.m126519a().f119523p;
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("time");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() < 25) {
                    return true;
                }
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayOptJSONArray.length() - 1;
                while (length >= 0) {
                    long jOptLong2 = jSONArrayOptJSONArray.optLong(length, 0L);
                    z11 = false;
                    try {
                        JSONArray jSONArray2 = jSONArrayOptJSONArray;
                        if (jOptLong2 >= System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L)) {
                            jSONArray.put(jOptLong2);
                        }
                        length--;
                        jSONArrayOptJSONArray = jSONArray2;
                    } catch (Exception unused) {
                        return z11;
                    }
                }
                z11 = false;
                jSONObjectOptJSONObject.put("time", jSONArray);
                sharedPreferences.edit().putString("k_upload", jSONObject.toString()).apply();
                return jSONArray.length() < 25;
            } catch (Exception unused2) {
                return true;
            }
        } catch (Exception unused3) {
            return false;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    /* renamed from: b */
    public static void m126540b(Context context, File file) {
        JSONObject jSONObject;
        try {
            boolean zM126553d = C30981k.m126553d(file.getPath());
            String str = CrashHianalyticsData.EVENT_ID_CRASH;
            if (!zM126553d && !C30981k.m126552c(file.getPath()) && !C30981k.m126549b(file.getPath())) {
                if (!C30981k.m126554e(file.getPath())) {
                    return;
                } else {
                    str = "custom";
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String string = sharedPreferences.getString("k_upload", null);
            if (TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(string);
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            if ("custom".equals(str)) {
                long jOptLong = jSONObjectOptJSONObject.optLong("ts", 0L);
                int iOptInt = jSONObjectOptJSONObject.optInt(C35196j.f132967g, 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i11 = m126537a(jCurrentTimeMillis, jOptLong) ? 1 + iOptInt : 1;
                jSONObjectOptJSONObject.put("ts", jCurrentTimeMillis);
                jSONObjectOptJSONObject.put(C35196j.f132967g, i11);
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("time");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(System.currentTimeMillis());
                jSONObjectOptJSONObject.put("time", jSONArrayOptJSONArray);
            }
            jSONObject.put(str, jSONObjectOptJSONObject);
            sharedPreferences.edit().putString("k_upload", jSONObject.toString()).commit();
            UCrash.m126512a().mo126526a("UCrash.Upload", "save cfg: ".concat(String.valueOf(jSONObject)));
        } catch (Exception e11) {
            UCrash.m126512a().mo126527a("UCrash.Upload", "save cfg failed", e11);
        }
    }

    /* renamed from: a */
    public static boolean m126537a(long j11, long j12) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        calendar2.setTimeInMillis(j12);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    /* renamed from: a */
    public static String m126536a(Context context, String str) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String str2 = "k_ver";
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length > 1) {
                    str2 = "k_ver_" + strArrSplit[1];
                }
            }
            return sharedPreferences.getString(str2, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m126538a(Context context) {
        try {
            String string = context.getSharedPreferences("um_crash_cfg", 0).getString("k_generate", null);
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            JSONObject jSONObject = new JSONObject(string);
            long jOptLong = jSONObject.optLong("ts", 0L);
            int iOptInt = jSONObject.optInt(C35196j.f132967g, 0);
            if (!m126537a(System.currentTimeMillis(), jOptLong)) {
                iOptInt = 0;
            }
            return iOptInt < C30973c.m126519a().f119522o;
        } catch (Exception unused) {
            return true;
        }
    }
}
