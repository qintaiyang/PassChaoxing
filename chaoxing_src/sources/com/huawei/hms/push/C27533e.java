package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.huawei.hms.support.log.HMSLog;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27533e {
    /* renamed from: a */
    public static String m110737a(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 128)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m112536i("PushSelfShowLog", "get the app name of package:" + str + " failed.");
            return null;
        }
    }

    /* renamed from: b */
    public static Intent m110739b(Context context, String str) {
        try {
            return context.getPackageManager().getLaunchIntentForPackage(str);
        } catch (Exception unused) {
            HMSLog.m112537w("PushSelfShowLog", str + " not have launch activity");
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m110742c(Context context, String str) {
        if (context != null && str != null && !"".equals(str)) {
            try {
                if (context.getPackageManager().getApplicationInfo(str, 8192) == null) {
                    return false;
                }
                HMSLog.m112531d("PushSelfShowLog", str + " is installed");
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m110743d() {
        return true;
    }

    /* renamed from: b */
    private static boolean m110740b() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: c */
    public static boolean m110741c() {
        return Build.VERSION.SDK_INT >= 33;
    }

    /* renamed from: a */
    public static Boolean m110736a(Context context, String str, Intent intent) {
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                int size = listQueryIntentActivities.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (listQueryIntentActivities.get(i11).activityInfo != null && str.equals(listQueryIntentActivities.get(i11).activityInfo.applicationInfo.packageName)) {
                        return Boolean.TRUE;
                    }
                }
            }
        } catch (Exception e11) {
            HMSLog.m112535e("PushSelfShowLog", e11.toString(), e11);
        }
        return Boolean.FALSE;
    }

    /* renamed from: a */
    public static int m110735a() {
        return m110740b() ? 67108864 : 134217728;
    }

    /* renamed from: a */
    public static boolean m110738a(Context context) {
        return "com.huawei.hwid".equals(context.getPackageName());
    }
}
