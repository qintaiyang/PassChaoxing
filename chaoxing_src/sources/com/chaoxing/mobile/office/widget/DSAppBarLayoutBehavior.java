package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DSAppBarLayoutBehavior extends AppBarLayout.Behavior {
    /* renamed from: f */
    public final void m79657f(int dy2, AppBarLayout child, View target, int type) {
        if (type == 1) {
            int topAndBottomOffset = getTopAndBottomOffset();
            if ((dy2 >= 0 || topAndBottomOffset != 0) && (dy2 <= 0 || topAndBottomOffset != (-child.getTotalScrollRange()))) {
                return;
            }
            ViewCompat.stopNestedScroll(target, 1);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int dx2, int dy2, int[] consumed, int type) {
        super.onNestedPreScroll(coordinatorLayout, child, target, dx2, dy2, consumed, type);
        m79657f(dx2, child, target, type);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout parent, AppBarLayout child, View directTargetChild, View target, int nestedScrollAxes, int type) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        m79656e(child);
        return super.onStartNestedScroll(parent, child, directTargetChild, target, nestedScrollAxes, type);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target, int type) {
        super.onStopNestedScroll(coordinatorLayout, abl, target, type);
    }

    public DSAppBarLayoutBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public final Field m79652a() throws NoSuchFieldException {
        try {
            return getClass().getSuperclass().getSuperclass().getDeclaredField("mFlingRunnable");
        } catch (NoSuchFieldException unused) {
            return getClass().getSuperclass().getSuperclass().getSuperclass().getDeclaredField("flingRunnable");
        }
    }

    /* renamed from: b */
    public final Field m79653b() throws NoSuchFieldException {
        try {
            return getClass().getSuperclass().getSuperclass().getDeclaredField("mScroller");
        } catch (NoSuchFieldException unused) {
            return getClass().getSuperclass().getSuperclass().getSuperclass().getDeclaredField("scroller");
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, AppBarLayout child, MotionEvent ev2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (ev2.getActionMasked() == 0) {
            m79656e(child);
        }
        return super.onInterceptTouchEvent(parent, child, ev2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        super.onNestedScroll(coordinatorLayout, child, target, dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, type);
        m79657f(dyUnconsumed, child, target, type);
    }

    /* renamed from: e */
    public void m79656e(AppBarLayout appBarLayout) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field fieldM79652a = m79652a();
            Field fieldM79653b = m79653b();
            fieldM79652a.setAccessible(true);
            fieldM79653b.setAccessible(true);
            Runnable runnable = (Runnable) fieldM79652a.get(this);
            OverScroller overScroller = (OverScroller) fieldM79653b.get(this);
            if (runnable != null) {
                appBarLayout.removeCallbacks(runnable);
                fieldM79652a.set(this, null);
            }
            if (overScroller != null && !overScroller.isFinished()) {
                overScroller.abortAnimation();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
