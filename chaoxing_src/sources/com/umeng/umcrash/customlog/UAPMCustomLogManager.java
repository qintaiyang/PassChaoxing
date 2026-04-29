package com.umeng.umcrash.customlog;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.umeng.umcrash.UMCrashUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UAPMCustomLogManager {
    private static final int MAX_CACHE_SIZE = 100;
    private static final int MAX_MSG_LENGTH = 2048;
    private static final int MAX_TAG_LENGTH = 64;
    private static final String TAG = "UAPMCustomLogManager";
    private static final JSONArray jsonObjects = new JSONArray();
    private static int sCacheSize = 100;

    private static void addCustomLogs(String str, String str2, int i11) {
        synchronized (UAPMCustomLogManager.class) {
            try {
                if (str.length() > 64) {
                    str = UMCrashUtils.splitByByte(str, 64);
                }
                if (str2.length() > 2048) {
                    str2 = UMCrashUtils.splitByByte(str2, 2048);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tag", str);
                jSONObject.put("msg", str2);
                jSONObject.put(NotifyType.LIGHTS, i11);
                jSONObject.put("t", System.currentTimeMillis());
                jSONObject.put("pid", Process.myPid());
                jSONObject.put("tid", Process.myTid());
                JSONArray jSONArray = jsonObjects;
                if (jSONArray.length() >= sCacheSize) {
                    jSONArray.remove(0);
                    jSONArray.put(jSONObject);
                } else {
                    jSONArray.put(jSONObject);
                }
            } finally {
            }
        }
    }

    public static String getCustomLogs() {
        String string;
        synchronized (UAPMCustomLogManager.class) {
            try {
                try {
                    string = jsonObjects.toString();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return "";
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return string;
    }

    public static void setCache(int i11) {
        if (i11 > 100) {
            Log.e(TAG, "size should be less than 100");
        }
        sCacheSize = Math.min(i11, 100);
    }

    private static boolean checkParams(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        Log.e(TAG, "tag or msg is empty");
        return false;
    }

    /* renamed from: d */
    public static void m127203d(String str, String str2) {
        if (checkParams(str, str2)) {
            Log.d(str, str2);
            addCustomLogs(str, str2, 1);
        }
    }

    /* renamed from: e */
    public static void m127204e(String str, String str2) {
        if (checkParams(str, str2)) {
            Log.e(str, str2);
            addCustomLogs(str, str2, 4);
        }
    }

    /* renamed from: i */
    public static void m127205i(String str, String str2) {
        if (checkParams(str, str2)) {
            Log.i(str, str2);
            addCustomLogs(str, str2, 2);
        }
    }

    /* renamed from: v */
    public static void m127206v(String str, String str2) {
        if (checkParams(str, str2)) {
            Log.v(str, str2);
            addCustomLogs(str, str2, 0);
        }
    }

    /* renamed from: w */
    public static void m127207w(String str, String str2) {
        if (checkParams(str, str2)) {
            Log.w(str, str2);
            addCustomLogs(str, str2, 3);
        }
    }
}
