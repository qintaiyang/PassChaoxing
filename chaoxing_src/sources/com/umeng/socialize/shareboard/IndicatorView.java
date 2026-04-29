package com.umeng.socialize.shareboard;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class IndicatorView extends View {
    private int mIndicatorMargin;
    private int mIndicatorWidth;
    private float mLeftPosition;
    private Paint mNormalPaint;
    private int mPageCount;
    private Paint mSelectPaint;
    private int mSelectPosition;

    public IndicatorView(Context context) {
        super(context);
    }

    public void setIndicator(int i11, int i12) {
        this.mIndicatorMargin = dip2px(i12);
        this.mIndicatorWidth = dip2px(i11);
    }

    public IndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setIndicatorColor(int i11, int i12) {
        Paint paint = new Paint();
        this.mSelectPaint = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mSelectPaint.setAntiAlias(true);
        this.mSelectPaint.setColor(i12);
        Paint paint2 = new Paint();
        this.mNormalPaint = paint2;
        paint2.setStyle(style);
        this.mNormalPaint.setAntiAlias(true);
        this.mNormalPaint.setColor(i11);
    }

    public void setPageCount(int i11) {
        this.mPageCount = i11;
        invalidate();
    }

    public void setSelectedPosition(int i11) {
        this.mSelectPosition = i11;
        invalidate();
    }

    public IndicatorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    private int measureHeight(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = getPaddingTop() + getPaddingBottom() + (this.mIndicatorWidth * 2);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(paddingTop, size);
        }
        return paddingTop;
    }

    private int measureWidth(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i12 = this.mIndicatorWidth;
        int i13 = this.mPageCount;
        int i14 = paddingLeft + (i12 * i13 * 2) + (this.mIndicatorMargin * (i13 - 1));
        this.mLeftPosition = ((getMeasuredWidth() - i14) / 2.0f) + getPaddingLeft();
        if (mode == 1073741824) {
            return Math.max(i14, size);
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i14, size);
        }
        return i14;
    }

    public int dip2px(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint;
        super.onDraw(canvas);
        if (this.mSelectPaint != null && this.mNormalPaint != null) {
            float f11 = this.mLeftPosition + this.mIndicatorWidth;
            for (int i11 = 0; i11 < this.mPageCount; i11++) {
                int i12 = this.mIndicatorWidth;
                float f12 = i12;
                float f13 = i12;
                if (i11 == this.mSelectPosition) {
                    paint = this.mSelectPaint;
                } else {
                    paint = this.mNormalPaint;
                }
                canvas.drawCircle(f11, f12, f13, paint);
                f11 += this.mIndicatorMargin + (this.mIndicatorWidth * 2);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        setMeasuredDimension(measureWidth(i11), measureHeight(i12));
    }

    @TargetApi(21)
    public IndicatorView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }
}
