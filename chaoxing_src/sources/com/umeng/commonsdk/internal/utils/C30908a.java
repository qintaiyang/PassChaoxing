package com.umeng.commonsdk.internal.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.alibaba.android.arouter.utils.C3734b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C30963b;
import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.internal.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30908a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.internal.utils.a$a */
    public static class a {

        /* renamed from: a */
        public String f119082a;

        /* renamed from: b */
        public String f119083b;
    }

    /* renamed from: a */
    public static long m126026a(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            PackageInfo packageInfoM126494a = C30963b.m126493a().m126494a(context, str, 64);
            if (packageInfoM126494a != null) {
                return packageInfoM126494a.firstInstallTime;
            }
            return 0L;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
            ULog.m126172e("getAppFirstInstallTime" + th2.getMessage());
            return 0L;
        }
    }

    /* renamed from: b */
    public static void m126030b(Context context) {
    }

    /* renamed from: c */
    public static String m126033c(Context context, String str) {
        try {
            return context.getPackageManager().getInstallerPackageName(str);
        } catch (Exception e11) {
            UMCrashManager.reportCrash(context, e11);
            ULog.m126172e("getAppInstaller:" + e11.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    public static int m126035d(Context context, String str) {
        ApplicationInfo applicationInfo;
        if (context == null) {
            return 0;
        }
        try {
            PackageInfo packageInfoM126494a = C30963b.m126493a().m126494a(context, str, 64);
            if (packageInfoM126494a == null || (applicationInfo = packageInfoM126494a.applicationInfo) == null) {
                return 0;
            }
            return applicationInfo.uid;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
            ULog.m126172e("getAppUid:" + th2.getMessage());
            return 0;
        }
    }

    /* renamed from: e */
    public static DisplayMetrics m126037e(Context context) {
        if (context == null) {
            return null;
        }
        return context.getResources().getDisplayMetrics();
    }

    /* renamed from: g */
    public static ActivityManager.MemoryInfo m126040g(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* renamed from: h */
    public static String m126041h(Context context) {
        return null;
    }

    /* renamed from: i */
    public static String m126042i(Context context) {
        return null;
    }

    /* renamed from: b */
    public static long m126028b(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            PackageInfo packageInfoM126494a = C30963b.m126493a().m126494a(context, str, 64);
            if (packageInfoM126494a != null) {
                return packageInfoM126494a.lastUpdateTime;
            }
            return 0L;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
            ULog.m126172e("getAppLastUpdateTime:" + th2.getMessage());
            return 0L;
        }
    }

    /* renamed from: e */
    private static String m126038e(Context context, String str) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                return (String) applicationInfo.loadLabel(context.getPackageManager());
            }
            return null;
        } catch (Exception e11) {
            ULog.m126172e("getLabel:" + e11.getMessage());
            return null;
        }
    }

    /* renamed from: f */
    public static List<a> m126039f(Context context) {
        String[] list;
        if (context == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(Environment.getExternalStorageDirectory() + "/Android/data/");
            if (file.isDirectory() && (list = file.list()) != null && list.length > 0) {
                for (String str : list) {
                    if (str != null && !str.startsWith(C3734b.f7400h)) {
                        a aVar = new a();
                        aVar.f119082a = str;
                        aVar.f119083b = m126038e(context, str);
                        arrayList.add(aVar);
                    }
                }
            }
            return arrayList;
        } catch (Exception e11) {
            ULog.m126172e("getAppList:" + e11.getMessage());
            return arrayList;
        }
    }

    /* renamed from: c */
    public static int m126031c(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: a */
    public static boolean m126027a() {
        return C30915h.m126056a();
    }

    /* renamed from: a */
    public static float m126025a(Context context) {
        if (context == null) {
            return 0.0f;
        }
        Configuration configuration = new Configuration();
        try {
            configuration.updateFrom(context.getResources().getConfiguration());
            return configuration.fontScale;
        } catch (Exception e11) {
            ULog.m126172e("getFontSize:" + e11.getMessage());
            return 0.0f;
        }
    }

    /* renamed from: b */
    public static String m126029b() {
        return new SimpleDateFormat().format(new Date());
    }

    /* renamed from: d */
    public static int m126034d(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    /* renamed from: c */
    public static long m126032c() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    /* renamed from: d */
    public static String m126036d() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            String string = declaredMethod.invoke(null, "net.hostname").toString();
            return (string == null || string.equalsIgnoreCase("")) ? string : HelperUtils.getUmengMD5(string);
        } catch (Exception e11) {
            ULog.m126172e("getHostName:" + e11.getMessage());
            return null;
        }
    }
}
