package com.chaoxing.mobile.player.course.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.customview.widget.ViewDragHelper;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EventDragView extends RelativeLayout {

    /* renamed from: a */
    public ViewDragHelper f75683a;

    /* renamed from: b */
    public View f75684b;

    /* renamed from: c */
    public boolean f75685c;

    /* renamed from: d */
    public float f75686d;

    /* renamed from: e */
    public float f75687e;

    /* renamed from: f */
    public boolean f75688f;

    /* renamed from: g */
    public int f75689g;

    /* renamed from: h */
    public int f75690h;

    /* renamed from: i */
    public int f75691i;

    /* renamed from: j */
    public int f75692j;

    /* renamed from: k */
    public int f75693k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.EventDragView$a */
    public class C20580a extends ViewDragHelper.Callback {
        public C20580a() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View child, int left, int dx2) {
            int paddingLeft = EventDragView.this.getPaddingLeft();
            return Math.min(Math.max(left, paddingLeft), (EventDragView.this.getWidth() - EventDragView.this.f75684b.getWidth()) - paddingLeft);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View child, int top2, int dy2) {
            View viewFindViewById;
            int paddingTop = EventDragView.this.getPaddingTop();
            int height = (EventDragView.this.getHeight() - EventDragView.this.f75684b.getHeight()) - paddingTop;
            if (EventDragView.this.f75688f && (viewFindViewById = EventDragView.this.findViewById(C8207R.id.fl_video)) != null) {
                height = viewFindViewById.getHeight() - EventDragView.this.f75684b.getHeight();
            }
            return Math.min(Math.max(top2, paddingTop), height);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            EventDragView eventDragView = EventDragView.this;
            eventDragView.f75689g = eventDragView.f75684b.getLeft();
            EventDragView eventDragView2 = EventDragView.this;
            eventDragView2.f75690h = eventDragView2.f75684b.getRight();
            EventDragView eventDragView3 = EventDragView.this;
            eventDragView3.f75691i = eventDragView3.f75684b.getTop();
            EventDragView eventDragView4 = EventDragView.this;
            eventDragView4.f75692j = eventDragView4.f75684b.getBottom();
            Log.d("dragView_release", "x_" + xvel + "y_" + yvel);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int pointerId) {
            return EventDragView.this.f75685c && child == EventDragView.this.f75684b;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View child) {
            return EventDragView.this.getMeasuredWidth() - child.getMeasuredWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View child) {
            return child.getMeasuredHeight();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeDragStarted(int edgeFlags, int pointerId) {
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f75683a.continueSettling(true)) {
            invalidate();
        }
    }

    public int getB() {
        return this.f75692j;
    }

    public int getL() {
        return this.f75689g;
    }

    public int getR() {
        return this.f75690h;
    }

    public int getT() {
        return this.f75691i;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        return this.f75683a.shouldInterceptTouchEvent(event);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        if (this.f75693k != 1) {
            super.onLayout(changed, l11, t11, r11, b11);
        }
    }

    public void setDragAble(boolean dragAble) {
        this.f75685c = dragAble;
    }

    public void setIsMove(int isMove) {
        this.f75693k = isMove;
    }

    public void setPortrait(boolean portrait) {
        this.f75688f = portrait;
    }

    public EventDragView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f75685c = false;
        this.f75688f = false;
        this.f75693k = -1;
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(this, 1.0f, new C20580a());
        this.f75683a = viewDragHelperCreate;
        viewDragHelperCreate.setEdgeTrackingEnabled(1);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f75684b = findViewById(C8207R.id.event_window);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int i11;
        if (event.getAction() == 2) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        this.f75693k = i11;
        this.f75683a.processTouchEvent(event);
        return true;
    }
}
