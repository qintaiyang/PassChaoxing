package com.scwang.smart.refresh.header.waveswipe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import androidx.annotation.ColorInt;
import d20.InterpolatorC32379a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WaveView extends View implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: A */
    public static final int f114387A = -1728053248;

    /* renamed from: B */
    public static final float[][] f114388B = {new float[]{0.1655f, 0.0f}, new float[]{0.4188f, -0.0109f}, new float[]{0.4606f, -0.0049f}, new float[]{0.4893f, 0.0f}, new float[]{0.4893f, 0.0f}, new float[]{0.5f, 0.0f}};

    /* renamed from: C */
    public static final float[][] f114389C = {new float[]{0.1655f, 0.0f}, new float[]{0.5237f, 0.0553f}, new float[]{0.4557f, 0.0936f}, new float[]{0.3908f, 0.1302f}, new float[]{0.4303f, 0.2173f}, new float[]{0.5f, 0.2173f}};

    /* renamed from: D */
    public static final float[][] f114390D = {new float[]{0.1655f, 0.0f}, new float[]{0.5909f, 0.0f}, new float[]{0.4557f, 0.1642f}, new float[]{0.3941f, 0.2061f}, new float[]{0.4303f, 0.2889f}, new float[]{0.5f, 0.2889f}};

    /* renamed from: u */
    public static final long f114391u = 500;

    /* renamed from: v */
    public static final long f114392v = 500;

    /* renamed from: w */
    public static final long f114393w = 500;

    /* renamed from: x */
    public static final int f114394x = 200;

    /* renamed from: y */
    public static final int f114395y = 1000;

    /* renamed from: z */
    public static final float f114396z = 0.2f;

    /* renamed from: a */
    public float f114397a;

    /* renamed from: b */
    public Paint f114398b;

    /* renamed from: c */
    public Path f114399c;

    /* renamed from: d */
    public Path f114400d;

    /* renamed from: e */
    public Path f114401e;

    /* renamed from: f */
    public Path f114402f;

    /* renamed from: g */
    public RectF f114403g;

    /* renamed from: h */
    public int f114404h;

    /* renamed from: i */
    public float f114405i;

    /* renamed from: j */
    public int f114406j;

    /* renamed from: k */
    public boolean f114407k;

    /* renamed from: l */
    public boolean f114408l;

    /* renamed from: m */
    public int f114409m;

    /* renamed from: n */
    public ValueAnimator f114410n;

    /* renamed from: o */
    public ValueAnimator f114411o;

    /* renamed from: p */
    public ValueAnimator f114412p;

    /* renamed from: q */
    public ValueAnimator f114413q;

    /* renamed from: r */
    public ValueAnimator f114414r;

    /* renamed from: s */
    public ValueAnimator f114415s;

    /* renamed from: t */
    public ValueAnimator.AnimatorUpdateListener f114416t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.waveswipe.WaveView$a */
    public class C30116a implements ValueAnimator.AnimatorUpdateListener {
        public C30116a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaveView.this.postInvalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.waveswipe.WaveView$b */
    public class C30117b implements ValueAnimator.AnimatorUpdateListener {
        public C30117b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaveView.this.f114405i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            WaveView.this.postInvalidateOnAnimation();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.waveswipe.WaveView$c */
    public class C30118c extends AnimatorListenerAdapter {
        public C30118c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            WaveView.this.m121808g();
            WaveView.this.f114407k = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.waveswipe.WaveView$d */
    public class C30119d implements ValueAnimator.AnimatorUpdateListener {
        public C30119d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            WaveView.this.f114399c.moveTo(0.0f, 0.0f);
            WaveView waveView = WaveView.this;
            Path path = waveView.f114399c;
            int i11 = waveView.f114404h;
            float f11 = fFloatValue * 0.5f;
            path.quadTo(i11 * 0.25f, 0.0f, i11 * 0.333f, f11);
            WaveView waveView2 = WaveView.this;
            Path path2 = waveView2.f114399c;
            int i12 = waveView2.f114404h;
            path2.quadTo(i12 * 0.5f, fFloatValue * 1.4f, i12 * 0.666f, f11);
            WaveView waveView3 = WaveView.this;
            Path path3 = waveView3.f114399c;
            int i13 = waveView3.f114404h;
            path3.quadTo(i13 * 0.75f, 0.0f, i13, 0.0f);
            WaveView.this.postInvalidate();
        }
    }

    /* renamed from: g */
    public void m121808g() {
        this.f114410n = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.f114411o = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.f114412p = ValueAnimator.ofFloat(0.0f, 0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-1000.0f, -1000.0f);
        this.f114413q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.0f);
        this.f114414r = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(1L);
        this.f114414r.start();
    }

    /* renamed from: i */
    public void m121810i() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f114414r = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(this.f114416t);
        this.f114414r.setDuration(200L);
        this.f114414r.addListener(new C30118c());
        this.f114414r.start();
    }

    /* renamed from: j */
    public void m121811j() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.0f);
        this.f114414r = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1L);
        this.f114414r.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat((this.f114404h / 1440.0f) * 500.0f, this.f114406j);
        this.f114413q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(500L);
        this.f114413q.addUpdateListener(new C30117b());
        this.f114413q.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f114413q.start();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, this.f114406j - this.f114397a);
        this.f114410n = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(500L);
        this.f114410n.addUpdateListener(this.f114416t);
        this.f114410n.start();
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f114411o = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(500L);
        this.f114411o.addUpdateListener(this.f114416t);
        this.f114411o.setInterpolator(new InterpolatorC32379a());
        this.f114411o.setStartDelay(500L);
        this.f114411o.start();
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f114412p = valueAnimatorOfFloat5;
        valueAnimatorOfFloat5.setDuration(500L);
        this.f114412p.addUpdateListener(this.f114416t);
        this.f114412p.setInterpolator(new InterpolatorC32379a());
        this.f114412p.setStartDelay(625L);
        this.f114412p.start();
    }

    /* renamed from: a */
    public void m121802a() {
        if (this.f114414r.isRunning()) {
            return;
        }
        m121811j();
        m121812k(0.1f);
    }

    /* renamed from: b */
    public void m121803b(float f11, float f12) {
        m121807f();
        this.f114399c.moveTo(0.0f, 0.0f);
        Path path = this.f114399c;
        int i11 = this.f114404h;
        float[][] fArr = f114389C;
        float[] fArr2 = fArr[0];
        float f13 = i11 * fArr2[0];
        float f14 = i11 * fArr2[1];
        float[][] fArr3 = f114388B;
        path.cubicTo(f13, f14, i11 * Math.min(fArr3[1][0] + f12, fArr[1][0]), this.f114404h * Math.max((fArr3[1][1] + f11) - f12, fArr[1][1]), this.f114404h * Math.max(fArr3[2][0] - f12, fArr[2][0]), this.f114404h * Math.max((fArr3[2][1] + f11) - f12, fArr[2][1]));
        Path path2 = this.f114399c;
        float fMax = this.f114404h * Math.max(fArr3[3][0] - f12, fArr[3][0]);
        float fMin = this.f114404h * Math.min(fArr3[3][1] + f11 + f12, fArr[3][1]);
        float fMax2 = this.f114404h * Math.max(fArr3[4][0] - f12, fArr[4][0]);
        float fMin2 = this.f114404h * Math.min(fArr3[4][1] + f11 + f12, fArr[4][1]);
        int i12 = this.f114404h;
        float[] fArr4 = fArr[5];
        path2.cubicTo(fMax, fMin, fMax2, fMin2, i12 * fArr4[0], i12 * Math.min(fArr3[0][1] + f11 + f12, fArr4[1]));
        Path path3 = this.f114399c;
        int i13 = this.f114404h;
        float fMax3 = i13 - (i13 * Math.max(fArr3[4][0] - f12, fArr[4][0]));
        float fMin3 = this.f114404h * Math.min(fArr3[4][1] + f11 + f12, fArr[4][1]);
        int i14 = this.f114404h;
        float fMax4 = i14 - (i14 * Math.max(fArr3[3][0] - f12, fArr[3][0]));
        float fMin4 = this.f114404h * Math.min(fArr3[3][1] + f11 + f12, fArr[3][1]);
        int i15 = this.f114404h;
        path3.cubicTo(fMax3, fMin3, fMax4, fMin4, i15 - (i15 * Math.max(fArr3[2][0] - f12, fArr[2][0])), this.f114404h * Math.max((fArr3[2][1] + f11) - f12, fArr[2][1]));
        Path path4 = this.f114399c;
        int i16 = this.f114404h;
        float fMin5 = i16 - (i16 * Math.min(fArr3[1][0] + f12, fArr[1][0]));
        float fMax5 = Math.max((fArr3[1][1] + f11) - f12, fArr[1][1]) * this.f114404h;
        int i17 = this.f114404h;
        float[] fArr5 = fArr[0];
        path4.cubicTo(fMin5, fMax5, i17 - (i17 * fArr5[0]), i17 * fArr5[1], i17, 0.0f);
        this.f114405i = (this.f114404h * Math.min(fArr3[3][1] + f11 + f12, fArr[3][1])) + this.f114397a;
        postInvalidateOnAnimation();
    }

    /* renamed from: c */
    public void m121804c(float f11) {
        m121807f();
        this.f114399c.moveTo(0.0f, 0.0f);
        Path path = this.f114399c;
        int i11 = this.f114404h;
        float[][] fArr = f114388B;
        float[] fArr2 = fArr[0];
        float f12 = i11 * fArr2[0];
        float f13 = fArr2[1];
        float[] fArr3 = fArr[1];
        float f14 = i11 * fArr3[0];
        float f15 = i11 * (fArr3[1] + f11);
        float[] fArr4 = fArr[2];
        path.cubicTo(f12, f13, f14, f15, i11 * fArr4[0], i11 * (fArr4[1] + f11));
        Path path2 = this.f114399c;
        int i12 = this.f114404h;
        float[] fArr5 = fArr[3];
        float f16 = i12 * fArr5[0];
        float f17 = i12 * (fArr5[1] + f11);
        float[] fArr6 = fArr[4];
        float f18 = i12 * fArr6[0];
        float f19 = i12 * (fArr6[1] + f11);
        float[] fArr7 = fArr[5];
        path2.cubicTo(f16, f17, f18, f19, i12 * fArr7[0], i12 * (fArr7[1] + f11));
        Path path3 = this.f114399c;
        int i13 = this.f114404h;
        float[] fArr8 = fArr[4];
        float f21 = i13 - (i13 * fArr8[0]);
        float f22 = i13 * (fArr8[1] + f11);
        float[] fArr9 = fArr[3];
        float f23 = i13 - (i13 * fArr9[0]);
        float f24 = i13 * (fArr9[1] + f11);
        float[] fArr10 = fArr[2];
        path3.cubicTo(f21, f22, f23, f24, i13 - (i13 * fArr10[0]), i13 * (fArr10[1] + f11));
        Path path4 = this.f114399c;
        int i14 = this.f114404h;
        float[] fArr11 = fArr[1];
        float f25 = i14 - (i14 * fArr11[0]);
        float f26 = i14 * (fArr11[1] + f11);
        float[] fArr12 = fArr[0];
        path4.cubicTo(f25, f26, i14 - (i14 * fArr12[0]), fArr12[1], i14, 0.0f);
        postInvalidateOnAnimation();
    }

    /* renamed from: d */
    public void m121805d(float f11, float f12, float f13) {
        m121807f();
        this.f114399c.moveTo(0.0f, 0.0f);
        Path path = this.f114399c;
        int i11 = this.f114404h;
        float[][] fArr = f114390D;
        float[] fArr2 = fArr[0];
        float f14 = i11 * fArr2[0];
        float f15 = i11 * fArr2[1];
        float[][] fArr3 = f114388B;
        float f16 = fArr3[1][0] + f12;
        float[][] fArr4 = f114389C;
        path.cubicTo(f14, f15, i11 * Math.min(Math.min(f16, fArr4[1][0]) + f13, fArr[1][0]), this.f114404h * Math.max(Math.max((fArr3[1][1] + f11) - f12, fArr4[1][1]) - f13, fArr[1][1]), this.f114404h * Math.max(fArr3[2][0] - f12, fArr[2][0]), this.f114404h * Math.min(Math.max((fArr3[2][1] + f11) - f12, fArr4[2][1]) + f13, fArr[2][1]));
        Path path2 = this.f114399c;
        float fMin = this.f114404h * Math.min(Math.max(fArr3[3][0] - f12, fArr4[3][0]) + f13, fArr[3][0]);
        float fMin2 = this.f114404h * Math.min(Math.min(fArr3[3][1] + f11 + f12, fArr4[3][1]) + f13, fArr[3][1]);
        float fMax = this.f114404h * Math.max(fArr3[4][0] - f12, fArr[4][0]);
        float fMin3 = this.f114404h * Math.min(Math.min(fArr3[4][1] + f11 + f12, fArr4[4][1]) + f13, fArr[4][1]);
        int i12 = this.f114404h;
        path2.cubicTo(fMin, fMin2, fMax, fMin3, i12 * fArr[5][0], i12 * Math.min(Math.min(fArr3[0][1] + f11 + f12, fArr4[5][1]) + f13, fArr[5][1]));
        Path path3 = this.f114399c;
        int i13 = this.f114404h;
        float fMax2 = i13 - (i13 * Math.max(fArr3[4][0] - f12, fArr[4][0]));
        float fMin4 = this.f114404h * Math.min(Math.min(fArr3[4][1] + f11 + f12, fArr4[4][1]) + f13, fArr[4][1]);
        int i14 = this.f114404h;
        float fMin5 = i14 - (i14 * Math.min(Math.max(fArr3[3][0] - f12, fArr4[3][0]) + f13, fArr[3][0]));
        float fMin6 = this.f114404h * Math.min(Math.min(fArr3[3][1] + f11 + f12, fArr4[3][1]) + f13, fArr[3][1]);
        int i15 = this.f114404h;
        path3.cubicTo(fMax2, fMin4, fMin5, fMin6, i15 - (i15 * Math.max(fArr3[2][0] - f12, fArr[2][0])), this.f114404h * Math.min(Math.max((fArr3[2][1] + f11) - f12, fArr4[2][1]) + f13, fArr[2][1]));
        Path path4 = this.f114399c;
        int i16 = this.f114404h;
        float fMin7 = i16 - (i16 * Math.min(Math.min(fArr3[1][0] + f12, fArr4[1][0]) + f13, fArr[1][0]));
        float fMax3 = this.f114404h * Math.max(Math.max((fArr3[1][1] + f11) - f12, fArr4[1][1]) - f13, fArr[1][1]);
        int i17 = this.f114404h;
        float[] fArr5 = fArr[0];
        path4.cubicTo(fMin7, fMax3, i17 - (i17 * fArr5[0]), i17 * fArr5[1], i17, 0.0f);
        this.f114405i = (this.f114404h * Math.min(Math.min(fArr3[3][1] + f11 + f12, fArr4[3][1]) + f13, fArr[3][1])) + this.f114397a;
        postInvalidateOnAnimation();
    }

    /* renamed from: e */
    public void m121806e() {
        if (this.f114407k) {
            return;
        }
        this.f114407k = true;
        int i11 = this.f114406j;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i11, i11);
        this.f114413q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        int i12 = this.f114406j;
        float f11 = this.f114397a;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(i12 - f11, i12 - f11);
        this.f114410n = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.start();
        this.f114405i = this.f114406j;
        postInvalidate();
    }

    /* renamed from: f */
    public void m121807f() {
        ValueAnimator valueAnimator = this.f114415s;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f114415s.cancel();
    }

    public float getCurrentCircleCenterY() {
        return this.f114405i;
    }

    /* renamed from: h */
    public void m121809h(int i11, int i12) {
        this.f114398b.setShadowLayer(i11, 0.0f, 0.0f, i12);
    }

    /* renamed from: l */
    public void m121813l(int i11) {
        float f11 = i11;
        if ((this.f114404h / 1440.0f) * 500.0f > f11) {
            return;
        }
        this.f114406j = (int) Math.min(f11, getHeight() - this.f114397a);
        if (this.f114407k) {
            this.f114407k = false;
            m121806e();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f114414r;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f114414r.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f114413q;
        if (valueAnimator2 != null) {
            valueAnimator2.end();
            this.f114413q.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.f114410n;
        if (valueAnimator3 != null) {
            valueAnimator3.end();
            this.f114410n.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.f114415s;
        if (valueAnimator4 != null) {
            valueAnimator4.end();
            this.f114415s.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator5 = this.f114412p;
        if (valueAnimator5 != null) {
            valueAnimator5.end();
            this.f114412p.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator6 = this.f114411o;
        if (valueAnimator6 != null) {
            valueAnimator6.end();
            this.f114411o.removeAllUpdateListeners();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        this.f114404h = i11;
        this.f114397a = i11 / 14.4f;
        m121813l((int) Math.min(Math.min(i11, i12), getHeight() - this.f114397a));
        super.onSizeChanged(i11, i12, i13, i14);
    }

    public void setWaveColor(@ColorInt int i11) {
        this.f114398b.setColor(i11);
        invalidate();
    }

    public WaveView(Context context) {
        super(context);
        this.f114397a = 100.0f;
        this.f114407k = false;
        this.f114408l = false;
        this.f114416t = new C30116a();
        float f11 = getResources().getDisplayMetrics().density;
        Paint paint = new Paint();
        this.f114398b = paint;
        paint.setColor(-14575885);
        this.f114398b.setAntiAlias(true);
        this.f114398b.setStyle(Paint.Style.FILL);
        this.f114398b.setShadowLayer((int) ((f11 * 2.0f) + 0.5f), 0.0f, 0.0f, -1728053248);
        this.f114399c = new Path();
        this.f114400d = new Path();
        this.f114401e = new Path();
        this.f114402f = new Path();
        m121808g();
        this.f114403g = new RectF();
        setLayerType(1, null);
        getViewTreeObserver().addOnPreDrawListener(this);
    }

    /* renamed from: k */
    public void m121812k(float f11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Math.min(f11, 0.2f) * this.f114404h, 0.0f);
        this.f114415s = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f114415s.addUpdateListener(new C30119d());
        this.f114415s.setInterpolator(new BounceInterpolator());
        this.f114415s.start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f114399c, this.f114398b);
        if (!isInEditMode()) {
            this.f114399c.rewind();
            this.f114400d.rewind();
            this.f114401e.rewind();
        }
        float fFloatValue = ((Float) this.f114413q.getAnimatedValue()).floatValue();
        float f11 = this.f114404h / 2.0f;
        float fFloatValue2 = ((Float) this.f114414r.getAnimatedValue()).floatValue();
        float fFloatValue3 = ((Float) this.f114411o.getAnimatedValue()).floatValue();
        float fFloatValue4 = ((Float) this.f114412p.getAnimatedValue()).floatValue();
        RectF rectF = this.f114403g;
        float f12 = this.f114397a;
        float f13 = fFloatValue3 + 1.0f;
        float f14 = 1.0f + fFloatValue4;
        rectF.set((f11 - ((f12 * f13) * fFloatValue2)) + ((f12 * fFloatValue4) / 2.0f), (((f12 * f14) * fFloatValue2) + fFloatValue) - ((f12 * fFloatValue3) / 2.0f), (((f13 * f12) * fFloatValue2) + f11) - ((fFloatValue4 * f12) / 2.0f), (fFloatValue - ((f14 * f12) * fFloatValue2)) + ((f12 * fFloatValue3) / 2.0f));
        this.f114400d.moveTo(f11, ((Float) this.f114410n.getAnimatedValue()).floatValue());
        double d11 = fFloatValue;
        double dPow = ((Math.pow(this.f114397a, 2.0d) + (fFloatValue * r2)) - Math.pow(d11, 2.0d)) / (r2 - fFloatValue);
        double d12 = (this.f114404h * (-2.0d)) / 2.0d;
        double d13 = -d12;
        double dPow2 = (d12 * d12) - (((Math.pow(dPow - d11, 2.0d) + Math.pow(f11, 2.0d)) - Math.pow(this.f114397a, 2.0d)) * 4.0d);
        double dSqrt = (Math.sqrt(dPow2) + d13) / 2.0d;
        double dSqrt2 = (d13 - Math.sqrt(dPow2)) / 2.0d;
        float f15 = (float) dPow;
        this.f114400d.lineTo((float) dSqrt, f15);
        this.f114400d.lineTo((float) dSqrt2, f15);
        this.f114400d.close();
        this.f114402f.set(this.f114400d);
        Path path = this.f114402f;
        RectF rectF2 = this.f114403g;
        Path.Direction direction = Path.Direction.CCW;
        path.addOval(rectF2, direction);
        this.f114401e.addOval(this.f114403g, direction);
        canvas.drawPath(this.f114400d, this.f114398b);
        canvas.drawPath(this.f114401e, this.f114398b);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        getViewTreeObserver().removeOnPreDrawListener(this);
        if (this.f114408l) {
            m121813l(this.f114409m);
            return false;
        }
        return false;
    }
}
