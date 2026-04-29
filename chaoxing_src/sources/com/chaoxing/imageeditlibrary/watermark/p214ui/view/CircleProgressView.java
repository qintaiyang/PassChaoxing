package com.chaoxing.imageeditlibrary.watermark.p214ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.chaoxing.imageeditlibrary.C7489R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CircleProgressView extends View {

    /* renamed from: a */
    public Paint f24498a;

    /* renamed from: b */
    public Paint f24499b;

    /* renamed from: c */
    public RectF f24500c;

    /* renamed from: d */
    public int[] f24501d;

    /* renamed from: e */
    public int f24502e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.CircleProgressView$a */
    public class C7598a implements ValueAnimator.AnimatorUpdateListener {
        public C7598a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircleProgressView.this.f24502e = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            CircleProgressView.this.invalidate();
        }
    }

    public CircleProgressView(Context context) {
        this(context, null);
    }

    public void setProgColor(@ColorRes int i11) {
        this.f24499b.setColor(ContextCompat.getColor(getContext(), i11));
        this.f24499b.setShader(null);
        invalidate();
    }

    public CircleProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public void m28574c(int i11, long j11) {
        if (j11 <= 0) {
            setProgress(i11);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f24502e, i11);
        valueAnimatorOfInt.addUpdateListener(new C7598a());
        valueAnimatorOfInt.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfInt.setDuration(j11);
        valueAnimatorOfInt.start();
    }

    public int getProgress() {
        return this.f24502e;
    }

    public void setBackColor(@ColorRes int i11) {
        this.f24498a.setColor(ContextCompat.getColor(getContext(), i11));
        invalidate();
    }

    public void setBackWidth(int i11) {
        this.f24498a.setStrokeWidth(i11);
        invalidate();
    }

    public void setProgWidth(int i11) {
        this.f24499b.setStrokeWidth(i11);
        invalidate();
    }

    public void setProgress(int i11) {
        this.f24502e = i11;
        invalidate();
    }

    public CircleProgressView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7489R.styleable.image_edit_CircularProgressView);
        Paint paint = new Paint();
        this.f24498a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f24498a;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.f24498a.setAntiAlias(true);
        this.f24498a.setDither(true);
        this.f24498a.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CircularProgressView_image_edit_backWidth, 5.0f));
        this.f24498a.setColor(typedArrayObtainStyledAttributes.getColor(C7489R.styleable.image_edit_CircularProgressView_image_edit_backColor, -3355444));
        Paint paint3 = new Paint();
        this.f24499b = paint3;
        paint3.setStyle(style);
        this.f24499b.setStrokeCap(cap);
        this.f24499b.setAntiAlias(true);
        this.f24499b.setDither(true);
        this.f24499b.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CircularProgressView_image_edit_progWidth, 10.0f));
        this.f24499b.setColor(typedArrayObtainStyledAttributes.getColor(C7489R.styleable.image_edit_CircularProgressView_image_edit_progColor, -16776961));
        int color = typedArrayObtainStyledAttributes.getColor(C7489R.styleable.image_edit_CircularProgressView_image_edit_progStartColor, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(C7489R.styleable.image_edit_CircularProgressView_image_edit_progFirstColor, -1);
        if (color != -1 && color2 != -1) {
            this.f24501d = new int[]{color, color2};
        } else {
            this.f24501d = null;
        }
        this.f24502e = typedArrayObtainStyledAttributes.getInteger(C7489R.styleable.image_edit_CircularProgressView_image_edit_progress, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public void m28573b(@ColorRes int i11, @ColorRes int i12) {
        this.f24501d = new int[]{ContextCompat.getColor(getContext(), i11), ContextCompat.getColor(getContext(), i12)};
        this.f24499b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredWidth(), this.f24501d, (float[]) null, Shader.TileMode.MIRROR));
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.f24500c, 0.0f, 360.0f, false, this.f24498a);
        canvas.drawArc(this.f24500c, 275.0f, (this.f24502e * 360) / 100, false, this.f24499b);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        Paint paint;
        super.onMeasure(i11, i12);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        if (measuredWidth > measuredHeight) {
            i13 = measuredHeight;
        } else {
            i13 = measuredWidth;
        }
        float f11 = i13;
        if (this.f24498a.getStrokeWidth() > this.f24499b.getStrokeWidth()) {
            paint = this.f24498a;
        } else {
            paint = this.f24499b;
        }
        int strokeWidth = (int) (f11 - paint.getStrokeWidth());
        this.f24500c = new RectF(getPaddingLeft() + ((measuredWidth - strokeWidth) / 2), getPaddingTop() + ((measuredHeight - strokeWidth) / 2), r1 + strokeWidth, r9 + strokeWidth);
        int[] iArr = this.f24501d;
        if (iArr != null && iArr.length > 1) {
            this.f24499b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredWidth(), this.f24501d, (float[]) null, Shader.TileMode.MIRROR));
        }
    }

    public void setProgColor(@ColorRes int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        this.f24501d = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f24501d[i11] = ContextCompat.getColor(getContext(), iArr[i11]);
        }
        this.f24499b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredWidth(), this.f24501d, (float[]) null, Shader.TileMode.MIRROR));
        invalidate();
    }
}
