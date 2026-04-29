package com.toofifi.mobile.component.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.toofifi.mobile.C30454R;
import io.noties.markwon.image.C34306j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CircleProgressBar extends View {

    /* renamed from: a */
    public int f116642a;

    /* renamed from: b */
    public int f116643b;

    /* renamed from: c */
    public float f116644c;

    /* renamed from: d */
    public int f116645d;

    /* renamed from: e */
    public int f116646e;

    /* renamed from: f */
    public int f116647f;

    /* renamed from: g */
    public Paint f116648g;

    /* renamed from: h */
    public Paint f116649h;

    /* renamed from: i */
    public int[] f116650i;

    public CircleProgressBar(Context context) {
        this(context, null);
    }

    public void setCircleWidth(int i11) {
        int iApplyDimension = (int) TypedValue.applyDimension(1, i11, getResources().getDisplayMetrics());
        this.f116647f = iApplyDimension;
        this.f116648g.setStrokeWidth(iApplyDimension);
        invalidate();
    }

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth() / 2;
        int i11 = width - (this.f116647f / 2);
        this.f116648g.setShader(null);
        this.f116648g.setColor(this.f116645d);
        this.f116648g.setStyle(Paint.Style.STROKE);
        float f11 = width;
        canvas.drawCircle(f11, f11, i11, this.f116648g);
        float f12 = width - i11;
        float f13 = i11 + width;
        RectF rectF = new RectF(f12, f12, f13, f13);
        float f14 = this.f116647f;
        this.f116648g.setShader(new LinearGradient(f14, f14, getMeasuredWidth() - this.f116647f, getMeasuredHeight() - this.f116647f, this.f116650i, (float[]) null, Shader.TileMode.MIRROR));
        this.f116648g.setShadowLayer(10.0f, 10.0f, 10.0f, SupportMenu.CATEGORY_MASK);
        this.f116648g.setColor(this.f116646e);
        this.f116648g.setStrokeCap(Paint.Cap.ROUND);
        float f15 = ((this.f116643b * 360.0f) / this.f116642a) * 1.0f;
        this.f116644c = f15;
        canvas.drawArc(rectF, -90.0f, f15, false, this.f116648g);
        String str = String.format("%.1f", Float.valueOf(((this.f116643b * 100.0f) / this.f116642a) * 1.0f)) + C34306j.f129810a;
        this.f116649h.setTextAlign(Paint.Align.CENTER);
        this.f116649h.setColor(-16777216);
        this.f116649h.setTextSize(40.0f);
        this.f116649h.setStrokeWidth(0.0f);
        this.f116649h.getTextBounds(str, 0, str.length(), new Rect());
        int i12 = this.f116649h.getFontMetricsInt().bottom;
        canvas.drawText(str, f11, (width + ((i12 - r3.top) / 2)) - i12, this.f116649h);
    }

    public void setColorArray(int[] iArr) {
        this.f116650i = iArr;
        invalidate();
    }

    public void setFirstColor(int i11) {
        this.f116645d = i11;
        this.f116648g.setColor(i11);
        invalidate();
    }

    public void setProgress(int i11) {
        int i12 = (i11 * this.f116642a) / 100;
        if (i12 < 0) {
            i12 = 0;
        }
        this.f116643b = i12 <= 100 ? i12 : 100;
        invalidate();
    }

    public void setSecondColor(int i11) {
        this.f116646e = i11;
        this.f116648g.setColor(i11);
        invalidate();
    }

    public CircleProgressBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116642a = 100;
        this.f116643b = 0;
        this.f116650i = new int[]{Color.parseColor("#27B197"), Color.parseColor("#00A6D5")};
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C30454R.styleable.circleProgressBar, i11, 0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i12 = 0; i12 < indexCount; i12++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i12);
            if (index == C30454R.styleable.circleProgressBar_firstColor) {
                this.f116645d = typedArrayObtainStyledAttributes.getColor(index, -3355444);
            } else if (index == C30454R.styleable.circleProgressBar_secondColor) {
                this.f116646e = typedArrayObtainStyledAttributes.getColor(index, -16776961);
            } else if (index == C30454R.styleable.circleProgressBar_circleWidth) {
                this.f116647f = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics()));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f116648g = paint;
        paint.setAntiAlias(true);
        this.f116648g.setDither(true);
        this.f116648g.setStrokeWidth(this.f116647f);
        Paint paint2 = new Paint();
        this.f116649h = paint2;
        paint2.setAntiAlias(true);
        this.f116649h.setDither(true);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }
}
