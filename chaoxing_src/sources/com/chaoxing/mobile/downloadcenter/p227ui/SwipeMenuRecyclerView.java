package com.chaoxing.mobile.downloadcenter.p227ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SwipeMenuRecyclerView extends RecyclerView {
    public SwipeMenuRecyclerView(Context context) {
        super(context);
    }

    public SwipeMenuRecyclerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    @Nullable
    /* renamed from: c */
    private View m46534c(int x11, int y11) {
        Rect rect = new Rect();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0) {
                childAt.getHitRect(rect);
                if (rect.contains(x11, y11)) {
                    return childAt;
                }
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public final SwipeLeftDeleteItem m46536b(View view) {
        if (view instanceof SwipeLeftDeleteItem) {
            return (SwipeLeftDeleteItem) view;
        }
        return null;
    }

    public SwipeMenuRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Nullable
    /* renamed from: a */
    public final SwipeLeftDeleteItem m46535a() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            SwipeLeftDeleteItem swipeLeftDeleteItemM46536b = m46536b(getChildAt(i11));
            if (swipeLeftDeleteItemM46536b != null && swipeLeftDeleteItemM46536b.m46529k()) {
                return swipeLeftDeleteItemM46536b;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        int actionMasked = ev2.getActionMasked();
        if (actionMasked == 0) {
            int x11 = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            SwipeLeftDeleteItem swipeLeftDeleteItemM46535a = m46535a();
            if (swipeLeftDeleteItemM46535a != null && swipeLeftDeleteItemM46535a != m46534c(x11, y11)) {
                swipeLeftDeleteItemM46535a.m46524f();
                return false;
            }
        } else if (actionMasked == 5) {
            return false;
        }
        return super.dispatchTouchEvent(ev2);
    }
}
