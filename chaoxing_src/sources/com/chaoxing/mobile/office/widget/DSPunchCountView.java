package com.chaoxing.mobile.office.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.fanzhou.util.C26117w;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DSPunchCountView extends View {

    /* renamed from: j */
    public static final float f74093j = 16.0f;

    /* renamed from: k */
    public static final float f74094k = 12.0f;

    /* renamed from: l */
    public static final float f74095l = 19.0f;

    /* renamed from: m */
    public static final int f74096m = Color.parseColor("#ff006CE2");

    /* renamed from: n */
    public static final int f74097n = Color.parseColor("#ff2EBCBF");

    /* renamed from: o */
    public static final int f74098o = Color.parseColor("#ffC0C0C3");

    /* renamed from: p */
    public static final int f74099p = Color.parseColor("#ff202020");

    /* renamed from: q */
    public static final String f74100q = "打卡人数/总人数";

    /* renamed from: a */
    public float f74101a;

    /* renamed from: b */
    public float f74102b;

    /* renamed from: c */
    public String f74103c;

    /* renamed from: d */
    public float f74104d;

    /* renamed from: e */
    public float f74105e;

    /* renamed from: f */
    public float f74106f;

    /* renamed from: g */
    public float f74107g;

    /* renamed from: h */
    public ValueAnimator f74108h;

    /* renamed from: i */
    public ValueAnimator f74109i;

    public DSPunchCountView(Context context) {
        super(context);
        this.f74103c = "0/0";
        this.f74104d = 0.0f;
        this.f74105e = 0.0f;
        m79695e();
    }

    /* renamed from: d */
    public final Object[] m79694d(String text, float textSize, int textColor) {
        Paint paint = new Paint(1);
        paint.setColor(textColor);
        paint.setTextSize(textSize * this.f74102b);
        Rect rect = new Rect();
        paint.getTextBounds(text, 0, text.length(), rect);
        return new Object[]{rect, paint};
    }

    /* renamed from: f */
    public void m79696f() {
        ValueAnimator valueAnimator = this.f74108h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f74108h = null;
        }
        ValueAnimator valueAnimator2 = this.f74109i;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f74109i = null;
        }
    }

    /* renamed from: g */
    public void m79697g(int punch1Count, int punch2Count, int punchCount, int totalCount) {
        this.f74103c = punchCount + "/" + totalCount;
        BigDecimal bigDecimal = new BigDecimal(punch1Count);
        BigDecimal bigDecimal2 = new BigDecimal(punch2Count);
        BigDecimal bigDecimal3 = new BigDecimal(totalCount);
        if (totalCount > 0) {
            try {
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                this.f74104d = bigDecimal.divide(bigDecimal3, 2, roundingMode).floatValue();
                this.f74105e = bigDecimal2.divide(bigDecimal3, 2, roundingMode).floatValue();
            } catch (Exception unused) {
                this.f74104d = 0.0f;
                this.f74105e = 0.0f;
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.f74104d * 180.0f);
        this.f74108h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f74108h.setInterpolator(new DecelerateInterpolator());
        this.f74108h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.mobile.office.widget.t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DSPunchCountView.m79692b(this.f74543a, valueAnimator);
            }
        });
        this.f74108h.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, this.f74105e * 180.0f);
        this.f74109i = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(1000L);
        this.f74109i.setInterpolator(new DecelerateInterpolator());
        this.f74109i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.mobile.office.widget.u
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DSPunchCountView.m79691a(this.f74545a, valueAnimator);
            }
        });
        this.f74109i.start();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79691a(DSPunchCountView dSPunchCountView, ValueAnimator valueAnimator) {
        dSPunchCountView.getClass();
        dSPunchCountView.f74107g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        dSPunchCountView.postInvalidate();
    }

    /* renamed from: b */
    public static /* synthetic */ void m79692b(DSPunchCountView dSPunchCountView, ValueAnimator valueAnimator) {
        dSPunchCountView.getClass();
        dSPunchCountView.f74106f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        dSPunchCountView.postInvalidate();
    }

    /* renamed from: c */
    public final void m79693c(Canvas canvas) {
        float width = getWidth() - this.f74101a;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f74101a);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        float f11 = this.f74101a / 2.0f;
        float f12 = width + f11;
        RectF rectF = new RectF(f11, f11, f12, f12);
        paint.setColor(Color.parseColor("#F5F5F5"));
        canvas.drawArc(rectF, -180.0f, 180.0f, false, paint);
        paint.setColor(f74096m);
        canvas.drawArc(rectF, -180.0f, this.f74106f, false, paint);
        float f13 = this.f74101a;
        float f14 = this.f74102b;
        float f15 = f11 + f13 + f14;
        float f16 = ((width - (f13 * 2.0f)) - (f14 * 2.0f)) + f15;
        RectF rectF2 = new RectF(f15, f15, f16, f16);
        paint.setColor(Color.parseColor("#F5F5F5"));
        canvas.drawArc(rectF2, -180.0f, 180.0f, false, paint);
        paint.setColor(f74097n);
        canvas.drawArc(rectF2, -180.0f, this.f74107g, false, paint);
        paint.reset();
        Object[] objArrM79694d = m79694d(f74100q, 12.0f, f74098o);
        Rect rect = (Rect) objArrM79694d[0];
        Paint paint2 = (Paint) objArrM79694d[1];
        canvas.drawText(f74100q, (getWidth() - rect.width()) / 2.0f, getHeight() - (rect.height() / 2.0f), paint2);
        Object[] objArrM79694d2 = m79694d(this.f74103c, 19.0f, f74099p);
        paint2.reset();
        Rect rect2 = (Rect) objArrM79694d2[0];
        canvas.drawText(this.f74103c, (getWidth() - rect2.width()) / 2.0f, ((getHeight() - rect.height()) - (rect2.height() / 2.0f)) - (this.f74102b * 5.0f), (Paint) objArrM79694d2[1]);
    }

    /* renamed from: e */
    public final void m79695e() {
        float f11 = getResources().getDisplayMetrics().density;
        this.f74102b = f11;
        this.f74101a = f11 * 16.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!C26117w.m106865q(this.f74103c)) {
            m79693c(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
    }

    public DSPunchCountView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f74103c = "0/0";
        this.f74104d = 0.0f;
        this.f74105e = 0.0f;
        m79695e();
    }

    public DSPunchCountView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f74103c = "0/0";
        this.f74104d = 0.0f;
        this.f74105e = 0.0f;
        m79695e();
    }
}
