package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DispatchViewPager extends ViewPager {

    /* renamed from: a */
    public float f100296a;

    /* renamed from: b */
    public float f100297b;

    /* renamed from: c */
    public boolean f100298c;

    public DispatchViewPager(Context context) {
        super(context);
    }

    public DispatchViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f100298c) {
            return super.onInterceptTouchEvent(ev2);
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (this.f100298c) {
            return super.onTouchEvent(ev2);
        }
        return false;
    }

    /* renamed from: q */
    public boolean m106972q() {
        return this.f100298c;
    }

    public void setCanScroll(boolean canScroll) {
        this.f100298c = canScroll;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        int action = ev2.getAction();
        if (action != 0) {
            if (action != 2) {
                if (action == 3) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else if (Math.abs(ev2.getX() - this.f100296a) > Math.abs(ev2.getY() - this.f100297b) || Math.abs(ev2.getY() - this.f100297b) >= 5.0f) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else {
            this.f100296a = ev2.getX();
            this.f100297b = ev2.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev2);
    }
}
