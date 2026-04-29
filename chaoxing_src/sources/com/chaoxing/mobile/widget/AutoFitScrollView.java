package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.ScrollView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6515e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AutoFitScrollView extends ScrollView {

    /* renamed from: a */
    public int f86189a;

    /* renamed from: b */
    public float f86190b;

    public AutoFitScrollView(Context context) {
        this(context, null);
    }

    public AutoFitScrollView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        try {
            float f11 = this.f86190b;
            int iM23599d = ((int) (107.0f * f11)) + (f11 >= 3.0f ? 357 : 238) + ((int) (88.0f * f11)) + ((int) (f11 * 40.0f)) + C6515e.m23599d(getContext());
            int measuredHeight = getChildAt(0).getMeasuredHeight();
            int i11 = measuredHeight + iM23599d;
            int i12 = this.f86189a;
            if (i11 >= i12) {
                measuredHeight = i12 - iM23599d;
            }
            heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE);
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(AutoFitScrollView.class.getSimpleName(), (String) null, e11);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public AutoFitScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f86189a = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight();
        this.f86190b = getContext().getResources().getDisplayMetrics().density;
    }
}
