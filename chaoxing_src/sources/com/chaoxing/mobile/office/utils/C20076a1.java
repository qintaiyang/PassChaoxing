package com.chaoxing.mobile.office.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import java.lang.reflect.Method;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20076a1 {

    /* renamed from: a */
    public static final String f73708a = "force_fsg_nav_bar";

    /* renamed from: b */
    public static final String f73709b = "navigationbar_is_min";

    /* renamed from: c */
    public static final String f73710c = "navigation_gesture_on";

    /* renamed from: d */
    public static final String f73711d = "navigationbar_is_min";

    /* renamed from: e */
    public static final String f73712e = "navigationbar_hide_bar_enabled";

    /* renamed from: f */
    public static volatile boolean f73713f;

    /* renamed from: d */
    public static String m79209d() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m79208c(Activity activity) {
        String str;
        int i11;
        String str2 = Build.BRAND;
        if (C20137u1.m79459g()) {
            str = "force_fsg_nav_bar";
        } else if (!C20137u1.m79457e()) {
            str = (C20137u1.m79463k() || C20137u1.m79460h()) ? "navigation_gesture_on" : "SAMSUNG".equalsIgnoreCase(str2) ? "navigationbar_hide_bar_enabled" : "navigationbar_is_min";
        }
        try {
            i11 = (str2.equalsIgnoreCase("VIVO") || str2.equalsIgnoreCase("OPPO")) ? Settings.Secure.getInt(activity.getContentResolver(), str, 0) : Settings.Global.getInt(activity.getContentResolver(), str, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
            i11 = -1;
        }
        return m79210e(activity) ? i11 != 1 : m79211f(activity);
    }

    /* renamed from: e */
    public static boolean m79210e(Context context) {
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
            if (f11 / f12 >= 1.97f) {
                f73713f = true;
            }
        }
        return f73713f;
    }

    @TargetApi(14)
    /* renamed from: a */
    public static boolean m79207a(Context context) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier != 0) {
            boolean z11 = resources.getBoolean(identifier);
            String strM79209d = m79209d();
            if ("1".equals(strM79209d)) {
                return false;
            }
            if ("0".equals(strM79209d)) {
                return true;
            }
            return z11;
        }
        return !ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    /* renamed from: f */
    public static boolean m79211f(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        int i12 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        int i13 = displayMetrics2.heightPixels;
        if (i12 - displayMetrics2.widthPixels <= 0 && i11 - i13 <= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m79212b(Context context) {
        boolean zHasPermanentMenuKey = ViewConfiguration.get(context).hasPermanentMenuKey();
        boolean zDeviceHasKey = KeyCharacterMap.deviceHasKey(4);
        if (!zHasPermanentMenuKey && !zDeviceHasKey) {
            return true;
        }
        return false;
    }
}
