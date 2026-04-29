package com.chaoxing.reminder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageViewPager extends ViewPager {

    /* renamed from: a */
    public boolean f90309a;

    /* renamed from: b */
    public boolean f90310b;

    public ImageViewPager(Context context) {
        super(context);
        this.f90309a = true;
        this.f90310b = false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            if (this.f90310b) {
                return false;
            }
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f90310b) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        if (this.f90309a) {
            super.scrollTo(i11, i12);
        }
    }

    public void setCanScroll(boolean z11) {
        this.f90309a = z11;
    }

    public void setNoTouch(boolean z11) {
        this.f90310b = z11;
    }

    public ImageViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90309a = true;
        this.f90310b = false;
    }
}
