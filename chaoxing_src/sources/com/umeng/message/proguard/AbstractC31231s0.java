package com.umeng.message.proguard;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31231s0 {
    /* renamed from: a */
    public static int m126813a(float f11) {
        return Math.round(Resources.getSystem().getDisplayMetrics().density * f11);
    }

    /* renamed from: a */
    public static Point m126814a(Context context) {
        Point point = new Point();
        try {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point);
            return point;
        } catch (Throwable unused) {
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            point.x = displayMetrics.widthPixels;
            point.y = displayMetrics.heightPixels;
            return point;
        }
    }

    /* renamed from: a */
    public static boolean m126815a(Activity activity) {
        if (activity != null) {
            View decorView = activity.getWindow().getDecorView();
            int width = decorView.getWidth();
            int height = decorView.getHeight();
            Point pointM126814a = m126814a((Context) activity);
            return width != pointM126814a.x && height <= (pointM126814a.y * 2) / 3;
        }
        throw new IllegalArgumentException("activity cant be null!");
    }
}
