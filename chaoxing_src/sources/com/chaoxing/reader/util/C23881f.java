package com.chaoxing.reader.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.annotation.RequiresApi;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.EpubViewModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Properties;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23881f {

    /* renamed from: a */
    public static final String f89585a = "DevicesUtil";

    /* renamed from: b */
    public static final String f89586b = "sys_emui";

    /* renamed from: c */
    public static final String f89587c = "sys_miui";

    /* renamed from: d */
    public static final String f89588d = "sys_flyme";

    /* renamed from: e */
    public static final String f89589e = "ro.miui.ui.version.code";

    /* renamed from: f */
    public static final String f89590f = "ro.miui.ui.version.name";

    /* renamed from: g */
    public static final String f89591g = "ro.miui.internal.storage";

    /* renamed from: h */
    public static final String f89592h = "ro.build.hw_emui_api_level";

    /* renamed from: i */
    public static final String f89593i = "ro.build.version.emui";

    /* renamed from: j */
    public static final String f89594j = "ro.confg.hw_systemversion";

    /* renamed from: c */
    public static int m97044c(Context context, int dp2) {
        return (int) ((dp2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: h */
    public static String m97049h() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static String m97053l() throws IOException {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            if (properties.getProperty("ro.miui.ui.version.code", null) == null && properties.getProperty("ro.miui.ui.version.name", null) == null && properties.getProperty("ro.miui.internal.storage", null) == null) {
                if (properties.getProperty("ro.build.hw_emui_api_level", null) == null && properties.getProperty("ro.build.version.emui", null) == null && properties.getProperty("ro.confg.hw_systemversion", null) == null) {
                    if (m97048g().toLowerCase().contains("flyme")) {
                        return "sys_flyme";
                    }
                    return null;
                }
                return "sys_emui";
            }
            return "sys_miui";
        } catch (IOException e11) {
            Log.e(f89585a, Log.getStackTraceString(e11));
            return null;
        }
    }

    @RequiresApi(api = 5)
    /* renamed from: p */
    public static boolean m97057p(Activity activity, boolean onCreate) {
        DisplayCutout displayCutout;
        List boundingRects;
        if (!onCreate && Build.VERSION.SDK_INT >= 28) {
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            return (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null || (boundingRects = displayCutout.getBoundingRects()) == null || boundingRects.size() <= 0) ? false : true;
        }
        String str = Build.MANUFACTURER;
        Log.i(f89585a, str);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.equalsIgnoreCase("HUAWEI")) {
            return m97056o(activity);
        }
        if (str.equalsIgnoreCase("xiaomi")) {
            return m97062u();
        }
        if (str.equalsIgnoreCase("oppo")) {
            return m97060s(activity);
        }
        if (str.equalsIgnoreCase("vivo")) {
            return m97061t();
        }
        if (str.equalsIgnoreCase("MEIZU")) {
            return m97059r();
        }
        return false;
    }

    /* renamed from: q */
    public static boolean m97058q(Context context) throws ClassNotFoundException, SecurityException {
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
            Log.e(f89585a, Log.getStackTraceString(e11));
            return false;
        }
    }

    /* renamed from: t */
    public static boolean m97061t() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.util.FtFeature");
            return ((Boolean) cls.getMethod("isFeatureSupport", Integer.TYPE).invoke(cls, 32)).booleanValue();
        } catch (Exception e11) {
            Log.e(f89585a, Log.getStackTraceString(e11));
            return false;
        }
    }

    /* renamed from: u */
    public static boolean m97062u() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return ((Integer) cls.getMethod("getInt", String.class, Integer.TYPE).invoke(cls, "ro.miui.notch", 0)).intValue() == 1;
        } catch (Exception e11) {
            Log.e(f89585a, Log.getStackTraceString(e11));
            return false;
        }
    }

    /* renamed from: x */
    public static void m97065x(Activity activity, EpubViewModel viewModel, boolean onCreate) {
        boolean z11 = (viewModel == null || viewModel.m95276u() == null || viewModel.m95276u().m95578o() == null || viewModel.m95276u().m95578o().m95359m() != 3) ? false : true;
        if (onCreate) {
            m97067z(activity, z11);
        } else {
            m97066y(activity, false, z11);
        }
    }

    /* renamed from: b */
    public static boolean m97043b(Context context) {
        float f11;
        float f12;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int i11 = point.x;
            int i12 = point.y;
            if (i11 < i12) {
                f12 = i11;
                f11 = i12;
            } else {
                float f13 = i12;
                f11 = i11;
                f12 = f13;
            }
            float f14 = f11 / f12;
            z = f14 >= 1.97f;
            Log.i("DevicesUtils", "height/width=" + f14 + "isAllScreenDevice:" + z);
        }
        return z;
    }

    /* renamed from: f */
    public static int[] m97047f(Context context) throws ClassNotFoundException {
        int[] iArr = {0, 0};
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) clsLoadClass.getMethod("getNotchSize", null).invoke(clsLoadClass, null);
        } catch (ClassNotFoundException unused) {
            Log.e(f89585a, "getNotchSize ClassNotFoundException");
            return iArr;
        } catch (NoSuchMethodException unused2) {
            Log.e(f89585a, "getNotchSize NoSuchMethodException");
            return iArr;
        } catch (Exception unused3) {
            Log.e(f89585a, "getNotchSize Exception");
            return iArr;
        }
    }

    /* renamed from: g */
    public static String m97048g() {
        return m97054m("ro.build.display.id", "");
    }

    /* renamed from: m */
    public static String m97054m(String key, String defaultValue) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, key, defaultValue);
        } catch (Exception e11) {
            Log.e(f89585a, Log.getStackTraceString(e11));
            return defaultValue;
        }
    }

    /* renamed from: r */
    public static boolean m97059r() {
        try {
            return ((Boolean) Class.forName("flyme.config.FlymeFeature").getDeclaredField("IS_FRINGE_DEVICE").get(null)).booleanValue();
        } catch (Exception e11) {
            Log.e(f89585a, Log.getStackTraceString(e11));
            return false;
        }
    }

    /* renamed from: v */
    public static boolean m97063v() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: y */
    public static void m97066y(Activity activity, boolean visible, boolean nightMode) {
        Log.i("DeviceUtils", m97050i(activity) + " isShowNavigate = " + m97055n(activity));
        Window window = activity.getWindow();
        View decorView = window.getDecorView();
        if (visible) {
            if (Build.VERSION.SDK_INT < 23) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.flags |= 1024;
                window.setAttributes(attributes);
                return;
            } else {
                window.addFlags(Integer.MIN_VALUE);
                window.clearFlags(67108864);
                window.setStatusBarColor(0);
                if (C8104e.m30969l().m30986t()) {
                    window.setStatusBarColor(activity.getResources().getColor(C23502R.color.lib_reader_color_eyes_protect_color));
                }
                decorView.setSystemUiVisibility((nightMode ? 0 : 8192) | 5890);
                return;
            }
        }
        if (Build.VERSION.SDK_INT < 23) {
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.flags |= 1024;
            window.setAttributes(attributes2);
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        if (C8104e.m30969l().m30986t()) {
            window.setStatusBarColor(activity.getResources().getColor(C23502R.color.lib_reader_color_eyes_protect_color));
        }
        int i11 = nightMode ? 0 : 8192;
        int i12 = i11 | 1280;
        if (!m97043b(activity)) {
            i12 = i11 | 1284;
        }
        decorView.setSystemUiVisibility(i12 | 4610);
    }

    /* renamed from: z */
    public static void m97067z(Activity activity, boolean nightMode) {
        Log.i(f89585a, m97050i(activity) + " isShowNavigate = " + m97055n(activity));
        Window window = activity.getWindow();
        View decorView = window.getDecorView();
        if (Build.VERSION.SDK_INT < 23) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.flags |= 1024;
            window.setAttributes(attributes);
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        if (C8104e.m30969l().m30986t()) {
            window.setStatusBarColor(activity.getResources().getColor(C23502R.color.lib_reader_color_eyes_protect_color));
        }
        int i11 = !nightMode ? 8192 : 0;
        int i12 = i11 | 1280;
        if (!m97043b(activity)) {
            i12 = i11 | 1284;
        }
        decorView.setSystemUiVisibility(i12 | 4610);
    }

    /* renamed from: A */
    public static int m97041A(Context context, float sp2) {
        return (int) ((sp2 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    public static boolean m97042a(Context context) throws Resources.NotFoundException, ClassNotFoundException {
        boolean z11;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier > 0) {
            z11 = resources.getBoolean(identifier);
        } else {
            z11 = false;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod(C40592d.f148095f, String.class).invoke(cls, "qemu.hw.mainkeys");
            if ("1".equals(str)) {
                return false;
            }
            if ("0".equals(str)) {
                return true;
            }
            return z11;
        } catch (Exception e11) {
            Log.e(f89585a, Log.getStackTraceString(e11));
            return z11;
        }
    }

    /* renamed from: d */
    public static int m97045d(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: e */
    public static int m97046e(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: i */
    public static int m97050i(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: j */
    public static int m97051j(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: k */
    public static int m97052k(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @TargetApi(14)
    /* renamed from: n */
    public static boolean m97055n(Context context) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier != 0) {
            boolean z11 = resources.getBoolean(identifier);
            String strM97049h = m97049h();
            if ("1".equals(strM97049h)) {
                return false;
            }
            if ("0".equals(strM97049h)) {
                return true;
            }
            return z11;
        }
        return !ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    /* renamed from: o */
    public static boolean m97056o(Activity activity) throws ClassNotFoundException {
        try {
            Class<?> clsLoadClass = activity.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null)).booleanValue();
        } catch (Exception e11) {
            Log.e(f89585a, Log.getStackTraceString(e11));
            return false;
        }
    }

    @RequiresApi(api = 5)
    /* renamed from: s */
    public static boolean m97060s(Activity activity) {
        return activity.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    /* renamed from: w */
    public static void m97064w(Activity activity, boolean light) {
        Window window = activity.getWindow();
        View decorView = window.getDecorView();
        if (Build.VERSION.SDK_INT >= 23) {
            if (light) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                window.setStatusBarColor(0);
                if (C8104e.m30969l().m30986t()) {
                    window.setStatusBarColor(activity.getResources().getColor(C23502R.color.lib_reader_color_eyes_protect_color));
                    return;
                }
                return;
            }
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            window.setStatusBarColor(0);
            if (C8104e.m30969l().m30986t()) {
                window.setStatusBarColor(activity.getResources().getColor(C23502R.color.lib_reader_color_eyes_protect_color));
            }
        }
    }
}
