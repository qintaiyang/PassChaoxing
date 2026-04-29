package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AppBarLayoutBehavior extends AppBarLayout.Behavior {

    /* renamed from: c */
    public static final String f82181c = "CustomAppbarLayoutBehavior";

    /* renamed from: d */
    public static final int f82182d = 1;

    /* renamed from: a */
    public boolean f82183a;

    /* renamed from: b */
    public boolean f82184b;

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, AppBarLayout child, MotionEvent ev2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        this.f82184b = false;
        if (this.f82183a) {
            this.f82184b = true;
        }
        if (ev2.getActionMasked() == 0) {
            m88795e(child);
        }
        return super.onInterceptTouchEvent(parent, child, ev2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        if (this.f82184b) {
            return;
        }
        super.onNestedScroll(coordinatorLayout, child, target, dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, type);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int dx2, int dy2, int[] consumed, int type) {
        if (type == 1) {
            this.f82183a = true;
        }
        if (this.f82184b) {
            return;
        }
        super.onNestedPreScroll(coordinatorLayout, child, target, dx2, dy2, consumed, type);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout parent, AppBarLayout child, View directTargetChild, View target, int nestedScrollAxes, int type) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        m88795e(child);
        return super.onStartNestedScroll(parent, child, directTargetChild, target, nestedScrollAxes, type);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target, int type) {
        super.onStopNestedScroll(coordinatorLayout, abl, target, type);
        this.f82183a = false;
        this.f82184b = false;
    }

    public AppBarLayoutBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    private Field m88793a() throws NoSuchFieldException {
        try {
            return getClass().getSuperclass().getSuperclass().getDeclaredField("mFlingRunnable");
        } catch (NoSuchFieldException unused) {
            return getClass().getSuperclass().getSuperclass().getSuperclass().getDeclaredField("flingRunnable");
        }
    }

    /* renamed from: b */
    private Field m88794b() throws NoSuchFieldException {
        try {
            return getClass().getSuperclass().getSuperclass().getDeclaredField("mScroller");
        } catch (NoSuchFieldException unused) {
            return getClass().getSuperclass().getSuperclass().getSuperclass().getDeclaredField("scroller");
        }
    }

    /* renamed from: e */
    private void m88795e(AppBarLayout appBarLayout) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field fieldM88793a = m88793a();
            Field fieldM88794b = m88794b();
            fieldM88793a.setAccessible(true);
            fieldM88794b.setAccessible(true);
            Runnable runnable = (Runnable) fieldM88793a.get(this);
            OverScroller overScroller = (OverScroller) fieldM88794b.get(this);
            if (runnable != null) {
                appBarLayout.removeCallbacks(runnable);
                fieldM88793a.set(this, null);
            }
            if (overScroller != null && !overScroller.isFinished()) {
                overScroller.abortAnimation();
            }
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
        }
    }
}
