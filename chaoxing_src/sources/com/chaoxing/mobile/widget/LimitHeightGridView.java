package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.GridView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6515e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LimitHeightGridView extends GridView {

    /* renamed from: a */
    public static final String f86347a = "LimitHeightGridView";

    public LimitHeightGridView(Context context) {
        super(context);
    }

    public LimitHeightGridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public LimitHeightGridView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int height = C6515e.m23597b(C6515e.m23600e(getContext())).getHeight() / 3;
        if (measuredHeight > height) {
            setMeasuredDimension(measuredWidth, height);
            C6335d.m22919d().mo22909i(f86347a, "onMeasure height:" + getMeasuredHeight() + ", width:" + getMeasuredWidth() + ", setMeasuredDimension:" + height);
        }
    }
}
