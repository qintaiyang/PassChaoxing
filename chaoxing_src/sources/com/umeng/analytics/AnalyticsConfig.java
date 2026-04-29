package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30842l;
import com.umeng.common.C30874b;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AnalyticsConfig {
    public static boolean CATCH_EXCEPTION = false;
    public static boolean CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    public static boolean CLEAR_EKV_BL = false;
    public static boolean CLEAR_EKV_WL = false;
    public static final String DEBUG_KEY = "debugkey";
    public static final String DEBUG_MODE_PERIOD = "sendaging";
    public static String GPU_RENDERER = "";
    public static String GPU_VENDER = "";
    public static final String RTD_PERIOD = "period";
    public static final String RTD_START_TIME = "startTime";

    /* renamed from: a */
    static double[] f117629a = null;

    /* renamed from: b */
    private static String f117630b = null;

    /* renamed from: c */
    private static String f117631c = null;

    /* renamed from: d */
    private static String f117632d = null;

    /* renamed from: e */
    private static int f117633e = 0;
    public static boolean enable = true;
    public static long kContinueSessionMillis = 30000;
    public static String mWrapperType;
    public static String mWrapperVersion;
    public static final String RTD_SP_FILE = C30761bd.m125244b().m125247b(C30761bd.f117857A);

    /* renamed from: f */
    private static Object f117634f = new Object();

    /* renamed from: g */
    private static boolean f117635g = false;

    /* renamed from: h */
    private static String f117636h = "";

    /* renamed from: a */
    public static void m125001a(String str) {
        f117631c = str;
    }

    /* renamed from: a */
    public static void m125000a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.m125946aq(C30842l.f118495A, 0, "\\|");
        } else {
            f117632d = str;
            C30874b.m125900a(context).m125906a(f117632d);
        }
    }

    public static String getGameSdkVersion(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.analytics.game.GameSdkVersion");
            return (String) cls.getDeclaredField("SDK_VERSION").get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static double[] getLocation() {
        return f117629a;
    }

    public static String getRealTimeDebugKey() {
        String str;
        synchronized (f117634f) {
            str = f117636h;
        }
        return str;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f117632d)) {
            f117632d = C30874b.m125900a(context).m125910c();
        }
        return f117632d;
    }

    public static int getVerticalType(Context context) {
        if (f117633e == 0) {
            f117633e = C30874b.m125900a(context).m125911d();
        }
        return f117633e;
    }

    public static boolean isRealTimeDebugMode() {
        boolean z11;
        synchronized (f117634f) {
            z11 = f117635g;
        }
        return z11;
    }

    public static void turnOffRealTimeDebug() {
        synchronized (f117634f) {
            f117635g = false;
            f117636h = "";
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        synchronized (f117634f) {
            try {
                f117635g = true;
                if (map != null && map.containsKey("debugkey")) {
                    f117636h = map.get("debugkey");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String getAppkey(Context context) {
        return UMUtils.getAppkey(context);
    }

    public static String getChannel(Context context) {
        return UMUtils.getChannel(context);
    }

    /* renamed from: a */
    public static void m124999a(Context context, int i11) {
        f117633e = i11;
        C30874b.m125900a(context).m125905a(f117633e);
    }
}
