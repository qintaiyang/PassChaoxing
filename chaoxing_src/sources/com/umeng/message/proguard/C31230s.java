package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31230s {

    /* renamed from: a */
    public C30996a4 f120225a;

    /* renamed from: a */
    public static void m126812a(View view) {
        view.setAlpha(0.0f);
        view.measure(-2, -2);
        view.animate().translationX(0).translationY(view.getMeasuredHeight() * (-1)).setDuration(1L).setListener(new C31197p(view));
    }

    /* renamed from: a */
    public static WindowManager.LayoutParams m126811a(Activity activity, int i11) {
        Point point = new Point();
        ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRealSize(point);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(Math.min(point.x, point.y) - AbstractC31222r2.m126806a(32.0f), i11, 1003, 327968, -3);
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        layoutParams.y = AbstractC31222r2.m126806a(4.0f) + Math.min(rect.top, AbstractC31222r2.m126806a(56.0f));
        layoutParams.dimAmount = 0.3f;
        layoutParams.gravity = 49;
        layoutParams.windowAnimations = 0;
        return layoutParams;
    }
}
