package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CustomViewPager extends ViewPager {

    /* renamed from: a */
    public boolean f38554a;

    /* renamed from: b */
    public int f38555b;

    public CustomViewPager(Context context) {
        super(context);
        this.f38554a = true;
        this.f38555b = 0;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent even) {
        if (!this.f38554a) {
            return false;
        }
        if (even.getAction() != 0 && Math.abs(((int) even.getX()) - this.f38555b) > 10) {
            return true;
        }
        this.f38555b = (int) even.getX();
        return super.onInterceptTouchEvent(even);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (this.f38554a) {
            return super.onTouchEvent(ev2);
        }
        return false;
    }

    public void setEnableScroll(boolean enableScroll) {
        this.f38554a = enableScroll;
    }

    public CustomViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f38554a = true;
        this.f38555b = 0;
    }
}
