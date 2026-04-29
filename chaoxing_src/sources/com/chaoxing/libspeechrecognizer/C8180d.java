package com.chaoxing.libspeechrecognizer;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8180d {

    /* renamed from: a */
    public static DisplayMetrics f26623a;

    /* renamed from: a */
    public static int m31364a(Context context, float f11) {
        if (context == null) {
            return (int) f11;
        }
        m31366c(context);
        return (int) ((f11 * f26623a.density) + 0.5f);
    }

    /* renamed from: c */
    public static DisplayMetrics m31366c(Context context) {
        if (f26623a == null) {
            f26623a = context.getResources().getDisplayMetrics();
        }
        return f26623a;
    }

    /* renamed from: f */
    public static int m31369f(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    /* renamed from: i */
    public static int m31372i(Context context, int i11) {
        if (context == null) {
            return i11;
        }
        m31366c(context);
        return (int) ((i11 / f26623a.density) + 0.5f);
    }

    /* renamed from: j */
    public static int m31373j(Context context, float f11) {
        if (context == null) {
            return (int) f11;
        }
        m31366c(context);
        return (int) ((f11 / f26623a.scaledDensity) + 0.5f);
    }

    /* renamed from: k */
    public static int m31374k(Context context, float f11) {
        if (context == null) {
            return (int) f11;
        }
        m31366c(context);
        return (int) ((f11 * f26623a.scaledDensity) + 0.5f);
    }

    /* renamed from: b */
    public static float m31365b(Context context) {
        m31366c(context);
        return f26623a.density;
    }

    /* renamed from: d */
    public static int m31367d(Context context) {
        m31366c(context);
        return (int) (r1.heightPixels / f26623a.density);
    }

    /* renamed from: e */
    public static int m31368e(Context context) {
        m31366c(context);
        return f26623a.heightPixels;
    }

    /* renamed from: g */
    public static int m31370g(Context context) {
        m31366c(context);
        return (int) (r2.widthPixels * (160.0f / f26623a.xdpi));
    }

    /* renamed from: h */
    public static int m31371h(Context context) {
        m31366c(context);
        return f26623a.widthPixels;
    }
}
