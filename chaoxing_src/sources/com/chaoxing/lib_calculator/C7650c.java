package com.chaoxing.lib_calculator;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewConfiguration;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Properties;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7650c {

    /* renamed from: a */
    public static final String f24760a = "MI 8";

    /* renamed from: b */
    public static final String f24761b = "sys_emui";

    /* renamed from: c */
    public static final String f24762c = "sys_miui";

    /* renamed from: d */
    public static final String f24763d = "sys_flyme";

    /* renamed from: e */
    public static final String f24764e = "ro.miui.ui.version.code";

    /* renamed from: f */
    public static final String f24765f = "ro.miui.ui.version.name";

    /* renamed from: g */
    public static final String f24766g = "ro.miui.internal.storage";

    /* renamed from: h */
    public static final String f24767h = "ro.build.hw_emui_api_level";

    /* renamed from: i */
    public static final String f24768i = "ro.build.version.emui";

    /* renamed from: j */
    public static final String f24769j = "ro.confg.hw_systemversion";

    /* renamed from: d */
    public static int m28842d(Context context, int i11) {
        return (int) ((i11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: i */
    public static int m28847i() {
        return 0;
    }

    /* renamed from: j */
    public static String m28848j() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: n */
    public static String m28852n() throws IOException {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            if (properties.getProperty("ro.miui.ui.version.code", null) == null && properties.getProperty("ro.miui.ui.version.name", null) == null && properties.getProperty("ro.miui.internal.storage", null) == null) {
                if (properties.getProperty("ro.build.hw_emui_api_level", null) == null && properties.getProperty("ro.build.version.emui", null) == null && properties.getProperty("ro.confg.hw_systemversion", null) == null) {
                    if (m28846h().toLowerCase().contains("flyme")) {
                        return "sys_flyme";
                    }
                    return null;
                }
                return "sys_emui";
            }
            return "sys_miui";
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: p */
    public static boolean m28854p(Context context) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            Method method = clsLoadClass.getMethod("hasNotchInScreen", null);
            if (method != null) {
                return ((Boolean) method.invoke(clsLoadClass, null)).booleanValue();
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: r */
    public static boolean m28856r(Context context) throws ClassNotFoundException, SecurityException {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            Method[] declaredMethods = clsLoadClass.getDeclaredMethods();
            if (declaredMethods != null) {
                for (Method method : declaredMethods) {
                    if (method != null && method.getName().equalsIgnoreCase("isFeatureSupport")) {
                        return ((Boolean) method.invoke(clsLoadClass, 32)).booleanValue();
                    }
                }
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: g */
    public static int[] m28845g(Context context) throws ClassNotFoundException {
        int[] iArr = {0, 0};
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) clsLoadClass.getMethod("getNotchSize", null).invoke(clsLoadClass, null);
        } catch (ClassNotFoundException unused) {
            Log.e("test", "getNotchSize ClassNotFoundException");
            return iArr;
        } catch (NoSuchMethodException unused2) {
            Log.e("test", "getNotchSize NoSuchMethodException");
            return iArr;
        } catch (Exception unused3) {
            Log.e("test", "getNotchSize Exception");
            return iArr;
        }
    }

    /* renamed from: h */
    public static String m28846h() {
        return m28853o("ro.build.display.id", "");
    }

    /* renamed from: o */
    public static String m28853o(String str, String str2) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: t */
    public static boolean m28858t() {
        return Build.VERSION.SDK_INT >= 23;
    }

    @TargetApi(14)
    /* renamed from: a */
    public static boolean m28839a(Context context) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier != 0) {
            boolean z11 = resources.getBoolean(identifier);
            String strM28848j = m28848j();
            if ("1".equals(strM28848j)) {
                return false;
            }
            if ("0".equals(strM28848j)) {
                return true;
            }
            return z11;
        }
        return !ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    /* renamed from: b */
    public static boolean m28840b(Context context) {
        if (Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", 0) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m28841c(Context context) {
        if (Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static int m28843e(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: f */
    public static int m28844f(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: k */
    public static int m28849k(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: l */
    public static int m28850l(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: m */
    public static int m28851m(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: q */
    public static boolean m28855q(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    /* renamed from: s */
    public static boolean m28857s() throws IOException {
        String strM28852n = m28852n();
        if (!TextUtils.isEmpty(strM28852n) && strM28852n.equalsIgnoreCase("sys_emui")) {
            return true;
        }
        return false;
    }

    /* renamed from: u */
    public static int m28859u(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
