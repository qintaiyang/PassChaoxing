package com.chaoxing.fanya.aphone.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import h80.C33605b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CircleProgressBar extends View {

    /* renamed from: a */
    public Paint f23491a;

    /* renamed from: b */
    public Paint f23492b;

    /* renamed from: c */
    public Paint f23493c;

    /* renamed from: d */
    public int f23494d;

    /* renamed from: e */
    public int f23495e;

    /* renamed from: f */
    public int f23496f;

    /* renamed from: g */
    public int f23497g;

    /* renamed from: h */
    public Context f23498h;

    public CircleProgressBar(Context context) {
        this(context, null);
    }

    public CircleProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f23496f = 100;
        this.f23497g = 0;
        this.f23498h = context;
        Paint paint = new Paint();
        this.f23491a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f23491a.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f23492b = paint2;
        paint2.setAntiAlias(true);
        this.f23492b.setColor(-6710887);
        setBackgroundResource(0);
        Paint paint3 = new Paint();
        this.f23493c = paint3;
        paint3.setAntiAlias(true);
        this.f23493c.setColor(-13061982);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f11;
        super.onDraw(canvas);
        if (getLayerType() != 1) {
            setLayerType(1, null);
        }
        int i11 = (int) ((this.f23494d * ((this.f23497g * 1.0f) / this.f23496f)) + 0.5d);
        this.f23491a.setColor(Color.parseColor("#F4F7F9"));
        this.f23491a.setShadowLayer(C33605b.m135900a(this.f23498h, 5.0d), 0.0f, C33605b.m135900a(this.f23498h, -1.0d), Color.parseColor("#00E183"));
        if (i11 > C33605b.m135900a(this.f23498h, 10.0d) || i11 <= C33605b.m135900a(this.f23498h, 1.0d)) {
            f11 = 1.0f;
            if (i11 > C33605b.m135900a(this.f23498h, 1.0d)) {
                canvas.drawRoundRect(new RectF(C33605b.m135900a(this.f23498h, 2.0d), 0.0f, i11 - C33605b.m135900a(this.f23498h, 3.0d), C33605b.m135900a(this.f23498h, 10.0d)), C33605b.m135900a(this.f23498h, 10.0d) / 2, C33605b.m135900a(this.f23498h, 10.0d) / 2, this.f23491a);
            }
        } else {
            f11 = 1.0f;
            canvas.drawRoundRect(new RectF(C33605b.m135900a(this.f23498h, 2.0d), 0.0f, i11 - C33605b.m135900a(this.f23498h, 3.0d), C33605b.m135900a(this.f23498h, 10.0d)), i11 / 2, C33605b.m135900a(this.f23498h, 10.0d) / 2, this.f23491a);
        }
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, i11, C33605b.m135900a(this.f23498h, 10.0d) / 2), 0.0f, 0.0f, this.f23491a);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, this.f23494d, C33605b.m135900a(this.f23498h, 10.0d)), C33605b.m135900a(this.f23498h, 10.0d) / 2, C33605b.m135900a(this.f23498h, 10.0d) / 2, this.f23492b);
        this.f23493c.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, C33605b.m135900a(this.f23498h, 10.0d), new int[]{Color.parseColor("#00E183"), Color.parseColor("#00C674")}, new float[]{0.4f, 1.0f}, Shader.TileMode.CLAMP));
        int iM135900a = (int) ((this.f23494d * ((this.f23497g * f11) / this.f23496f)) + 0.5d);
        if (iM135900a <= C33605b.m135900a(this.f23498h, 10.0d) && iM135900a > C33605b.m135900a(this.f23498h, 1.0d)) {
            if (iM135900a < C33605b.m135900a(this.f23498h, 4.0d)) {
                iM135900a = C33605b.m135900a(this.f23498h, 4.0d);
            }
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, iM135900a, C33605b.m135900a(this.f23498h, 10.0d)), iM135900a / 2, C33605b.m135900a(this.f23498h, 10.0d) / 2, this.f23493c);
        } else if (iM135900a > C33605b.m135900a(this.f23498h, 1.0d)) {
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, iM135900a, C33605b.m135900a(this.f23498h, 10.0d)), C33605b.m135900a(this.f23498h, 10.0d) / 2, C33605b.m135900a(this.f23498h, 10.0d) / 2, this.f23493c);
        }
        this.f23493c.setShader(null);
        if (iM135900a > C33605b.m135900a(this.f23498h, 10.0d) || iM135900a <= C33605b.m135900a(this.f23498h, 1.0d)) {
            if (iM135900a > C33605b.m135900a(this.f23498h, 1.0d)) {
                canvas.drawRoundRect(new RectF(1.0f, C33605b.m135900a(this.f23498h, 1.0d), iM135900a - 1, C33605b.m135900a(this.f23498h, 10.0d) - 1), C33605b.m135900a(this.f23498h, 10.0d) / 2, C33605b.m135900a(this.f23498h, 10.0d) / 2, this.f23493c);
            }
        } else {
            if (iM135900a < C33605b.m135900a(this.f23498h, 4.0d)) {
                iM135900a = C33605b.m135900a(this.f23498h, 4.0d);
            }
            canvas.drawRoundRect(new RectF(1.0f, C33605b.m135900a(this.f23498h, 1.0d), iM135900a - 1, C33605b.m135900a(this.f23498h, 10.0d) - 1), iM135900a / 2, C33605b.m135900a(this.f23498h, 10.0d) / 2, this.f23493c);
        }
    }

    public void setBgColor(@ColorInt int color) {
        this.f23492b.setColor(color);
    }

    public void setMaxProgress(int maxProgress) {
        this.f23496f = maxProgress;
    }

    public void setProgress(int progress) {
        if (progress < 0) {
            progress = 0;
        }
        int i11 = this.f23496f;
        if (progress > i11) {
            progress = i11;
        }
        this.f23497g = progress;
        invalidate();
    }

    public void setProgressColor(@ColorInt int color) {
        this.f23493c.setColor(color);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.f23494d = getMeasuredWidth();
        this.f23495e = getMeasuredHeight();
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f23494d = w11;
        this.f23495e = h11;
        invalidate();
    }
}
