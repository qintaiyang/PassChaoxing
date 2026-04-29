package com.chaoxing.library.helper;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.ColorInt;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.WindowCompat;
import com.chaoxing.library.C8096R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.helper.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8163b {
    /* renamed from: d */
    public static void m31311d(Window window, int color) {
        m31317j(window, color, false);
    }

    /* renamed from: h */
    public static void m31315h(Window window, int color) {
        m31317j(window, color, true);
    }

    /* renamed from: j */
    public static void m31317j(Window window, int color, boolean light) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(color);
            WindowCompat.getInsetsController(window, window.getDecorView()).setAppearanceLightStatusBars(((window.getContext().getResources().getConfiguration().uiMode & 48) == 32) != light);
            return;
        }
        if (i11 >= 23) {
            if (light) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(color);
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(color);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
    }

    /* renamed from: a */
    public static void m31308a(Activity activity) {
        m31317j(activity.getWindow(), activity.getResources().getColor(C8096R.color.cl_darkStatusBarColor), false);
    }

    /* renamed from: b */
    public static void m31309b(Activity activity, int color) {
        m31317j(activity.getWindow(), color, false);
    }

    /* renamed from: c */
    public static void m31310c(Window window) {
        m31317j(window, window.getContext().getResources().getColor(C8096R.color.cl_darkStatusBarColor), false);
    }

    /* renamed from: e */
    public static void m31312e(Activity activity) {
        m31317j(activity.getWindow(), activity.getResources().getColor(C8096R.color.cl_lightStatusBarColor), true);
    }

    /* renamed from: f */
    public static void m31313f(Activity activity, int color) {
        m31317j(activity.getWindow(), color, true);
    }

    /* renamed from: g */
    public static void m31314g(Window window) {
        m31317j(window, window.getContext().getResources().getColor(C8096R.color.cl_lightStatusBarColor), true);
    }

    /* renamed from: i */
    public static void m31316i(Window window, @ColorInt int foreground, @ColorInt int background, boolean light) {
        m31317j(window, ColorUtils.compositeColors(foreground, background), light);
    }
}
