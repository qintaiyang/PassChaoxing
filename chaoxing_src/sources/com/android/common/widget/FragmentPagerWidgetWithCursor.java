package com.android.common.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Scroller;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FragmentPagerWidgetWithCursor extends FragmentPagerWidget {
    private int cursorWidth;
    private int cursorX;
    private int line_height;
    private Scroller mScroller;
    private int oldIndex;
    private Paint paintBgLine;
    private Paint paintCursorLine;

    public FragmentPagerWidgetWithCursor(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.cursorWidth = 0;
        this.cursorX = 0;
        this.oldIndex = -1;
    }

    private Paint createPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStrokeWidth(this.line_height);
        return paint;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            this.cursorX = this.mScroller.getCurrX();
            postInvalidate();
        }
    }

    public void moveCursor(final int newIndex) {
        this.mScroller.abortAnimation();
        if (newIndex == 0 || newIndex == getChildCount() - 1) {
            return;
        }
        int i11 = this.oldIndex;
        if (i11 != -1) {
            int viewLeft = getViewLeft(i11);
            int viewLeft2 = getViewLeft(newIndex);
            if (viewLeft != viewLeft2) {
                this.mScroller.startScroll(viewLeft, 0, viewLeft2 - viewLeft, 0, 300);
                postInvalidate();
            }
            this.oldIndex = newIndex;
            return;
        }
        this.oldIndex = newIndex;
        this.cursorX = getViewLeft(newIndex);
        C6335d.m22919d().mo22905d("FragmentPagerWidgetWithCursor", "moveCursor:cursorX:" + this.cursorX);
        postInvalidate();
    }

    private int getViewLeft(int index) {
        View childPagerViewAt = getChildPagerViewAt(index);
        if (childPagerViewAt == null) {
            return -1;
        }
        return childPagerViewAt.getLeft();
    }

    @Override // com.android.common.widget.FragmentPagerWidget
    public void initPagerWidget() {
        super.initPagerWidget();
        this.mScroller = new Scroller(getContext());
        this.line_height = (int) C6514d.m23592a(getContext(), 1.0f);
        this.paintBgLine = createPaint();
        this.paintCursorLine = createPaint();
        this.paintBgLine.setColor(-2960686);
        this.paintCursorLine.setColor(-8610503);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float height = getHeight() - this.line_height;
        canvas.drawLine(0.0f, height, getWidth(), height, this.paintBgLine);
        if (this.cursorWidth > 0) {
            canvas.drawLine(this.cursorX, height, r0 + r8, height, this.paintCursorLine);
            C6335d.m22919d().mo22905d("FragmentPagerWidgetWithCursor", "onDraw:cursorX:" + this.cursorX);
        }
    }

    @Override // com.android.common.widget.FragmentPagerWidget, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
        if (this.cursorWidth == 0) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() == 0) {
                    int width = childAt.getWidth();
                    this.cursorWidth = width;
                    if (width > 0) {
                        break;
                    }
                }
            }
            this.cursorX = getViewLeft(this.mSelectedPager);
            C6335d.m22919d().mo22905d("FragmentPagerWidgetWithCursor", "onLayout:cursorX:" + this.cursorX);
        }
    }

    @Override // com.android.common.widget.FragmentPagerWidget, android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        this.cursorWidth = 0;
        this.oldIndex = -1;
        this.mScroller.abortAnimation();
    }

    @Override // com.android.common.widget.FragmentPagerWidget
    public void setCurrentPager(int index) {
        super.setCurrentPager(index);
        this.cursorX = getViewLeft(this.mSelectedPager);
        C6335d.m22919d().mo22905d("FragmentPagerWidgetWithCursor", "setCurrentPager:cursorX:" + this.cursorX);
        postInvalidate();
    }

    public FragmentPagerWidgetWithCursor(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.cursorWidth = 0;
        this.cursorX = 0;
        this.oldIndex = -1;
    }

    public FragmentPagerWidgetWithCursor(Context context) {
        super(context);
        this.cursorWidth = 0;
        this.cursorX = 0;
        this.oldIndex = -1;
    }
}
