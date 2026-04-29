package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.vivo.push.PushClientConstants;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32030g {

    /* renamed from: a */
    private static a f122860a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.g$a */
    public interface a {
        /* renamed from: a */
        Map<String, String> m129822a(Context context, String str);

        /* renamed from: a */
        boolean m129823a(Context context, String str);

        /* renamed from: b */
        boolean m129824b(Context context, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.g$b */
    public enum b {
        UNKNOWN(0),
        ALLOWED(1),
        NOT_ALLOWED(2);


        /* renamed from: a */
        private final int f122865a;

        /* renamed from: a */
        public int m129825a() {
            return this.f122865a;
        }

        b(int i11) {
            this.f122865a = i11;
        }
    }

    /* renamed from: a */
    public static String m129812a(Context context, String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (Exception unused) {
            packageInfo = null;
        }
        return packageInfo != null ? packageInfo.versionName : "1.0";
    }

    /* renamed from: b */
    public static boolean m129819b(Context context, String str) {
        a aVar = f122860a;
        return aVar != null && aVar.m129824b(context, str);
    }

    /* renamed from: c */
    public static boolean m129820c(Context context, String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* renamed from: b */
    public static String m129818b(Context context, String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                return packageManager.getApplicationLabel(applicationInfo).toString();
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return str;
    }

    /* renamed from: d */
    public static boolean m129821d(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "freeform_window_state", -1) >= 0) {
                return str.equals(Settings.Secure.getString(context.getContentResolver(), "freeform_package_name"));
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static int m129806a(Context context, String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (Exception unused) {
            packageInfo = null;
        }
        if (packageInfo != null) {
            return packageInfo.versionCode;
        }
        return 0;
    }

    /* renamed from: a */
    public static int m129805a(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        if (context == null) {
            return 0;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(PushClientConstants.COM_ANDROID_SYSTEMUI, 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return 0;
            }
            return bundle.getInt("SupportForPushVersionCode");
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    /* renamed from: b */
    public static int m129817b(Context context, String str) {
        ApplicationInfo applicationInfoM129807a = m129807a(context, str);
        if (applicationInfoM129807a == null) {
            return 0;
        }
        int i11 = applicationInfoM129807a.icon;
        return i11 == 0 ? applicationInfoM129807a.logo : i11;
    }

    @TargetApi(19)
    /* renamed from: a */
    public static b m129810a(Context context, String str, boolean z11) {
        ApplicationInfo applicationInfo;
        b bVarM129809a;
        b bVar;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (str.equals(context.getPackageName())) {
                    applicationInfo = context.getApplicationInfo();
                } else {
                    applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
                }
                bVarM129809a = m129809a(context, applicationInfo);
                bVar = b.UNKNOWN;
            } catch (Throwable th2) {
                AbstractC31818b.m128227a("get app op error " + th2);
            }
            if (bVarM129809a != bVar) {
                return bVarM129809a;
            }
            Integer num = (Integer) C31891aw.m128700a((Class<? extends Object>) AppOpsManager.class, "OP_POST_NOTIFICATION");
            if (num == null) {
                return bVar;
            }
            Integer num2 = (Integer) C31891aw.m128703a(context.getSystemService("appops"), "checkOpNoThrow", num, Integer.valueOf(applicationInfo.uid), str);
            int i11 = (Integer) C31891aw.m128700a((Class<? extends Object>) AppOpsManager.class, "MODE_ALLOWED");
            int i12 = (Integer) C31891aw.m128700a((Class<? extends Object>) AppOpsManager.class, "MODE_IGNORED");
            AbstractC31818b.m128236b(String.format("get app mode %s|%s|%s", num2, i11, i12));
            if (i11 == null) {
                i11 = 0;
            }
            if (i12 == null) {
                i12 = 1;
            }
            if (num2 != null) {
                return z11 ? !num2.equals(i12) ? b.ALLOWED : b.NOT_ALLOWED : num2.equals(i11) ? b.ALLOWED : b.NOT_ALLOWED;
            }
            return b.UNKNOWN;
        }
        return b.UNKNOWN;
    }

    /* renamed from: a */
    private static b m129809a(Context context, ApplicationInfo applicationInfo) {
        Object systemService;
        Boolean boolValueOf;
        int i11 = Build.VERSION.SDK_INT;
        if (applicationInfo != null && i11 >= 24) {
            try {
                if (applicationInfo.packageName.equals(context.getPackageName())) {
                    boolValueOf = Boolean.valueOf(((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled());
                } else {
                    if (i11 >= 29) {
                        systemService = C31891aw.m128703a(context.getSystemService("notification"), "getService", new Object[0]);
                    } else {
                        systemService = context.getSystemService("security");
                    }
                    boolValueOf = systemService != null ? (Boolean) C31891aw.m128712b(systemService, "areNotificationsEnabledForPackage", applicationInfo.packageName, Integer.valueOf(applicationInfo.uid)) : null;
                }
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue() ? b.ALLOWED : b.NOT_ALLOWED;
                }
            } catch (Exception e11) {
                AbstractC31818b.m128227a("are notifications enabled error " + e11);
            }
            return b.UNKNOWN;
        }
        return b.UNKNOWN;
    }

    /* renamed from: a */
    public static void m129814a(Context context, ApplicationInfo applicationInfo, boolean z11) {
        Object systemService;
        int i11 = Build.VERSION.SDK_INT;
        if (b.ALLOWED != m129809a(context, applicationInfo)) {
            try {
                if (i11 >= 29) {
                    systemService = C31891aw.m128703a(context.getSystemService("notification"), "getService", new Object[0]);
                } else {
                    systemService = context.getSystemService("security");
                }
                if (systemService != null) {
                    C31891aw.m128712b(systemService, "setNotificationsEnabledForPackage", applicationInfo.packageName, Integer.valueOf(applicationInfo.uid), Boolean.valueOf(z11));
                }
            } catch (Exception e11) {
                AbstractC31818b.m128227a("set notifications enabled error " + e11);
            }
        }
    }

    /* renamed from: a */
    public static boolean m129816a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            if (!C32097j.m130561a()) {
                return context.getPackageName().equals(str);
            }
            a aVar = f122860a;
            if (aVar != null && aVar.m129823a(context, str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m129815a(Context context) {
        String strM129811a = m129811a();
        if (TextUtils.isEmpty(strM129811a) || context == null) {
            return false;
        }
        return strM129811a.equals(context.getPackageName());
    }

    /* renamed from: a */
    public static String m129811a() {
        String processName;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            processName = (String) C31891aw.m128705a("android.app.ActivityThread", "currentProcessName", new Object[0]);
        }
        return !TextUtils.isEmpty(processName) ? processName : "";
    }

    /* renamed from: a */
    private static ApplicationInfo m129807a(Context context, String str) {
        if (str.equals(context.getPackageName())) {
            return context.getApplicationInfo();
        }
        try {
            return context.getPackageManager().getApplicationInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            AbstractC31818b.m128227a("not found app info " + str);
            return null;
        }
    }

    /* renamed from: a */
    public static Drawable m129808a(Context context, String str) {
        ApplicationInfo applicationInfoM129807a = m129807a(context, str);
        Drawable drawableLoadIcon = null;
        if (applicationInfoM129807a != null) {
            try {
                drawableLoadIcon = applicationInfoM129807a.loadIcon(context.getPackageManager());
                if (drawableLoadIcon == null) {
                    drawableLoadIcon = applicationInfoM129807a.loadLogo(context.getPackageManager());
                }
            } catch (Exception e11) {
                AbstractC31818b.m128227a("get app icon drawable failed, " + e11);
            }
        }
        return drawableLoadIcon != null ? drawableLoadIcon : new ColorDrawable(0);
    }

    /* renamed from: a */
    public static Map<String, String> m129813a(Context context, String str) {
        a aVar = f122860a;
        if (aVar == null) {
            return null;
        }
        return aVar.m129822a(context, str);
    }
}
