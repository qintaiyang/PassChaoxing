package com.chaoxing.lib_calculator;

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
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7657j {

    /* renamed from: a */
    public static final String f24821a = "force_fsg_nav_bar";

    /* renamed from: b */
    public static final String f24822b = "navigationbar_is_min";

    /* renamed from: c */
    public static final String f24823c = "navigation_gesture_on";

    /* renamed from: d */
    public static final String f24824d = "navigationbar_is_min";

    /* renamed from: e */
    public static final String f24825e = "navigationbar_hide_bar_enabled";

    /* renamed from: f */
    public static volatile boolean f24826f;

    /* renamed from: f */
    public static String m28959f() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m28962i(Context context) {
        float f11;
        float f12;
        f24826f = false;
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
                f24826f = true;
            }
        }
        return f24826f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m28957d(Activity activity) {
        String str;
        String str2 = Build.BRAND;
        if (C7659l.m28976g()) {
            str = "force_fsg_nav_bar";
        } else if (!C7659l.m28974e()) {
            str = (C7659l.m28980k() || C7659l.m28977h()) ? "navigation_gesture_on" : "SAMSUNG".equalsIgnoreCase(str2) ? "navigationbar_hide_bar_enabled" : "navigationbar_is_min";
        }
        return m28962i(activity) ? ((str2.equalsIgnoreCase("VIVO") || str2.equalsIgnoreCase("OPPO")) ? Settings.Secure.getInt(activity.getContentResolver(), str, 0) : Settings.Global.getInt(activity.getContentResolver(), str, 0)) != 1 : m28963j(activity);
    }

    /* renamed from: e */
    public static boolean m28958e() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method declaredMethod = Class.forName("android.view.WindowManagerGlobal").getDeclaredMethod("getWindowManagerService", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = objInvoke.getClass().getDeclaredMethod("hasNavigationBar", null);
            declaredMethod2.setAccessible(true);
            return ((Boolean) declaredMethod2.invoke(objInvoke, null)).booleanValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @TargetApi(14)
    /* renamed from: a */
    public static boolean m28955a(Context context) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier != 0) {
            boolean z11 = resources.getBoolean(identifier);
            String strM28959f = m28959f();
            if ("1".equals(strM28959f)) {
                return false;
            }
            if ("0".equals(strM28959f)) {
                return true;
            }
            return z11;
        }
        return !ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    /* renamed from: c */
    public static boolean m28956c(Context context) {
        return ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    /* renamed from: g */
    public static int m28960g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: h */
    public static void m28961h(Activity activity, boolean z11) {
        Window window = activity.getWindow();
        if (window != null) {
            View decorView = window.getDecorView();
            if (z11) {
                if (Build.VERSION.SDK_INT >= 23) {
                    decorView.setSystemUiVisibility(6146);
                    return;
                }
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.flags |= 1024;
                window.setAttributes(attributes);
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                decorView.setSystemUiVisibility(6146);
                return;
            }
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.flags |= 1024;
            window.setAttributes(attributes2);
        }
    }

    /* renamed from: j */
    public static boolean m28963j(Activity activity) {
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
    public boolean m28964b(Context context) {
        boolean zHasPermanentMenuKey = ViewConfiguration.get(context).hasPermanentMenuKey();
        boolean zDeviceHasKey = KeyCharacterMap.deviceHasKey(4);
        if (!zHasPermanentMenuKey && !zDeviceHasKey) {
            return true;
        }
        return false;
    }
}
