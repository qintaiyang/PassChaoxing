package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NoScrollViewPager extends ViewPager {

    /* renamed from: a */
    public boolean f53319a;

    public NoScrollViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f53319a = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item, boolean smoothScroll) throws Resources.NotFoundException {
        super.setCurrentItem(item, smoothScroll);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent arg0) {
        if (this.f53319a) {
            return false;
        }
        return super.onInterceptTouchEvent(arg0);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent arg0) {
        if (this.f53319a) {
            return false;
        }
        return super.onTouchEvent(arg0);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        super.setCurrentItem(item);
    }

    public void setNoScroll(boolean noScroll) {
        this.f53319a = noScroll;
    }

    public NoScrollViewPager(Context context) {
        super(context);
        this.f53319a = false;
    }

    @Override // android.view.View
    public void scrollTo(int x11, int y11) {
        super.scrollTo(x11, y11);
    }
}
