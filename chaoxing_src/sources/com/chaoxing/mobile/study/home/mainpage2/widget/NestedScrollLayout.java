package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NestedScrollLayout extends FrameLayout implements NestedScrollingParent2 {

    /* renamed from: g */
    public static final int f83380g = 0;

    /* renamed from: h */
    public static final int f83381h = 1;

    /* renamed from: a */
    public View f83382a;

    /* renamed from: b */
    public View f83383b;

    /* renamed from: c */
    public int f83384c;

    /* renamed from: d */
    public NestedScrollingParentHelper f83385d;

    /* renamed from: e */
    public NestedScrollingChildHelper f83386e;

    /* renamed from: f */
    public int f83387f;

    public NestedScrollLayout(Context context) {
        this(context, null);
    }

    public NestedScrollLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m90305a() {
        if (this.f83387f == 0) {
            scrollTo(0, 0);
        } else {
            scrollTo(0, this.f83384c);
        }
    }

    /* renamed from: b */
    public void m90306b() {
        if (this.f83387f == 0) {
            scrollTo(0, -this.f83384c);
        } else {
            scrollTo(0, 0);
        }
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f83385d.getNestedScrollAxes();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        View view = this.f83382a;
        if (view == null || this.f83383b == null) {
            super.onLayout(changed, left, top2, right, bottom);
            return;
        }
        int measuredHeight = view.getMeasuredHeight();
        this.f83384c = measuredHeight;
        if (this.f83387f == 0) {
            this.f83382a.layout(left, -measuredHeight, right, 0);
            this.f83383b.layout(left, 0, right, bottom);
        } else {
            this.f83382a.layout(left, 0, right, measuredHeight);
            View view2 = this.f83383b;
            int i11 = this.f83384c;
            view2.layout(left, i11, right, bottom + i11);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View target, float velocityX, float velocityY, boolean consumed) {
        return this.f83386e.dispatchNestedFling(velocityX, velocityY, consumed);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View target, float velocityX, float velocityY) {
        return this.f83386e.dispatchNestedPreFling(velocityX, velocityY);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull View target, int dx2, int dy2, @NonNull int[] consumed, int type) {
        int i11;
        View view = this.f83382a;
        if (view == null || view.getVisibility() != 0) {
            this.f83386e.dispatchNestedPreScroll(dx2, dy2, consumed, null, type);
            return;
        }
        if (dy2 > 0) {
            if (this.f83386e.dispatchNestedPreScroll(dx2, dy2, consumed, null, type)) {
                return;
            }
            int scrollY = getScrollY();
            if (this.f83387f == 0) {
                if (scrollY >= 0 || scrollY < (-this.f83384c)) {
                    return;
                }
                int iMin = Math.min(dy2, -scrollY);
                scrollBy(0, iMin);
                consumed[1] = iMin;
                return;
            }
            if (scrollY < 0 || scrollY >= (i11 = this.f83384c)) {
                return;
            }
            int iMin2 = Math.min(dy2, i11 - scrollY);
            scrollBy(0, iMin2);
            consumed[1] = iMin2;
            return;
        }
        if (this.f83386e.dispatchNestedPreScroll(dx2, dy2, consumed, new int[2], type)) {
            return;
        }
        int scrollY2 = getScrollY();
        if (this.f83387f != 0) {
            if (scrollY2 <= 0 || scrollY2 > this.f83384c) {
                return;
            }
            int iMax = Math.max(dy2, -scrollY2);
            scrollBy(0, iMax);
            consumed[1] = iMax;
            return;
        }
        if (scrollY2 <= 0) {
            int i12 = this.f83384c;
            if (scrollY2 > (-i12)) {
                int iMax2 = Math.max(dy2, (-i12) - scrollY2);
                scrollBy(0, iMax2);
                consumed[1] = iMax2;
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        this.f83386e.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, new int[2], type);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NonNull View child, @NonNull View target, int axes, int type) {
        this.f83385d.onNestedScrollAccepted(child, target, axes, type);
        this.f83386e.startNestedScroll(axes, type);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@NonNull View child, @NonNull View target, int axes, int type) {
        return (axes & 2) != 0;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NonNull View child, int type) {
        this.f83385d.onStopNestedScroll(child, type);
        this.f83386e.stopNestedScroll(type);
    }

    public void setMode(int scrollMode) {
        this.f83387f = scrollMode;
    }

    public NestedScrollLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83387f = 0;
        this.f83385d = new NestedScrollingParentHelper(this);
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(this);
        this.f83386e = nestedScrollingChildHelper;
        nestedScrollingChildHelper.setNestedScrollingEnabled(true);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() == 2) {
            this.f83382a = getChildAt(0);
            this.f83383b = getChildAt(1);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        View view = this.f83382a;
        if (view != null) {
            this.f83384c = view.getMeasuredHeight();
        }
    }
}
