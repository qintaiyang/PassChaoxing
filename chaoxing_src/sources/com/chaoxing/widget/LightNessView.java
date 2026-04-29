package com.chaoxing.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LightNessView extends View {
    private int D_H;
    private int D_W;
    private int progressColor;
    private Paint progressPaint;
    private int progressWidth;
    private Paint thumbPaint;

    public LightNessView(Context context) {
        this(context, null);
    }

    public LightNessView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private Paint createPaint() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        return paint;
    }

    private void drawBg(Canvas canvas) {
        Rect rect = new Rect(0, 0, this.D_W, this.D_H);
        this.progressPaint.setColor(-7829368);
        canvas.drawRect(rect, this.progressPaint);
    }

    private void drawProgress(Canvas canvas) {
        Rect rect = new Rect(0, 0, this.D_W, this.D_H);
        this.progressPaint.setColor(-16776961);
        canvas.drawRect(rect, this.progressPaint);
    }

    public LightNessView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.D_H = 20;
        this.D_W = 20;
        initConfig(attrs);
    }

    private void initConfig(AttributeSet attrs) {
        Paint paintCreatePaint = createPaint();
        this.progressPaint = paintCreatePaint;
        paintCreatePaint.setStrokeWidth(2.0f);
        this.progressPaint.setColor(-16776961);
        Paint paintCreatePaint2 = createPaint();
        this.thumbPaint = paintCreatePaint2;
        paintCreatePaint2.setColor(-1);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.D_H = h11;
        this.D_W = w11;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event);
    }

    private void drawThumb(Canvas canvas) {
    }
}
