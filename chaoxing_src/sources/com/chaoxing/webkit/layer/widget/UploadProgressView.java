package com.chaoxing.webkit.layer.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.chaoxing.mobile.fanya.view.WheelView;
import io.noties.markwon.image.C34306j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UploadProgressView extends View {

    /* renamed from: k */
    public static final float f95618k = -90.0f;

    /* renamed from: l */
    public static final float f95619l = 360.0f;

    /* renamed from: a */
    public RectF f95620a;

    /* renamed from: b */
    public Paint f95621b;

    /* renamed from: c */
    public long f95622c;

    /* renamed from: d */
    public float f95623d;

    /* renamed from: e */
    public String f95624e;

    /* renamed from: f */
    public String f95625f;

    /* renamed from: g */
    public float f95626g;

    /* renamed from: h */
    public String f95627h;

    /* renamed from: i */
    public String f95628i;

    /* renamed from: j */
    public boolean f95629j;

    public UploadProgressView(Context context) {
        this(context, null);
    }

    public UploadProgressView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m102842a(Canvas canvas) {
        this.f95621b.setPathEffect(null);
        this.f95621b.setStyle(Paint.Style.FILL);
        this.f95621b.setColor(Color.parseColor(this.f95628i));
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredWidth() / 2.0f, (getMeasuredWidth() - this.f95623d) / 2.0f, this.f95621b);
    }

    /* renamed from: b */
    public final void m102843b(Canvas canvas) {
        this.f95621b.setStyle(Paint.Style.STROKE);
        this.f95621b.setColor(Color.parseColor(this.f95624e));
        canvas.drawArc(this.f95620a, 0.0f, 360.0f, false, this.f95621b);
    }

    /* renamed from: c */
    public final void m102844c(Canvas canvas) {
        Canvas canvas2;
        long j11 = this.f95622c;
        this.f95621b.setStrokeCap(Paint.Cap.ROUND);
        this.f95621b.setStrokeWidth(this.f95623d);
        this.f95621b.setStyle(Paint.Style.STROKE);
        this.f95621b.setColor(Color.parseColor(this.f95625f));
        if (j11 <= 0) {
            canvas.drawPoint(getMeasuredWidth() / 2.0f, this.f95623d / 2.0f, this.f95621b);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawArc(this.f95620a, -90.0f, (j11 / 100.0f) * 360.0f, false, this.f95621b);
        }
        m102845d(canvas2, j11);
    }

    /* renamed from: d */
    public final void m102845d(Canvas canvas, long progress) {
        this.f95621b.setStyle(Paint.Style.FILL);
        this.f95621b.setTextSize(this.f95626g);
        this.f95621b.setColor(Color.parseColor(this.f95627h));
        this.f95621b.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetricsInt fontMetricsInt = this.f95621b.getFontMetricsInt();
        String str = progress + C34306j.f129810a;
        float fCenterX = this.f95620a.centerX();
        RectF rectF = this.f95620a;
        canvas.drawText(str, fCenterX, (((rectF.bottom + rectF.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2.0f, this.f95621b);
    }

    /* renamed from: e */
    public final void m102846e() {
        this.f95620a = new RectF();
        Paint paint = new Paint();
        this.f95621b = paint;
        paint.setAntiAlias(true);
    }

    /* renamed from: f */
    public boolean m102847f() {
        return this.f95629j;
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        this.f95620a.set(getPaddingLeft() + (this.f95623d / 2.0f), getPaddingTop() + (this.f95623d / 2.0f), (getMeasuredWidth() - getPaddingRight()) - (this.f95623d / 2.0f), (getMeasuredHeight() - getPaddingBottom()) - (this.f95623d / 2.0f));
    }

    public void setBackgroundColor(String color) {
        this.f95628i = color;
    }

    public void setOuterColor(String outerColor) {
        this.f95624e = outerColor;
    }

    public void setOuterProgressColor(String progressColor) {
        this.f95625f = progressColor;
    }

    public void setOuterWidth(float width) {
        this.f95623d = width;
    }

    public void setProgress(long progress) {
        if (progress == this.f95622c) {
            this.f95629j = false;
            return;
        }
        this.f95622c = progress;
        invalidate();
        this.f95629j = true;
    }

    public void setProgressTextColor(String color) {
        this.f95627h = color;
    }

    public void setProgressTextSize(float textSize) {
        this.f95626g = textSize;
    }

    public UploadProgressView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95623d = 5.0f;
        this.f95624e = "#00000000";
        this.f95625f = WheelView.f45509w;
        this.f95626g = 20.0f;
        this.f95627h = "#FFFFFF";
        this.f95628i = "#70000000";
        m102846e();
    }

    /* renamed from: g */
    public void m102848g() {
        postInvalidate();
        this.f95622c = 0L;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m102842a(canvas);
        m102843b(canvas);
        m102844c(canvas);
        canvas.restore();
    }
}
