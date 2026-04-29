package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoScrollViewPager extends ViewPager {

    /* renamed from: a */
    public boolean f89449a;

    public NoScrollViewPager(Context context) {
        super(context);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        super.setCurrentItem(item);
    }

    public NoScrollViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f89449a) {
            return false;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (this.f89449a) {
            return true;
        }
        return super.onTouchEvent(ev2);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item, boolean smoothScroll) throws Resources.NotFoundException {
        super.setCurrentItem(item, smoothScroll);
    }

    public void setNoScroll(boolean noScroll) {
        this.f89449a = noScroll;
    }

    @Override // android.view.View
    public void scrollTo(int x11, int y11) {
        super.scrollTo(x11, y11);
    }
}
