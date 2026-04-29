package com.chaoxing.mobile.study.home.mainpage2.videodetail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoCollapsingToolbarLayout extends CollapsingToolbarLayout {

    /* renamed from: b */
    public static final float f83251b = 1.7777778f;

    /* renamed from: c */
    public static final float f83252c = 0.6666667f;

    /* renamed from: a */
    public float f83253a;

    public VideoCollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public void setAspectRatio(float aspectRatio) {
        this.f83253a = aspectRatio > 0.0f ? aspectRatio < 0.6666667f ? 0.6666667f : Math.min(aspectRatio, 1.7777778f) : 1.7777778f;
        requestLayout();
    }

    public VideoCollapsingToolbarLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public VideoCollapsingToolbarLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83253a = 1.7777778f;
    }

    @Override // com.google.android.material.appbar.CollapsingToolbarLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(widthMeasureSpec) / this.f83253a), 1073741824));
        setMinimumHeight((int) (((getMeasuredWidth() * 9) * 1.0f) / 16.0f));
    }
}
