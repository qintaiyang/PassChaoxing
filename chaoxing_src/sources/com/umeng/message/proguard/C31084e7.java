package com.umeng.message.proguard;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.e7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31084e7 {

    /* renamed from: a */
    public WeakReference f119883a;

    /* renamed from: a */
    public final void m126715a(Activity activity) {
        try {
            WeakReference weakReference = this.f119883a;
            if (weakReference != null) {
                C31089f1 c31089f1 = (C31089f1) weakReference.get();
                if (c31089f1 == null) {
                    return;
                }
                ((WindowManager) activity.getSystemService("window")).removeViewImmediate(c31089f1.f119895c);
                Bitmap bitmap = c31089f1.f119893a.f119886c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        } catch (Throwable unused) {
        }
        this.f119883a = null;
    }

    /* renamed from: a */
    public static WindowManager.LayoutParams m126714a(Activity activity, C31089f1 c31089f1) {
        int iM126813a;
        int i11;
        int i12;
        Point pointM126814a = AbstractC31231s0.m126814a((Context) activity);
        int iMin = Math.min(pointM126814a.x, pointM126814a.y);
        int iMax = Math.max(pointM126814a.x, pointM126814a.y);
        int iM126813a2 = iMin - AbstractC31231s0.m126813a(32.0f);
        if (AbstractC31121i0.m126749a(c31089f1.f119893a.f119884a.f119945b.optInt("style", -1)) == 1) {
            Bitmap bitmap = c31089f1.f119893a.f119886c;
            iM126813a = (bitmap.getHeight() * iM126813a2) / bitmap.getWidth();
            int iMin2 = Math.min(Math.min(iMax / 5, AbstractC31231s0.m126813a(144.0f)), iM126813a);
            if (iM126813a > iMin2) {
                i12 = iMin2;
                i11 = (iM126813a2 * iMin2) / iM126813a;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i11, i12, 1003, 327968, -3);
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            layoutParams.y = AbstractC31231s0.m126813a(4.0f) + Math.min(rect.top, AbstractC31231s0.m126813a(56.0f));
            layoutParams.dimAmount = 0.3f;
            layoutParams.gravity = 49;
            layoutParams.windowAnimations = 0;
            return layoutParams;
        }
        iM126813a = AbstractC31231s0.m126813a(80.0f);
        i11 = iM126813a2;
        i12 = iM126813a;
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i11, i12, 1003, 327968, -3);
        Rect rect2 = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
        layoutParams2.y = AbstractC31231s0.m126813a(4.0f) + Math.min(rect2.top, AbstractC31231s0.m126813a(56.0f));
        layoutParams2.dimAmount = 0.3f;
        layoutParams2.gravity = 49;
        layoutParams2.windowAnimations = 0;
        return layoutParams2;
    }
}
