package com.chaoxing.bookshelf.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.fanzhou.C25727R;
import io.noties.markwon.image.C34306j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RoundProgressBar extends View {

    /* renamed from: k */
    public static final int f20741k = 0;

    /* renamed from: l */
    public static final int f20742l = 1;

    /* renamed from: a */
    public Paint f20743a;

    /* renamed from: b */
    public int f20744b;

    /* renamed from: c */
    public int f20745c;

    /* renamed from: d */
    public int f20746d;

    /* renamed from: e */
    public float f20747e;

    /* renamed from: f */
    public float f20748f;

    /* renamed from: g */
    public int f20749g;

    /* renamed from: h */
    public int f20750h;

    /* renamed from: i */
    public boolean f20751i;

    /* renamed from: j */
    public int f20752j;

    public RoundProgressBar(Context context) {
        this(context, null);
    }

    public synchronized int getMax() {
        return this.f20749g;
    }

    public synchronized int getProgress() {
        return this.f20750h;
    }

    public synchronized void setMax(int max) {
        if (max < 0) {
            throw new IllegalArgumentException("max not less than 0");
        }
        this.f20749g = max;
    }

    public synchronized void setProgress(int progress) {
        if (progress < 0) {
            throw new IllegalArgumentException("progress not less than 0");
        }
        int i11 = this.f20749g;
        if (progress > i11) {
            progress = i11;
        }
        if (progress <= i11) {
            this.f20750h = progress;
            postInvalidate();
        }
    }

    public RoundProgressBar(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m24342a(boolean textIsDisplayable) {
        this.f20751i = textIsDisplayable;
        postInvalidate();
    }

    public int getCricleColor() {
        return this.f20744b;
    }

    public int getCricleProgressColor() {
        return this.f20745c;
    }

    public float getRoundWidth() {
        return this.f20748f;
    }

    public int getTextColor() {
        return this.f20746d;
    }

    public float getTextSize() {
        return this.f20747e;
    }

    public void setCricleColor(int cricleColor) {
        this.f20744b = cricleColor;
    }

    public void setCricleProgressColor(int cricleProgressColor) {
        this.f20745c = cricleProgressColor;
    }

    public void setRoundWidth(float roundWidth) {
        this.f20748f = roundWidth;
    }

    public void setTextColor(int textColor) {
        this.f20746d = textColor;
    }

    public void setTextSize(float textSize) {
        this.f20747e = textSize;
    }

    public RoundProgressBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f20743a = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.RoundProgressBar);
        this.f20744b = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.RoundProgressBar_roundColor, 0);
        this.f20745c = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.RoundProgressBar_roundProgressColor, -16711936);
        this.f20746d = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.RoundProgressBar_textColor, -16711936);
        this.f20747e = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.RoundProgressBar_textSize, 15.0f);
        this.f20748f = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.RoundProgressBar_roundWidth, 5.0f);
        this.f20749g = typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.RoundProgressBar_max, 100);
        this.f20751i = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.RoundProgressBar_textIsDisplayable, true);
        this.f20752j = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.RoundProgressBar_style, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float f11 = width;
        int i11 = (int) (f11 - (this.f20748f / 2.0f));
        this.f20743a.setColor(this.f20744b);
        Paint paint = this.f20743a;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f20743a.setStrokeWidth(this.f20748f);
        this.f20743a.setAntiAlias(true);
        canvas.drawCircle(f11, f11, i11, this.f20743a);
        this.f20743a.setStrokeWidth(0.0f);
        this.f20743a.setColor(this.f20746d);
        this.f20743a.setTextSize(this.f20747e);
        this.f20743a.setTypeface(Typeface.DEFAULT_BOLD);
        int i12 = (int) ((this.f20750h / this.f20749g) * 100.0f);
        float fMeasureText = this.f20743a.measureText(i12 + C34306j.f129810a);
        if (this.f20751i && i12 != 0 && this.f20752j == 0) {
            canvas.drawText(i12 + C34306j.f129810a, f11 - (fMeasureText / 2.0f), f11 + (this.f20747e / 2.0f), this.f20743a);
        }
        this.f20743a.setStrokeWidth(this.f20748f);
        this.f20743a.setColor(this.f20745c);
        float f12 = width - i11;
        float f13 = width + i11;
        RectF rectF = new RectF(f12, f12, f13, f13);
        int i13 = this.f20752j;
        if (i13 != 0) {
            if (i13 == 1) {
                this.f20743a.setStyle(Paint.Style.FILL_AND_STROKE);
                if (this.f20750h != 0) {
                    canvas.drawArc(rectF, 0.0f, (r0 * 360) / this.f20749g, true, this.f20743a);
                    return;
                }
                return;
            }
            return;
        }
        this.f20743a.setStyle(style);
        canvas.drawArc(rectF, 270.0f, (this.f20750h * 360) / this.f20749g, false, this.f20743a);
    }
}
