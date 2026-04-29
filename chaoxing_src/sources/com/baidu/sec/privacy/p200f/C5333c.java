package com.baidu.sec.privacy.p200f;

import android.app.ActivityManager;
import android.content.Context;
import android.os.PowerManager;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5333c {

    /* renamed from: a */
    public static volatile boolean f15400a;

    /* renamed from: b */
    public static volatile boolean f15401b;

    /* renamed from: c */
    public static long f15402c;

    /* renamed from: d */
    public static boolean f15403d;

    /* renamed from: a */
    public static void m16870a(Throwable th2) {
    }

    /* renamed from: b */
    public static boolean m16873b(Context context) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        try {
            if (!C5335e.m16909a(context, new String[]{"android.permission.GET_TASKS"})) {
                return true;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager.getRunningTasks(1) == null || (runningTaskInfo = activityManager.getRunningTasks(1).get(0)) == null) {
                return false;
            }
            return context.getPackageName().equals(runningTaskInfo.topActivity.getPackageName());
        } catch (Throwable th2) {
            m16870a(th2);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m16872a(Context context) {
        String[] strArr;
        try {
            if (f15400a) {
                return f15401b;
            }
            if (context == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.importanceReasonCode == 0 && (strArr = runningAppProcessInfo.pkgList) != null && strArr.length != 0 && Arrays.asList(strArr).contains(context.getPackageName())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            m16870a(th2);
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m16874c(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isScreenOn();
        } catch (Throwable th2) {
            m16870a(th2);
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m16875d(Context context) {
        long jCurrentTimeMillis;
        boolean z11;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
        } catch (Throwable th2) {
            m16870a(th2);
        }
        if (jCurrentTimeMillis - f15402c < 1000) {
            return f15403d;
        }
        if (m16874c(context) && m16872a(context)) {
            z11 = true;
        } else {
            z11 = false;
        }
        f15403d = z11;
        f15402c = jCurrentTimeMillis;
        return f15403d;
    }

    /* renamed from: a */
    public static void m16871a(boolean z11) {
        f15400a = true;
        f15401b = z11;
    }
}
