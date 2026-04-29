package com.umeng.socialize.utils;

import android.os.Bundle;
import android.util.Log;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SLog {
    private static boolean DEBUG = true;

    /* renamed from: E */
    private static final int f120883E = 0;

    /* renamed from: I */
    private static final int f120884I = 2;
    private static final String PRIVATE = "priviteSocial";
    private static final String TAG = "Social";

    public static void error(Throwable th2) {
        if (UMConfigure.umDebugLog != null) {
            StackTraceElement[] stackTrace = th2.getStackTrace();
            int i11 = 2;
            String[] strArr = new String[stackTrace.length + 2];
            strArr[0] = "错误信息如下:";
            strArr[1] = "错误类型:" + th2.getMessage();
            for (StackTraceElement stackTraceElement : stackTrace) {
                strArr[i11] = "        at\t " + stackTraceElement.toString();
                i11++;
            }
            UMLog uMLog = UMConfigure.umDebugLog;
            UMLog.mutlInfo(TAG, 0, strArr);
        }
    }

    /* renamed from: AQ */
    public static void m127186AQ(String str, String str2) {
        UMLog uMLog = UMConfigure.umDebugLog;
        UMLog.m125947aq(TAG, 0, str, str2);
    }

    public static void BUNDLE(Bundle bundle) {
        if (UMConfigure.umDebugLog != null) {
            UMLog.bundle(TAG, 2, bundle);
        }
    }

    /* renamed from: E */
    public static void m127187E(String str) {
        if (UMConfigure.umDebugLog != null) {
            String[] strArrSplit = str.split("\n");
            UMLog uMLog = UMConfigure.umDebugLog;
            UMLog.mutlInfo(TAG, 0, strArrSplit);
        }
    }

    /* renamed from: I */
    public static void m127188I(String str) {
        if (UMConfigure.umDebugLog != null) {
            String[] strArrSplit = str.split("\n");
            UMLog uMLog = UMConfigure.umDebugLog;
            UMLog.mutlInfo(TAG, 2, strArrSplit);
        }
    }

    public static void JARRY(JSONArray jSONArray) {
        if (UMConfigure.umDebugLog != null) {
            UMLog.jsonArry(TAG, jSONArray);
        }
    }

    public static void JSON(JSONObject jSONObject) {
        if (UMConfigure.umDebugLog != null) {
            UMLog.jsonObject(TAG, jSONObject);
        }
    }

    /* renamed from: TE */
    public static void m127189TE(String str, String str2) {
        if (UMConfigure.umDebugLog != null) {
            String[] strArrSplit = str2.split("\n");
            UMLog uMLog = UMConfigure.umDebugLog;
            UMLog.mutlInfo("Social_" + str, 0, strArrSplit);
        }
    }

    /* renamed from: TI */
    public static void m127190TI(String str, String str2) {
        if (UMConfigure.umDebugLog != null) {
            String[] strArrSplit = str2.split("\n");
            UMLog uMLog = UMConfigure.umDebugLog;
            UMLog.mutlInfo("Social_" + str, 2, strArrSplit);
        }
    }

    public static void debug(String str) {
        if (UMConfigure.umDebugLog == null || !DEBUG) {
            return;
        }
        UMLog.mutlInfo(PRIVATE, 2, "[private log]  " + str);
    }

    public static boolean isDebug() {
        if (UMConfigure.umDebugLog != null) {
            return UMConfigure.isDebugLog();
        }
        return false;
    }

    public static void mutlE(String... strArr) {
        UMLog uMLog = UMConfigure.umDebugLog;
        UMLog.mutlInfo(TAG, 0, strArr);
    }

    public static void mutlI(String... strArr) {
        if (UMConfigure.umDebugLog != null) {
            UMLog.mutlInfo(TAG, 2, strArr);
        }
    }

    public static void runtimePrint(String str) {
        UMRTLog.m125952e(PRIVATE, str);
    }

    public static void selfLog(String str) {
        Log.e(PRIVATE, str);
    }

    public static void welcome() {
        if (UMConfigure.isDebugLog()) {
            Log.e(PRIVATE, "欢迎使用友盟社会化分享业务!");
        }
    }

    public static void error(String str, Throwable th2) {
        if (UMConfigure.umDebugLog == null || th2 == null) {
            return;
        }
        StackTraceElement[] stackTrace = th2.getStackTrace();
        int i11 = 2;
        String[] strArr = new String[stackTrace.length + 2];
        strArr[0] = str;
        strArr[1] = "错误类型:" + th2.getMessage();
        for (StackTraceElement stackTraceElement : stackTrace) {
            strArr[i11] = "        at\t " + stackTraceElement.toString();
            i11++;
        }
        UMLog uMLog = UMConfigure.umDebugLog;
        UMLog.mutlInfo(TAG, 0, strArr);
    }
}
