package com.baidu.sec.privacy.p167f;

import android.app.ActivityManager;
import android.content.Context;
import android.os.PowerManager;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4807c {

    /* renamed from: a */
    public static volatile boolean f13673a;

    /* renamed from: b */
    public static volatile boolean f13674b;

    /* renamed from: c */
    public static long f13675c;

    /* renamed from: d */
    public static boolean f13676d;

    /* renamed from: a */
    public static void m13589a(Throwable th) {
    }

    /* renamed from: b */
    public static boolean m13592b(Context context) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        try {
            if (!C4809e.m13628a(context, new String[]{"android.permission.GET_TASKS"})) {
                return true;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager.getRunningTasks(1) == null || (runningTaskInfo = activityManager.getRunningTasks(1).get(0)) == null) {
                return false;
            }
            return context.getPackageName().equals(runningTaskInfo.topActivity.getPackageName());
        } catch (Throwable th) {
            m13589a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m13591a(Context context) {
        String[] strArr;
        try {
            if (f13673a) {
                return f13674b;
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
        } catch (Throwable th) {
            m13589a(th);
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m13593c(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isScreenOn();
        } catch (Throwable th) {
            m13589a(th);
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m13594d(Context context) {
        long jCurrentTimeMillis;
        boolean z9;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
        } catch (Throwable th) {
            m13589a(th);
        }
        if (jCurrentTimeMillis - f13675c < 1000) {
            return f13676d;
        }
        if (m13593c(context) && m13591a(context)) {
            z9 = true;
        } else {
            z9 = false;
        }
        f13676d = z9;
        f13675c = jCurrentTimeMillis;
        return f13676d;
    }

    /* renamed from: a */
    public static void m13590a(boolean z9) {
        f13673a = true;
        f13674b = z9;
    }
}
