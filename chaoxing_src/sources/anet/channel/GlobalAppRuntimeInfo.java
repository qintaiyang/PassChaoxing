package anet.channel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.fulltrace.C2642a;
import anet.channel.fulltrace.C2643b;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.util.ALog;
import anet.channel.util.Utils;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class GlobalAppRuntimeInfo {

    /* renamed from: a */
    private static Context f1940a;

    /* renamed from: e */
    private static String f1944e;

    /* renamed from: f */
    private static String f1945f;

    /* renamed from: g */
    private static String f1946g;

    /* renamed from: k */
    private static volatile long f1950k;

    /* renamed from: l */
    private static String f1951l;

    /* renamed from: b */
    private static ENV f1941b = ENV.ONLINE;

    /* renamed from: c */
    private static String f1942c = "";

    /* renamed from: d */
    private static String f1943d = "";

    /* renamed from: h */
    private static volatile boolean f1947h = true;

    /* renamed from: i */
    private static SharedPreferences f1948i = null;

    /* renamed from: j */
    private static volatile CopyOnWriteArrayList<String> f1949j = null;

    public static boolean isTargetProcess() {
        if (TextUtils.isEmpty(f1942c) || TextUtils.isEmpty(f1943d)) {
            return true;
        }
        return f1942c.equalsIgnoreCase(f1943d);
    }

    public static CopyOnWriteArrayList<String> getBucketInfo() {
        return f1949j;
    }

    public static Context getContext() {
        return f1940a;
    }

    public static String getCurrentProcess() {
        return f1943d;
    }

    public static ENV getEnv() {
        return f1941b;
    }

    @Deprecated
    public static long getInitTime() {
        return f1950k;
    }

    public static String getTtid() {
        return f1944e;
    }

    public static String getUserId() {
        return f1945f;
    }

    public static String getUtdid() {
        Context context;
        if (f1946g == null && (context = f1940a) != null) {
            f1946g = Utils.getDeviceId(context);
        }
        return f1946g;
    }

    public static boolean isAppBackground() {
        if (f1940a == null) {
            return true;
        }
        return f1947h;
    }

    public static void setBackground(boolean z11) {
        f1947h = z11;
    }

    public static void setContext(Context context) {
        f1940a = context;
        if (context != null) {
            if (TextUtils.isEmpty(f1943d)) {
                f1943d = Utils.getProcessName(context, Process.myPid());
            }
            if (TextUtils.isEmpty(f1942c)) {
                f1942c = Utils.getMainProcessName(context);
            }
            if (f1948i == null) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                f1948i = defaultSharedPreferences;
                f1945f = defaultSharedPreferences.getString("UserId", null);
            }
            ALog.m2654e("awcn.GlobalAppRuntimeInfo", "", null, "CurrentProcess", f1943d, "TargetProcess", f1942c);
        }
    }

    public static void setCurrentProcess(String str) {
        f1943d = str;
    }

    public static void setEnv(ENV env) {
        f1941b = env;
    }

    @Deprecated
    public static void setInitTime(long j11) {
        f1950k = j11;
    }

    public static void setTargetProcess(String str) {
        f1942c = str;
    }

    public static void setTtid(String str) {
        f1944e = str;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iIndexOf = str.indexOf("@");
            String strSubstring = null;
            String strSubstring2 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
            String strSubstring3 = str.substring(iIndexOf + 1);
            int iLastIndexOf = strSubstring3.lastIndexOf("_");
            if (iLastIndexOf != -1) {
                String strSubstring4 = strSubstring3.substring(0, iLastIndexOf);
                strSubstring = strSubstring3.substring(iLastIndexOf + 1);
                strSubstring3 = strSubstring4;
            }
            f1951l = strSubstring;
            AmdcRuntimeInfo.setAppInfo(strSubstring3, strSubstring, strSubstring2);
        } catch (Exception unused) {
        }
    }

    public static void setUserId(String str) {
        String str2 = f1945f;
        if (str2 == null || !str2.equals(str)) {
            f1945f = str;
            StrategyCenter.getInstance().forceRefreshStrategy(DispatchConstants.getAmdcServerDomain());
            SharedPreferences sharedPreferences = f1948i;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("UserId", str).apply();
            }
        }
    }

    public static void setUtdid(String str) {
        String str2 = f1946g;
        if (str2 == null || !str2.equals(str)) {
            f1946g = str;
        }
    }

    public static void addBucketInfo(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str.length() <= 32 && str2.length() <= 32) {
            synchronized (GlobalAppRuntimeInfo.class) {
                try {
                    if (f1949j == null) {
                        f1949j = new CopyOnWriteArrayList<>();
                    }
                    f1949j.add(str);
                    f1949j.add(str2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Deprecated
    public static int getStartType() {
        C2643b sceneInfo = C2642a.m2455a().getSceneInfo();
        if (sceneInfo != null) {
            return sceneInfo.f2122a;
        }
        return -1;
    }

    public static boolean isTargetProcess(String str) {
        if (TextUtils.isEmpty(f1942c) || TextUtils.isEmpty(str)) {
            return true;
        }
        return f1942c.equalsIgnoreCase(str);
    }
}
