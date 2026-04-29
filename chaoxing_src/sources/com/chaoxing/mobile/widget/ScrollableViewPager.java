package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScrollableViewPager extends ViewPager {

    /* renamed from: a */
    public boolean f86404a;

    public ScrollableViewPager(Context context) {
        super(context);
        this.f86404a = true;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public boolean canScroll(View v11, boolean checkV, int dx2, int x11, int y11) {
        if (this.f86404a) {
            return super.canScroll(v11, checkV, dx2, x11, y11);
        }
        return true;
    }

    public void setScrollable(boolean scrollable) {
        this.f86404a = scrollable;
    }

    public ScrollableViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86404a = true;
    }
}
