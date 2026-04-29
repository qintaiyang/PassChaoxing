package com.scwang.smart.refresh.header;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BezierCircleHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: w */
    public static final int f113925w = 270;

    /* renamed from: d */
    public Path f113926d;

    /* renamed from: e */
    public Paint f113927e;

    /* renamed from: f */
    public Paint f113928f;

    /* renamed from: g */
    public Paint f113929g;

    /* renamed from: h */
    public int f113930h;

    /* renamed from: i */
    public float f113931i;

    /* renamed from: j */
    public float f113932j;

    /* renamed from: k */
    public float f113933k;

    /* renamed from: l */
    public float f113934l;

    /* renamed from: m */
    public float f113935m;

    /* renamed from: n */
    public float f113936n;

    /* renamed from: o */
    public boolean f113937o;

    /* renamed from: p */
    public boolean f113938p;

    /* renamed from: q */
    public boolean f113939q;

    /* renamed from: r */
    public int f113940r;

    /* renamed from: s */
    public int f113941s;

    /* renamed from: t */
    public boolean f113942t;

    /* renamed from: u */
    public boolean f113943u;

    /* renamed from: v */
    public InterfaceC32702f f113944v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.BezierCircleHeader$a */
    public class C30083a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public float f113946b;

        /* renamed from: e */
        public final /* synthetic */ float f113949e;

        /* renamed from: a */
        public float f113945a = 0.0f;

        /* renamed from: c */
        public float f113947c = 0.0f;

        /* renamed from: d */
        public int f113948d = 0;

        public C30083a(float f11) {
            this.f113949e = f11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (this.f113948d == 0 && fFloatValue <= 0.0f) {
                this.f113948d = 1;
                this.f113945a = Math.abs(fFloatValue - BezierCircleHeader.this.f113931i);
            }
            if (this.f113948d == 1) {
                float f11 = (-fFloatValue) / this.f113949e;
                this.f113947c = f11;
                BezierCircleHeader bezierCircleHeader = BezierCircleHeader.this;
                if (f11 >= bezierCircleHeader.f113933k) {
                    bezierCircleHeader.f113933k = f11;
                    bezierCircleHeader.f113935m = bezierCircleHeader.f113932j + fFloatValue;
                    this.f113945a = Math.abs(fFloatValue - bezierCircleHeader.f113931i);
                } else {
                    this.f113948d = 2;
                    bezierCircleHeader.f113933k = 0.0f;
                    bezierCircleHeader.f113938p = true;
                    bezierCircleHeader.f113939q = true;
                    this.f113946b = bezierCircleHeader.f113935m;
                }
            }
            if (this.f113948d == 2) {
                BezierCircleHeader bezierCircleHeader2 = BezierCircleHeader.this;
                float f12 = bezierCircleHeader2.f113935m;
                float f13 = bezierCircleHeader2.f113932j;
                if (f12 > f13 / 2.0f) {
                    bezierCircleHeader2.f113935m = Math.max(f13 / 2.0f, f12 - this.f113945a);
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    BezierCircleHeader bezierCircleHeader3 = BezierCircleHeader.this;
                    float f14 = bezierCircleHeader3.f113932j / 2.0f;
                    float f15 = this.f113946b;
                    float f16 = (animatedFraction * (f14 - f15)) + f15;
                    if (bezierCircleHeader3.f113935m > f16) {
                        bezierCircleHeader3.f113935m = f16;
                    }
                }
            }
            BezierCircleHeader bezierCircleHeader4 = BezierCircleHeader.this;
            if (bezierCircleHeader4.f113939q && fFloatValue < bezierCircleHeader4.f113931i) {
                bezierCircleHeader4.f113937o = true;
                bezierCircleHeader4.f113939q = false;
                bezierCircleHeader4.f113942t = true;
                bezierCircleHeader4.f113941s = 90;
                bezierCircleHeader4.f113940r = 90;
            }
            if (!bezierCircleHeader4.f113943u) {
                bezierCircleHeader4.f113931i = fFloatValue;
                bezierCircleHeader4.invalidate();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.BezierCircleHeader$b */
    public class C30084b implements ValueAnimator.AnimatorUpdateListener {
        public C30084b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BezierCircleHeader bezierCircleHeader = BezierCircleHeader.this;
            bezierCircleHeader.f113934l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            bezierCircleHeader.invalidate();
        }
    }

    public BezierCircleHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f113943u = false;
        float f11 = i11;
        this.f113932j = f11;
        this.f113936n = f11 / 6.0f;
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        float fMin = Math.min(this.f113931i * 0.8f, this.f113932j / 2.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f113931i, 0.0f, -(1.0f * fMin), 0.0f, -(0.4f * fMin), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new C30083a(fMin));
        valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.start();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        this.f113938p = false;
        this.f113937o = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C30084b());
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.start();
        return 800;
    }

    /* renamed from: m */
    public void m121676m(Canvas canvas, int i11) {
        if (this.f113934l > 0.0f) {
            int color = this.f113929g.getColor();
            if (this.f113934l < 0.3d) {
                float f11 = i11 / 2.0f;
                canvas.drawCircle(f11, this.f113935m, this.f113936n, this.f113928f);
                float f12 = this.f113936n;
                float strokeWidth = this.f113929g.getStrokeWidth() * 2.0f;
                float f13 = this.f113934l;
                this.f113929g.setColor(ColorUtils.setAlphaComponent(color, (int) ((1.0f - (f13 / 0.3f)) * 255.0f)));
                float f14 = (int) (f12 + (strokeWidth * ((f13 / 0.3f) + 1.0f)));
                float f15 = this.f113935m;
                canvas.drawArc(new RectF(f11 - f14, f15 - f14, f11 + f14, f15 + f14), 0.0f, 360.0f, false, this.f113929g);
            }
            this.f113929g.setColor(color);
            float f16 = this.f113934l;
            if (f16 >= 0.3d && f16 < 0.7d) {
                float f17 = (f16 - 0.3f) / 0.4f;
                float f18 = this.f113932j;
                float f19 = (int) ((f18 / 2.0f) + ((f18 - (f18 / 2.0f)) * f17));
                this.f113935m = f19;
                canvas.drawCircle(i11 / 2.0f, f19, this.f113936n, this.f113928f);
                if (this.f113935m >= this.f113932j - (this.f113936n * 2.0f)) {
                    this.f113939q = true;
                    m121675l(canvas, i11, f17);
                }
                this.f113939q = false;
            }
            float f21 = this.f113934l;
            if (f21 < 0.7d || f21 > 1.0f) {
                return;
            }
            float f22 = (f21 - 0.7f) / 0.3f;
            float f23 = i11 / 2.0f;
            float f24 = this.f113936n;
            this.f113926d.reset();
            this.f113926d.moveTo((int) ((f23 - f24) - ((f24 * 2.0f) * f22)), this.f113932j);
            Path path = this.f113926d;
            float f25 = this.f113932j;
            path.quadTo(f23, f25 - (this.f113936n * (1.0f - f22)), i11 - r3, f25);
            canvas.drawPath(this.f113926d, this.f113928f);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.f113927e.setColor(iArr[0]);
            if (iArr.length > 1) {
                this.f113928f.setColor(iArr[1]);
                this.f113929g.setColor(iArr[1]);
            }
        }
    }

    public BezierCircleHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f113940r = 90;
        this.f113941s = 90;
        this.f113942t = true;
        this.f113943u = false;
        this.f114531b = C32953b.f126974f;
        setMinimumHeight(InterpolatorC35245b.m140257c(100.0f));
        Paint paint = new Paint();
        this.f113927e = paint;
        paint.setColor(-15614977);
        this.f113927e.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f113928f = paint2;
        paint2.setColor(-1);
        this.f113928f.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f113929g = paint3;
        paint3.setAntiAlias(true);
        this.f113929g.setColor(-1);
        this.f113929g.setStyle(Paint.Style.STROKE);
        this.f113929g.setStrokeWidth(InterpolatorC35245b.m140257c(2.0f));
        this.f113926d = new Path();
    }

    /* renamed from: b */
    public void m121673b(Canvas canvas, int i11) {
        if (this.f113938p) {
            canvas.drawCircle(i11 / 2.0f, this.f113935m, this.f113936n, this.f113928f);
            float f11 = this.f113932j;
            m121675l(canvas, i11, (this.f113931i + f11) / f11);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f113944v = interfaceC32702f;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        this.f113930h = i11;
        if (z11 || this.f113943u) {
            this.f113943u = true;
            this.f113932j = i12;
            this.f113931i = Math.max(i11 - i12, 0) * 0.8f;
        }
        invalidate();
    }

    /* renamed from: l */
    public void m121675l(Canvas canvas, int i11, float f11) {
        if (this.f113939q) {
            float f12 = this.f113932j + this.f113931i;
            float f13 = this.f113935m + ((this.f113936n * f11) / 2.0f);
            float f14 = i11;
            float f15 = f14 / 2.0f;
            float fSqrt = ((float) Math.sqrt(r2 * r2 * (1.0f - ((f11 * f11) / 4.0f)))) + f15;
            float f16 = this.f113936n;
            float f17 = f15 + (((3.0f * f16) / 4.0f) * (1.0f - f11));
            float f18 = f16 + f17;
            this.f113926d.reset();
            this.f113926d.moveTo(fSqrt, f13);
            this.f113926d.quadTo(f17, f12, f18, f12);
            this.f113926d.lineTo(f14 - f18, f12);
            this.f113926d.quadTo(f14 - f17, f12, f14 - fSqrt, f13);
            canvas.drawPath(this.f113926d, this.f113928f);
        }
    }

    /* renamed from: n */
    public void m121677n(Canvas canvas, int i11) {
        if (this.f113937o) {
            float strokeWidth = this.f113936n + (this.f113929g.getStrokeWidth() * 2.0f);
            int i12 = this.f113941s;
            boolean z11 = this.f113942t;
            int i13 = i12 + (z11 ? 3 : 10);
            this.f113941s = i13;
            int i14 = this.f113940r;
            int i15 = z11 ? 10 : 3;
            int i16 = i13 % 360;
            this.f113941s = i16;
            int i17 = (i14 + i15) % 360;
            this.f113940r = i17;
            int i18 = i17 - i16;
            if (i18 < 0) {
                i18 += 360;
            }
            float f11 = i11 / 2.0f;
            float f12 = this.f113935m;
            canvas.drawArc(new RectF(f11 - strokeWidth, f12 - strokeWidth, f11 + strokeWidth, f12 + strokeWidth), this.f113941s, i18, false, this.f113929g);
            if (i18 >= 270) {
                this.f113942t = false;
            } else if (i18 <= 10) {
                this.f113942t = true;
            }
            invalidate();
        }
    }

    /* renamed from: o */
    public void m121678o(Canvas canvas, int i11) {
        float f11 = this.f113933k;
        if (f11 > 0.0f) {
            float f12 = i11;
            float f13 = f12 / 2.0f;
            float f14 = this.f113936n;
            float f15 = (f13 - (4.0f * f14)) + (3.0f * f11 * f14);
            if (f11 >= 0.9d) {
                canvas.drawCircle(f13, this.f113935m, f14, this.f113928f);
                return;
            }
            this.f113926d.reset();
            this.f113926d.moveTo(f15, this.f113935m);
            Path path = this.f113926d;
            float f16 = this.f113935m;
            path.quadTo(f13, f16 - ((this.f113936n * this.f113933k) * 2.0f), f12 - f15, f16);
            canvas.drawPath(this.f113926d, this.f113928f);
        }
    }

    /* renamed from: p */
    public void m121679p(Canvas canvas, int i11, int i12) {
        float fMin = Math.min(this.f113932j, i12);
        if (this.f113931i == 0.0f) {
            canvas.drawRect(0.0f, 0.0f, i11, fMin, this.f113927e);
            return;
        }
        this.f113926d.reset();
        float f11 = i11;
        this.f113926d.lineTo(f11, 0.0f);
        this.f113926d.lineTo(f11, fMin);
        this.f113926d.quadTo(f11 / 2.0f, (this.f113931i * 2.0f) + fMin, 0.0f, fMin);
        this.f113926d.close();
        canvas.drawPath(this.f113926d, this.f113927e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean z11;
        int width = getWidth();
        int i11 = this.f113930h;
        InterfaceC32702f interfaceC32702f = this.f113944v;
        if (interfaceC32702f != null && equals(interfaceC32702f.mo121902c().getRefreshFooter())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            canvas.save();
            canvas.translate(0.0f, getHeight());
            canvas.scale(1.0f, -1.0f);
        }
        if (isInEditMode()) {
            this.f113938p = true;
            this.f113937o = true;
            float f11 = i11;
            this.f113932j = f11;
            this.f113940r = 270;
            this.f113935m = f11 / 2.0f;
            this.f113936n = f11 / 6.0f;
        }
        m121679p(canvas, width, i11);
        m121678o(canvas, width);
        m121673b(canvas, width);
        m121677n(canvas, width);
        m121676m(canvas, width);
        if (z11) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
