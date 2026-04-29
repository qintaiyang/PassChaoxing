package com.chaoxing.mobile.study.home.mainpage2.school;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolNestedScrollView extends NestedScrollView {
    public SchoolNestedScrollView(@NonNull Context context) {
        super(context);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull View target, int dx2, int dy2, @NonNull int[] consumed, int type) {
        int i11 = dispatchNestedPreScroll(dx2, dy2, consumed, null, type) ? dy2 - consumed[1] : dy2;
        if (i11 > 0 && getScrollY() < target.getTop()) {
            int iMin = Math.min(target.getTop() - getScrollY(), i11);
            scrollBy(0, iMin);
            consumed[1] = iMin;
        }
        if (i11 >= 0 || getScrollY() <= target.getTop()) {
            return;
        }
        int iMax = Math.max(target.getTop() - getScrollY(), i11);
        scrollBy(0, iMax);
        consumed[1] = iMax;
    }

    public SchoolNestedScrollView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public SchoolNestedScrollView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
