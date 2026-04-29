package com.chaoxing.reader.util;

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
/* renamed from: com.chaoxing.reader.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23888m {

    /* renamed from: a */
    public static final String f89616a = "force_fsg_nav_bar";

    /* renamed from: b */
    public static final String f89617b = "navigationbar_is_min";

    /* renamed from: c */
    public static final String f89618c = "navigation_gesture_on";

    /* renamed from: d */
    public static final String f89619d = "navigationbar_is_min";

    /* renamed from: e */
    public static final String f89620e = "navigationbar_hide_bar_enabled";

    /* renamed from: f */
    public static volatile boolean f89621f;

    /* renamed from: d */
    public static String m97110d() throws NoSuchMethodException, SecurityException {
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
    public static boolean m97109c(Activity activity) {
        String str;
        String str2 = Build.BRAND;
        if (C23897v.m97260g()) {
            str = "force_fsg_nav_bar";
        } else if (!C23897v.m97258e()) {
            str = (C23897v.m97264k() || C23897v.m97261h()) ? "navigation_gesture_on" : "SAMSUNG".equalsIgnoreCase(str2) ? "navigationbar_hide_bar_enabled" : "navigationbar_is_min";
        }
        return m97112f(activity) ? ((str2.equalsIgnoreCase("VIVO") || str2.equalsIgnoreCase("OPPO")) ? Settings.Secure.getInt(activity.getContentResolver(), str, 0) : Settings.Global.getInt(activity.getContentResolver(), str, 0)) != 1 : m97113g(activity);
    }

    /* renamed from: f */
    public static boolean m97112f(Context context) {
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
                f89621f = true;
            }
        }
        return f89621f;
    }

    @TargetApi(14)
    /* renamed from: a */
    public static boolean m97108a(Context context) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier != 0) {
            boolean z11 = resources.getBoolean(identifier);
            String strM97110d = m97110d();
            if ("1".equals(strM97110d)) {
                return false;
            }
            if ("0".equals(strM97110d)) {
                return true;
            }
            return z11;
        }
        return !ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    /* renamed from: e */
    public static int m97111e(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: g */
    public static boolean m97113g(Activity activity) {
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
    public boolean m97114b(Context context) {
        boolean zHasPermanentMenuKey = ViewConfiguration.get(context).hasPermanentMenuKey();
        boolean zDeviceHasKey = KeyCharacterMap.deviceHasKey(4);
        if (!zHasPermanentMenuKey && !zDeviceHasKey) {
            return true;
        }
        return false;
    }
}
