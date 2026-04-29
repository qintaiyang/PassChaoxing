package p584ft;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.view.ViewConfiguration;
import com.chaoxing.android.log.C6335d;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Properties;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33149i {

    /* renamed from: a */
    public static final String f127456a = "sys_emui";

    /* renamed from: b */
    public static final String f127457b = "sys_miui";

    /* renamed from: c */
    public static final String f127458c = "sys_flyme";

    /* renamed from: d */
    public static final String f127459d = "ro.miui.ui.version.code";

    /* renamed from: e */
    public static final String f127460e = "ro.miui.ui.version.name";

    /* renamed from: f */
    public static final String f127461f = "ro.miui.internal.storage";

    /* renamed from: g */
    public static final String f127462g = "ro.build.hw_emui_api_level";

    /* renamed from: h */
    public static final String f127463h = "ro.build.version.magic";

    /* renamed from: i */
    public static final String f127464i = "ro.build.version.emui";

    /* renamed from: j */
    public static final String f127465j = "ro.confg.hw_systemversion";

    /* renamed from: b */
    public static int m134608b(Context context, int dp2) {
        return (int) ((dp2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public static int m134613g() {
        return 0;
    }

    /* renamed from: h */
    public static String m134614h() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static String m134616j() throws IOException {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            if (properties.getProperty("ro.miui.ui.version.code", null) == null && properties.getProperty("ro.miui.ui.version.name", null) == null && properties.getProperty("ro.miui.internal.storage", null) == null) {
                if (properties.getProperty("ro.build.hw_emui_api_level", null) == null && properties.getProperty("ro.build.version.emui", null) == null && properties.getProperty("ro.build.version.magic", null) == null && properties.getProperty("ro.confg.hw_systemversion", null) == null) {
                    if (m134612f().toLowerCase().contains("flyme")) {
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

    /* renamed from: l */
    public static boolean m134618l(Context context) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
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

    /* renamed from: n */
    public static boolean m134620n(Context context) throws ClassNotFoundException, SecurityException {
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

    /* renamed from: e */
    public static int[] m134611e(Context context) throws ClassNotFoundException {
        int[] iArr = {0, 0};
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) clsLoadClass.getMethod("getNotchSize", null).invoke(clsLoadClass, null);
        } catch (ClassNotFoundException unused) {
            C6335d.m22919d().mo22907e("test", "getNotchSize ClassNotFoundException");
            return iArr;
        } catch (NoSuchMethodException unused2) {
            C6335d.m22919d().mo22907e("test", "getNotchSize NoSuchMethodException");
            return iArr;
        } catch (Exception unused3) {
            C6335d.m22919d().mo22907e("test", "getNotchSize Exception");
            return iArr;
        }
    }

    /* renamed from: f */
    public static String m134612f() {
        return m134617k("ro.build.display.id", "");
    }

    /* renamed from: k */
    public static String m134617k(String key, String defaultValue) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, key, defaultValue);
        } catch (Exception unused) {
            return defaultValue;
        }
    }

    /* renamed from: o */
    public static boolean m134621o() {
        return Build.VERSION.SDK_INT >= 23;
    }

    @TargetApi(14)
    /* renamed from: a */
    public static boolean m134607a(Context context) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier != 0) {
            boolean z11 = resources.getBoolean(identifier);
            String strM134614h = m134614h();
            if ("1".equals(strM134614h)) {
                return false;
            }
            if ("0".equals(strM134614h)) {
                return true;
            }
            return z11;
        }
        return !ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    /* renamed from: c */
    public static int m134609c(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: d */
    public static int m134610d(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: i */
    public static int m134615i(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: m */
    public static boolean m134619m(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    /* renamed from: p */
    public static int m134622p(Context context, float sp2) {
        return (int) ((sp2 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
