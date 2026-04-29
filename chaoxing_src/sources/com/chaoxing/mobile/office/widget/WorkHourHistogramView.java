package com.chaoxing.mobile.office.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.chaoxing.mobile.office.widget.C20207l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WorkHourHistogramView extends View {

    /* renamed from: a */
    public float f74372a;

    /* renamed from: b */
    public float f74373b;

    /* renamed from: c */
    public float f74374c;

    /* renamed from: d */
    public float f74375d;

    /* renamed from: e */
    public float f74376e;

    /* renamed from: f */
    public boolean f74377f;

    /* renamed from: g */
    public String f74378g;

    /* renamed from: h */
    public String f74379h;

    /* renamed from: i */
    public ValueAnimator f74380i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.WorkHourHistogramView$a */
    public class C20179a extends AnimatorListenerAdapter {
        public C20179a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation, boolean isReverse) {
            super.onAnimationEnd(animation, isReverse);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation, boolean isReverse) {
            super.onAnimationStart(animation, isReverse);
        }
    }

    public WorkHourHistogramView(Context context) {
        super(context);
        m79998e();
    }

    /* renamed from: h */
    public final void m80001h(float height) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, height);
        this.f74380i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(350L);
        this.f74380i.setInterpolator(new DecelerateInterpolator());
        this.f74380i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.mobile.office.widget.a1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WorkHourHistogramView.m79994a(this.f74426a, valueAnimator);
            }
        });
        this.f74380i.addListener(new C20179a());
        this.f74380i.start();
    }

    /* renamed from: b */
    public final Paint m79995b() {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(this.f74373b * 0.5f);
        return paint;
    }

    /* renamed from: c */
    public void m79996c(Canvas canvas) {
        float paddingBottom = (this.f74373b * 22.0f) + getPaddingBottom();
        float f11 = this.f74373b;
        float f12 = 17.0f * f11;
        float paddingTop = (f11 * 19.0f) + getPaddingTop();
        float f13 = this.f74373b;
        float f14 = 13.0f * f13;
        float f15 = f13 * 46.0f;
        float f16 = this.f74372a - paddingBottom;
        RectF rectF = new RectF(getPaddingLeft(), f16, f14 + getPaddingLeft(), f16 - this.f74376e);
        if (this.f74377f) {
            Paint paintM79995b = m79995b();
            paintM79995b.reset();
            paintM79995b.setStrokeWidth(this.f74373b);
            paintM79995b.setStyle(Paint.Style.STROKE);
            paintM79995b.setColor(C20207l.c.f74498i);
            float f17 = this.f74373b;
            float f18 = this.f74372a - f12;
            float f19 = this.f74373b;
            RectF rectF2 = new RectF(f17, f18 + ((f19 * 5.0f) / 2.0f), (f19 * 46.0f) - f17, (getPaddingTop() - (this.f74373b * 5.0f)) / 2.0f);
            float f21 = this.f74373b;
            canvas.drawRoundRect(rectF2, f21 * 10.0f, f21 * 10.0f, paintM79995b);
        }
        Object[] objArrM79997d = m79997d(this.f74378g, 12, this.f74377f ? C20207l.c.f74500k : C20207l.c.f74495f);
        Rect rect = (Rect) objArrM79997d[0];
        canvas.drawText(this.f74378g, (f15 - rect.width()) / 2.0f, (this.f74372a - (this.f74373b * 15.0f)) - (rect.height() / 2.0f), (Paint) objArrM79997d[1]);
        Object[] objArrM79997d2 = m79997d(this.f74379h, 10, this.f74377f ? C20207l.c.f74500k : C20207l.c.f74496g);
        Rect rect2 = (Rect) objArrM79997d2[0];
        Paint paint = (Paint) objArrM79997d2[1];
        canvas.drawText(this.f74379h, (f15 - rect2.width()) / 2.0f, paddingTop / 2.0f, paint);
        float f22 = this.f74373b * 15.5f;
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(C20207l.c.f74499j);
        RectF rectF3 = new RectF(f22, rectF.top, (this.f74373b * 15.0f) + f22, (this.f74372a - this.f74375d) - paddingBottom);
        float f23 = this.f74373b;
        canvas.drawRoundRect(rectF3, f23 * 8.0f, f23 * 8.0f, paint);
        paint.setColor(C20207l.c.f74500k);
        RectF rectF4 = new RectF(f22, rectF.top, (this.f74373b * 15.0f) + f22, (this.f74372a - this.f74374c) - paddingBottom);
        float f24 = this.f74373b;
        canvas.drawRoundRect(rectF4, f24 * 8.0f, f24 * 8.0f, paint);
        float f25 = rectF.bottom;
        paint.setColor(C20207l.c.f74501l);
        canvas.drawCircle(f15 / 2.0f, f25, this.f74373b * 2.0f, paint);
    }

    /* renamed from: f */
    public void m79999f(float maxWorkHours, float baseWorkHours, String name, float workHours) {
        this.f74376e = baseWorkHours;
        this.f74378g = name;
        this.f74379h = String.valueOf(workHours);
        float f11 = getResources().getDisplayMetrics().density;
        this.f74373b = f11;
        this.f74372a = C20207l.m80047c(f11, maxWorkHours);
        this.f74375d = C20207l.m80046b(this.f74373b, maxWorkHours);
        this.f74374c = C20207l.m80046b(this.f74373b, workHours);
        this.f74376e = C20207l.m80046b(this.f74373b, baseWorkHours);
    }

    /* renamed from: i */
    public final void m80002i() {
        ValueAnimator valueAnimator = this.f74380i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f74380i = null;
        }
    }

    public void setSelect(boolean select) {
        this.f74377f = select;
        postInvalidate();
    }

    public WorkHourHistogramView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m79998e();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79994a(WorkHourHistogramView workHourHistogramView, ValueAnimator valueAnimator) {
        workHourHistogramView.getClass();
        workHourHistogramView.f74374c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        workHourHistogramView.postInvalidate();
    }

    /* renamed from: d */
    public final Object[] m79997d(String text, int textSize, int color) {
        Paint paintM79995b = m79995b();
        paintM79995b.setColor(color);
        paintM79995b.setTextSize(textSize * this.f74373b);
        Rect rect = new Rect();
        paintM79995b.getTextBounds(text, 0, text.length(), rect);
        return new Object[]{rect, paintM79995b};
    }

    /* renamed from: e */
    public void m79998e() {
        this.f74373b = getResources().getDisplayMetrics().density;
    }

    /* renamed from: g */
    public void m80000g() {
        m80002i();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!TextUtils.isEmpty(this.f74378g)) {
            m79996c(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        float f11 = this.f74373b;
        setPadding((int) (17.0f * f11), (int) (19.0f * f11), 0, (int) (f11 * 15.0f));
    }

    public WorkHourHistogramView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        m79998e();
    }
}
