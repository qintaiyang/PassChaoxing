package p682jd;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jd.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35137c {

    /* renamed from: a */
    public static DisplayMetrics f132691a;

    /* renamed from: a */
    public static int m139326a(Context context, float f11) {
        if (context == null) {
            return (int) f11;
        }
        m139328c(context);
        return (int) ((f11 * f132691a.density) + 0.5f);
    }

    /* renamed from: b */
    public static float m139327b(Context context) {
        if (context == null) {
            return 3.0f;
        }
        m139328c(context);
        return f132691a.density;
    }

    /* renamed from: c */
    public static void m139328c(Context context) {
        if (f132691a == null) {
            f132691a = context.getResources().getDisplayMetrics();
        }
    }

    /* renamed from: d */
    public static int m139329d(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: e */
    public static int m139330e(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: f */
    public static int m139331f(Context context) {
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
    public static int m139332g(Context context, int i11) {
        if (context == null) {
            return i11;
        }
        m139328c(context);
        return (int) ((i11 / f132691a.density) + 0.5f);
    }

    /* renamed from: h */
    public static boolean m139333h(CharSequence charSequence) {
        int iCodePointAt = charSequence.toString().codePointAt(0);
        if (iCodePointAt < 32 || iCodePointAt >= 128) {
            return false;
        }
        return true;
    }
}
