package com.scwang.smart.refresh.header.waterdrop;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import c20.C3088a;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WaterDropView extends View {

    /* renamed from: g */
    public static int f114378g = 2;

    /* renamed from: h */
    public static final int f114379h = 180;

    /* renamed from: a */
    public C3088a f114380a;

    /* renamed from: b */
    public C3088a f114381b;

    /* renamed from: c */
    public Path f114382c;

    /* renamed from: d */
    public Paint f114383d;

    /* renamed from: e */
    public int f114384e;

    /* renamed from: f */
    public int f114385f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.waterdrop.WaterDropView$a */
    public class C30115a implements ValueAnimator.AnimatorUpdateListener {
        public C30115a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaterDropView.this.m121799c(((Float) valueAnimator.getAnimatedValue()).floatValue());
            WaterDropView.this.postInvalidate();
        }
    }

    /* renamed from: a */
    public ValueAnimator m121797a() {
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.001f).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new C30115a());
        return duration;
    }

    /* renamed from: b */
    public void m121798b() {
        this.f114382c.reset();
        Path path = this.f114382c;
        C3088a c3088a = this.f114380a;
        float f11 = c3088a.f3622a;
        float f12 = c3088a.f3623b;
        float f13 = c3088a.f3624c;
        Path.Direction direction = Path.Direction.CCW;
        path.addCircle(f11, f12, f13, direction);
        if (this.f114381b.f3623b > this.f114380a.f3623b + InterpolatorC35245b.m140257c(1.0f)) {
            Path path2 = this.f114382c;
            C3088a c3088a2 = this.f114381b;
            path2.addCircle(c3088a2.f3622a, c3088a2.f3623b, c3088a2.f3624c, direction);
            double angle = getAngle();
            C3088a c3088a3 = this.f114380a;
            float fCos = (float) (c3088a3.f3622a - (c3088a3.f3624c * Math.cos(angle)));
            C3088a c3088a4 = this.f114380a;
            float fSin = (float) (c3088a4.f3623b + (c3088a4.f3624c * Math.sin(angle)));
            C3088a c3088a5 = this.f114380a;
            float fCos2 = (float) (c3088a5.f3622a + (c3088a5.f3624c * Math.cos(angle)));
            C3088a c3088a6 = this.f114381b;
            float fCos3 = (float) (c3088a6.f3622a - (c3088a6.f3624c * Math.cos(angle)));
            C3088a c3088a7 = this.f114381b;
            float fSin2 = (float) (c3088a7.f3623b + (c3088a7.f3624c * Math.sin(angle)));
            C3088a c3088a8 = this.f114381b;
            float fCos4 = (float) (c3088a8.f3622a + (c3088a8.f3624c * Math.cos(angle)));
            Path path3 = this.f114382c;
            C3088a c3088a9 = this.f114380a;
            path3.moveTo(c3088a9.f3622a, c3088a9.f3623b);
            this.f114382c.lineTo(fCos, fSin);
            Path path4 = this.f114382c;
            C3088a c3088a10 = this.f114381b;
            path4.quadTo(c3088a10.f3622a - c3088a10.f3624c, (c3088a10.f3623b + this.f114380a.f3623b) / 2.0f, fCos3, fSin2);
            this.f114382c.lineTo(fCos4, fSin2);
            Path path5 = this.f114382c;
            C3088a c3088a11 = this.f114381b;
            path5.quadTo(c3088a11.f3622a + c3088a11.f3624c, (c3088a11.f3623b + fSin) / 2.0f, fCos2, fSin);
        }
        this.f114382c.close();
    }

    /* renamed from: c */
    public void m121799c(float f11) {
        int i11 = this.f114384e;
        float f12 = (float) (i11 - ((f11 * 0.25d) * i11));
        float f13 = ((this.f114385f - i11) * f11) + i11;
        float f14 = f11 * 4.0f * i11;
        C3088a c3088a = this.f114380a;
        c3088a.f3624c = f12;
        C3088a c3088a2 = this.f114381b;
        c3088a2.f3624c = f13;
        c3088a2.f3623b = c3088a.f3623b + f14;
    }

    public double getAngle() {
        if (this.f114381b.f3624c > this.f114380a.f3624c) {
            return 0.0d;
        }
        return Math.asin((r3 - r1) / (r0.f3623b - r2.f3623b));
    }

    public C3088a getBottomCircle() {
        return this.f114381b;
    }

    public int getIndicatorColor() {
        return this.f114383d.getColor();
    }

    public int getMaxCircleRadius() {
        return this.f114384e;
    }

    public C3088a getTopCircle() {
        return this.f114380a;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13 = this.f114384e;
        int i14 = f114378g;
        C3088a c3088a = this.f114381b;
        super.setMeasuredDimension(((i13 + i14) * 2) + getPaddingLeft() + getPaddingRight(), View.resolveSize(((int) Math.ceil(c3088a.f3623b + c3088a.f3624c + (i14 * 2))) + getPaddingTop() + getPaddingBottom(), i12));
    }

    public void setIndicatorColor(@ColorInt int i11) {
        this.f114383d.setColor(i11);
    }

    public WaterDropView(Context context) {
        super(context);
        this.f114380a = new C3088a();
        this.f114381b = new C3088a();
        this.f114382c = new Path();
        Paint paint = new Paint();
        this.f114383d = paint;
        paint.setColor(-7829368);
        this.f114383d.setAntiAlias(true);
        this.f114383d.setStyle(Paint.Style.FILL_AND_STROKE);
        Paint paint2 = this.f114383d;
        int iM140257c = InterpolatorC35245b.m140257c(1.0f);
        f114378g = iM140257c;
        paint2.setStrokeWidth(iM140257c);
        Paint paint3 = this.f114383d;
        int i11 = f114378g;
        paint3.setShadowLayer(i11, i11 / 2.0f, i11, -1728053248);
        setLayerType(1, null);
        int i12 = f114378g * 4;
        setPadding(i12, i12, i12, i12);
        this.f114383d.setColor(-7829368);
        int iM140257c2 = InterpolatorC35245b.m140257c(20.0f);
        this.f114384e = iM140257c2;
        this.f114385f = iM140257c2 / 5;
        C3088a c3088a = this.f114380a;
        c3088a.f3624c = iM140257c2;
        C3088a c3088a2 = this.f114381b;
        c3088a2.f3624c = iM140257c2;
        int i13 = f114378g;
        c3088a.f3622a = i13 + iM140257c2;
        c3088a.f3623b = i13 + iM140257c2;
        c3088a2.f3622a = i13 + iM140257c2;
        c3088a2.f3623b = i13 + iM140257c2;
    }

    /* renamed from: d */
    public void m121800d(int i11) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i12 = this.f114384e;
        if (i11 < (i12 * 2) + paddingTop + paddingBottom) {
            C3088a c3088a = this.f114380a;
            c3088a.f3624c = i12;
            C3088a c3088a2 = this.f114381b;
            c3088a2.f3624c = i12;
            c3088a2.f3623b = c3088a.f3623b;
            return;
        }
        float fPow = (float) ((i12 - this.f114385f) * (1.0d - Math.pow(100.0d, (-Math.max(0.0f, r4 - r3)) / InterpolatorC35245b.m140257c(200.0f))));
        C3088a c3088a3 = this.f114380a;
        int i13 = this.f114384e;
        c3088a3.f3624c = i13 - (fPow / 4.0f);
        C3088a c3088a4 = this.f114381b;
        float f11 = i13 - fPow;
        c3088a4.f3624c = f11;
        c3088a4.f3623b = ((i11 - paddingTop) - paddingBottom) - f11;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        canvas.save();
        float f11 = height;
        float f12 = this.f114380a.f3624c;
        float f13 = paddingTop;
        float f14 = paddingBottom;
        if (f11 <= (f12 * 2.0f) + f13 + f14) {
            canvas.translate(paddingLeft, (f11 - (f12 * 2.0f)) - f14);
            C3088a c3088a = this.f114380a;
            canvas.drawCircle(c3088a.f3622a, c3088a.f3623b, c3088a.f3624c, this.f114383d);
        } else {
            canvas.translate(paddingLeft, f13);
            m121798b();
            canvas.drawPath(this.f114382c, this.f114383d);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        m121800d(getHeight());
    }

    /* renamed from: e */
    public void m121801e(int i11, int i12) {
    }
}
