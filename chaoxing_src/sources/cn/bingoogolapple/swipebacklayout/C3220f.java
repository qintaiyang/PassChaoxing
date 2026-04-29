package cn.bingoogolapple.swipebacklayout;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cn.bingoogolapple.swipebacklayout.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3220f {
    /* renamed from: a */
    public static boolean m5645a(Activity activity) {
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
    public static int m5646b(Activity activity) {
        String str;
        Resources resources = activity.getResources();
        if (m5650f(activity)) {
            str = "navigation_bar_height";
        } else {
            str = "navigation_bar_height_landscape";
        }
        int identifier = resources.getIdentifier(str, "dimen", "android");
        if (identifier > 0 && m5645a(activity) && m5649e(activity)) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: c */
    public static int m5647c(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: d */
    public static int m5648d(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: e */
    public static boolean m5649e(Activity activity) {
        Display defaultDisplay = activity.getWindow().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        View decorView = activity.getWindow().getDecorView();
        if (2 == activity.getResources().getConfiguration().orientation) {
            View viewFindViewById = decorView.findViewById(android.R.id.content);
            if (viewFindViewById != null && point.x != viewFindViewById.getWidth()) {
                return true;
            }
            return false;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        if (rect.bottom != point.y) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m5650f(Activity activity) {
        if (activity.getResources().getConfiguration().orientation == 1) {
            return true;
        }
        return false;
    }
}
