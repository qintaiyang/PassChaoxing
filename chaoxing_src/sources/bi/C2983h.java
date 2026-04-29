package bi;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import com.chaoxing.android.util.C6515e;
import java.lang.reflect.Method;
import org.android.agoo.xiaomi.MiPushRegistar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bi.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2983h {
    /* renamed from: c */
    public static boolean m4434c(Context context) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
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
    public static boolean m4436e(Context context) throws ClassNotFoundException, SecurityException {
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
    public static int m4433b(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        return i11 == 0 ? C6515e.m23599d(context) : i11;
    }

    /* renamed from: g */
    public static boolean m4438g(Activity activity) {
        return m4432a("ro.miui.notch", activity) == 1 || m4434c(activity) || m4436e(activity) || m4435d(activity) || m4437f(activity);
    }

    /* renamed from: h */
    public static boolean m4439h() {
        return MiPushRegistar.XIAOMI.equals(Build.MANUFACTURER);
    }

    /* renamed from: a */
    public static int m4432a(String key, Activity activity) throws ClassNotFoundException {
        if (m4439h()) {
            try {
                Class<?> clsLoadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
                return ((Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, new String(key), new Integer(0))).intValue();
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* renamed from: d */
    public static boolean m4435d(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    /* renamed from: f */
    public static boolean m4437f(Context context) {
        if (!m4439h() || Build.VERSION.SDK_INT < 26 || C6515e.m23599d(context) <= 0) {
            return false;
        }
        return true;
    }
}
