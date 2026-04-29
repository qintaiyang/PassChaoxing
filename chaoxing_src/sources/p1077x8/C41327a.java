package p1077x8;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;
import org.android.agoo.xiaomi.MiPushRegistar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41327a {
    /* renamed from: c */
    public static boolean m167255c(Context context) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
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

    /* renamed from: e */
    public static boolean m167257e(Context context) throws ClassNotFoundException, SecurityException {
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

    /* renamed from: b */
    public static int m167254b(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: g */
    public static boolean m167259g(Activity activity) {
        return m167253a("ro.miui.notch", activity) == 1 || m167255c(activity) || m167257e(activity) || m167256d(activity) || m167258f(activity);
    }

    /* renamed from: h */
    public static boolean m167260h() {
        return MiPushRegistar.XIAOMI.equals(Build.MANUFACTURER);
    }

    /* renamed from: a */
    public static int m167253a(String str, Activity activity) throws ClassNotFoundException {
        if (m167260h()) {
            try {
                Class<?> clsLoadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
                return ((Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, new String(str), new Integer(0))).intValue();
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* renamed from: d */
    public static boolean m167256d(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    /* renamed from: f */
    public static boolean m167258f(Context context) {
        if (!m167260h() || Build.VERSION.SDK_INT < 26 || m167254b(context) <= 0) {
            return false;
        }
        return true;
    }
}
