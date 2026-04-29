package com.chaoxing.mobile.office.utils;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.chaoxing.android.log.C6335d;
import com.google.android.material.tabs.TabLayout;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.mobile.office.utils.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20134t1 {
    /* renamed from: a */
    public static void m79451a(TabLayout tabs, int leftDip, int rightDip) throws NoSuchFieldException, SecurityException {
        Field declaredField;
        Class<?> cls = tabs.getClass();
        try {
            if (tabs.getContext().getApplicationContext().getApplicationInfo().targetSdkVersion >= 28) {
                declaredField = cls.getDeclaredField("slidingTabIndicator");
            } else {
                declaredField = cls.getDeclaredField("mTabStrip");
            }
            declaredField.setAccessible(true);
            LinearLayout linearLayout = (LinearLayout) declaredField.get(tabs);
            if (C20086d1.m79259b(linearLayout)) {
                int iApplyDimension = (int) TypedValue.applyDimension(1, leftDip, Resources.getSystem().getDisplayMetrics());
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, rightDip, Resources.getSystem().getDisplayMetrics());
                for (int i11 = 0; i11 < linearLayout.getChildCount(); i11++) {
                    View childAt = linearLayout.getChildAt(i11);
                    childAt.setPadding(0, 0, 0, 0);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
                    layoutParams.leftMargin = iApplyDimension;
                    layoutParams.rightMargin = iApplyDimension2;
                    childAt.setLayoutParams(layoutParams);
                    childAt.invalidate();
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("ReflectTabIndicatorUtils", (String) null, e11);
        }
    }
}
