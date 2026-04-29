package com.android.common.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CircleProgressBar extends ProgressBar {
    private int bgCircleColor;
    private int borderWidth;
    private Paint mPaint;
    private RectF oval;
    private int progressColor;
    private int startAngle;
    private int sweepAngle;

    public CircleProgressBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.startAngle = 0;
        this.sweepAngle = 45;
        this.borderWidth = 2;
        init();
    }

    private void drawBgCircle(Canvas canvas, RectF oval) {
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setColor(this.bgCircleColor);
        this.mPaint.setStrokeWidth(this.borderWidth);
        canvas.save();
        canvas.drawArc(oval, 0.0f, 360.0f, false, this.mPaint);
        canvas.restore();
        resetPaint();
    }

    private void drawProgress(Canvas canvas, RectF oval) {
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setColor(this.progressColor);
        this.mPaint.setStrokeWidth(this.borderWidth);
        canvas.save();
        canvas.drawArc(oval, this.startAngle, this.sweepAngle, false, this.mPaint);
        canvas.restore();
        resetPaint();
    }

    private void init() {
        this.bgCircleColor = Color.rgb(135, 138, 140);
        this.progressColor = Color.rgb(255, 255, 255);
        this.borderWidth = (int) C6514d.m23592a(getContext(), this.borderWidth);
        this.oval = new RectF();
        initPaint();
    }

    private void initPaint() {
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(0);
        this.mPaint.setDither(true);
        this.mPaint.setFilterBitmap(true);
    }

    private void resetPaint() {
        this.mPaint.reset();
        initPaint();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        this.oval.set(this.borderWidth + getPaddingLeft(), this.borderWidth + getPaddingTop(), (getWidth() - this.borderWidth) - getPaddingRight(), (getHeight() - this.borderWidth) - getPaddingBottom());
        drawBgCircle(canvas, this.oval);
        drawProgress(canvas, this.oval);
        this.startAngle += 10;
        postInvalidateDelayed(30L);
        this.startAngle %= 360;
    }

    public CircleProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.startAngle = 0;
        this.sweepAngle = 45;
        this.borderWidth = 2;
        init();
    }

    public CircleProgressBar(Context context) {
        super(context);
        this.startAngle = 0;
        this.sweepAngle = 45;
        this.borderWidth = 2;
        init();
    }
}
