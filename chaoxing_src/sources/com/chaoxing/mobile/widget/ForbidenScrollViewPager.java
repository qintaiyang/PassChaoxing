package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ForbidenScrollViewPager extends ViewPager {

    /* renamed from: d */
    public static final String f86293d = "ForbidenScrollViewPager";

    /* renamed from: a */
    public boolean f86294a;

    /* renamed from: b */
    public boolean f86295b;

    /* renamed from: c */
    public float f86296c;

    public ForbidenScrollViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86295b = false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (this.f86295b) {
            return false;
        }
        return super.onTouchEvent(ev2);
    }

    /* renamed from: q */
    public boolean m93755q() {
        return this.f86294a;
    }

    public void setExpenseOnTouch(boolean isExpenseOnTouch) {
        this.f86295b = isExpenseOnTouch;
    }

    public void setForbidenScroll(boolean isForbidenScroll) {
        this.f86294a = isForbidenScroll;
    }

    public ForbidenScrollViewPager(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        boolean z11;
        boolean z12;
        boolean z13;
        if (m93755q()) {
            return false;
        }
        int action = ev2.getAction();
        float x11 = ev2.getX();
        if (action != 0) {
            if (action == 2) {
                boolean z14 = true;
                if (getCurrentItem() == getAdapter().getCount() - 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                float f11 = 100;
                if (x11 - this.f86296c > f11) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (getCurrentItem() == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (this.f86296c - x11 <= f11) {
                    z14 = false;
                }
                if (z11 && z14) {
                    return false;
                }
                if (z13 && z12) {
                    return false;
                }
            }
        } else {
            this.f86296c = x11;
        }
        return super.onInterceptTouchEvent(ev2);
    }
}
