package anet.channel.strategy.dispatch;

import android.content.Context;
import anet.channel.util.ALog;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class AmdcRuntimeInfo {
    private static final String TAG = "awcn.AmdcRuntimeInfo";
    private static volatile int amdcLimitLevel = 0;
    private static volatile long amdcLimitTime = 0;
    public static volatile String appChannel = null;
    public static volatile String appName = null;
    public static volatile String appVersion = null;
    private static volatile Context context = null;
    private static volatile boolean forceHttps = false;
    private static IAmdcSign iSign = null;
    public static volatile double latitude = 0.0d;
    public static volatile double longitude = 0.0d;
    private static Map<String, String> params = null;
    private static volatile boolean timeoutRetryEnable = true;

    public static int getAmdcLimitLevel() {
        if (amdcLimitLevel > 0 && System.currentTimeMillis() - amdcLimitTime > 0) {
            amdcLimitTime = 0L;
            amdcLimitLevel = 0;
        }
        return amdcLimitLevel;
    }

    public static Context getContext() {
        return context;
    }

    public static synchronized Map<String, String> getParams() {
        if (params == null) {
            return Collections.EMPTY_MAP;
        }
        return new HashMap(params);
    }

    public static IAmdcSign getSign() {
        return iSign;
    }

    public static boolean isForceHttps() {
        return forceHttps;
    }

    public static boolean isTimeoutRetryEnable() {
        return timeoutRetryEnable;
    }

    public static void setAppInfo(String str, String str2, String str3) {
        appName = str;
        appVersion = str2;
        appChannel = str3;
    }

    public static void setContext(Context context2) {
        context = context2;
    }

    public static void setForceHttps(boolean z11) {
        forceHttps = z11;
    }

    public static synchronized void setParam(String str, String str2) {
        try {
            if (params == null) {
                params = new HashMap();
            }
            params.put(str, str2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void setSign(IAmdcSign iAmdcSign) {
        iSign = iAmdcSign;
    }

    public static void setTimeoutRetryEnable(boolean z11) {
        timeoutRetryEnable = z11;
    }

    public static void updateLocation(double d11, double d12) {
        latitude = d11;
        longitude = d12;
    }

    public static void updateAmdcLimit(int i11, int i12) {
        ALog.m2655i(TAG, "set amdc limit", null, "level", Integer.valueOf(i11), "time", Integer.valueOf(i12));
        if (i11 >= 0 && i11 <= 3) {
            amdcLimitLevel = i11;
            amdcLimitTime = System.currentTimeMillis() + (i12 * 1000);
        }
    }
}
