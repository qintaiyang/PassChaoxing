package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageViewPager extends ViewPager {

    /* renamed from: a */
    public boolean f53047a;

    /* renamed from: b */
    public boolean f53048b;

    public ImageViewPager(Context context) {
        super(context);
        this.f53047a = true;
        this.f53048b = false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        try {
            if (this.f53048b) {
                return false;
            }
            return super.onInterceptTouchEvent(ev2);
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (this.f53048b) {
            return false;
        }
        return super.onTouchEvent(ev2);
    }

    @Override // android.view.View
    public void scrollTo(int x11, int y11) {
        if (this.f53047a) {
            super.scrollTo(x11, y11);
        }
    }

    public void setCanScroll(boolean canScroll) {
        this.f53047a = canScroll;
    }

    public void setNoTouch(boolean noTouch) {
        this.f53048b = noTouch;
    }

    public ImageViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f53047a = true;
        this.f53048b = false;
    }
}
