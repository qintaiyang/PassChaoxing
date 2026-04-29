package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveDragLayout extends RelativeLayout {

    /* renamed from: a */
    public boolean f58751a;

    /* renamed from: b */
    public final ViewDragHelper f58752b;

    /* renamed from: c */
    public View f58753c;

    /* renamed from: d */
    public boolean f58754d;

    /* renamed from: e */
    public float f58755e;

    /* renamed from: f */
    public float f58756f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveDragLayout$b */
    public final class C16464b extends ViewDragHelper.Callback {
        public C16464b() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View child, int left, int dx2) {
            int paddingLeft = LiveDragLayout.this.getPaddingLeft();
            return Math.min(Math.max(left, paddingLeft), LiveDragLayout.this.getWidth() - LiveDragLayout.this.f58753c.getWidth());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View child, int top2, int dy2) {
            int paddingTop = LiveDragLayout.this.getPaddingTop();
            return Math.min(Math.max(top2, paddingTop), LiveDragLayout.this.getHeight() - LiveDragLayout.this.f58753c.getHeight());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View child) {
            return LiveDragLayout.this.getMeasuredWidth() - child.getMeasuredWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View child) {
            return LiveDragLayout.this.getMeasuredHeight() - child.getMeasuredHeight();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int pointerId) {
            return child == LiveDragLayout.this.f58753c;
        }
    }

    public LiveDragLayout(Context context) {
        this(context, null);
    }

    public LiveDragLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public boolean m63779b() {
        return this.f58751a;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f58751a) {
            int actionMasked = MotionEventCompat.getActionMasked(ev2);
            if (actionMasked == 3 || actionMasked == 1) {
                this.f58752b.cancel();
                this.f58754d = false;
            } else {
                if (actionMasked == 0) {
                    this.f58755e = ev2.getX();
                    this.f58756f = ev2.getY();
                }
                if (this.f58755e <= this.f58753c.getLeft() || this.f58755e >= this.f58753c.getRight() || this.f58756f <= this.f58753c.getTop() || this.f58756f >= this.f58753c.getBottom()) {
                    this.f58754d = false;
                } else {
                    this.f58754d = this.f58752b.shouldInterceptTouchEvent(ev2);
                }
            }
        } else {
            this.f58754d = super.onInterceptTouchEvent(ev2);
        }
        return this.f58754d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (!this.f58751a || !this.f58754d) {
            return false;
        }
        this.f58752b.processTouchEvent(ev2);
        return true;
    }

    public void setDragEnable(boolean dragEnable) {
        this.f58751a = dragEnable;
    }

    public void setDragView(View dragView) {
        this.f58753c = dragView;
    }

    public LiveDragLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f58755e = 0.0f;
        this.f58756f = 0.0f;
        this.f58752b = ViewDragHelper.create(this, 1.0f, new C16464b());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f58752b.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }
}
