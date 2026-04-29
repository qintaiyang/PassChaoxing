package com.scwang.smart.refresh.header;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32700d;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BezierRadarHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: A */
    public static final byte f113952A = 1;

    /* renamed from: B */
    public static final byte f113953B = 2;

    /* renamed from: C */
    public static final byte f113954C = 3;

    /* renamed from: D */
    public static final byte f113955D = 4;

    /* renamed from: z */
    public static final byte f113956z = 0;

    /* renamed from: d */
    public int f113957d;

    /* renamed from: e */
    public int f113958e;

    /* renamed from: f */
    public boolean f113959f;

    /* renamed from: g */
    public boolean f113960g;

    /* renamed from: h */
    public boolean f113961h;

    /* renamed from: i */
    public boolean f113962i;

    /* renamed from: j */
    public Path f113963j;

    /* renamed from: k */
    public Paint f113964k;

    /* renamed from: l */
    public int f113965l;

    /* renamed from: m */
    public int f113966m;

    /* renamed from: n */
    public int f113967n;

    /* renamed from: o */
    public int f113968o;

    /* renamed from: p */
    public float f113969p;

    /* renamed from: q */
    public float f113970q;

    /* renamed from: r */
    public float f113971r;

    /* renamed from: s */
    public float f113972s;

    /* renamed from: t */
    public int f113973t;

    /* renamed from: u */
    public float f113974u;

    /* renamed from: v */
    public float f113975v;

    /* renamed from: w */
    public float f113976w;

    /* renamed from: x */
    public Animator f113977x;

    /* renamed from: y */
    public RectF f113978y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.BezierRadarHeader$b */
    public class C30086b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public byte f113980a;

        public C30086b(byte b11) {
            this.f113980a = b11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b11 = this.f113980a;
            if (b11 == 0) {
                BezierRadarHeader.this.f113976w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b11) {
                BezierRadarHeader bezierRadarHeader = BezierRadarHeader.this;
                if (bezierRadarHeader.f113961h) {
                    valueAnimator.cancel();
                    return;
                }
                bezierRadarHeader.f113966m = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
            } else if (2 == b11) {
                BezierRadarHeader.this.f113969p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b11) {
                BezierRadarHeader.this.f113972s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b11) {
                BezierRadarHeader.this.f113973t = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f113965l = i11 - 1;
        this.f113961h = false;
        InterpolatorC35245b interpolatorC35245b = new InterpolatorC35245b(InterpolatorC35245b.f133139c);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(interpolatorC35245b);
        valueAnimatorOfFloat.addUpdateListener(new C30086b((byte) 2));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(interpolatorC35245b);
        valueAnimatorOfFloat2.addUpdateListener(new C30086b((byte) 0));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 360);
        valueAnimatorOfInt.setDuration(720L);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new C30086b((byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfInt);
        animatorSet.start();
        int i13 = this.f113966m;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i13, 0, -((int) (i13 * 0.8f)), 0, -((int) (i13 * 0.4f)), 0);
        valueAnimatorOfInt2.addUpdateListener(new C30086b((byte) 1));
        valueAnimatorOfInt2.setInterpolator(new InterpolatorC35245b(InterpolatorC35245b.f133139c));
        valueAnimatorOfInt2.setDuration(800L);
        valueAnimatorOfInt2.start();
        this.f113977x = animatorSet;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0 && !this.f113959f) {
            m121689r(iArr[0]);
            this.f113959f = false;
        }
        if (iArr.length <= 1 || this.f113960g) {
            return;
        }
        m121686o(iArr[1]);
        this.f113960g = false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.BezierRadarHeader$a */
    public static /* synthetic */ class C30085a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113979a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f113979a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113979a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f113962i = false;
        this.f113967n = -1;
        this.f113968o = 0;
        this.f113973t = 0;
        this.f113978y = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f114531b = C32953b.f126974f;
        this.f113963j = new Path();
        Paint paint = new Paint();
        this.f113964k = paint;
        paint.setAntiAlias(true);
        this.f113971r = InterpolatorC35245b.m140257c(7.0f);
        this.f113974u = InterpolatorC35245b.m140257c(20.0f);
        this.f113975v = InterpolatorC35245b.m140257c(7.0f);
        this.f113964k.setStrokeWidth(InterpolatorC35245b.m140257c(3.0f));
        setMinimumHeight(InterpolatorC35245b.m140257c(100.0f));
        if (isInEditMode()) {
            this.f113965l = 1000;
            this.f113976w = 1.0f;
            this.f113973t = 270;
        } else {
            this.f113976w = 0.0f;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.BezierRadarHeader);
        this.f113962i = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.f113962i);
        m121686o(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.BezierRadarHeader_srlAccentColor, -1));
        m121689r(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.f113960g = typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.BezierRadarHeader_srlAccentColor);
        this.f113959f = typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.BezierRadarHeader_srlPrimaryColor);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public void m121680b(Canvas canvas, int i11, int i12) {
        if (this.f113969p > 0.0f) {
            this.f113964k.setColor(this.f113957d);
            float fM140263i = InterpolatorC35245b.m140263i(i12);
            float f11 = i11;
            float f12 = 1.0f;
            float f13 = (f11 * 1.0f) / 7.0f;
            float f14 = this.f113970q;
            float f15 = (f13 * f14) - (f14 > 1.0f ? ((f14 - 1.0f) * f13) / f14 : 0.0f);
            float f16 = i12;
            float f17 = f16 - (f14 > 1.0f ? (((f14 - 1.0f) * f16) / 2.0f) / f14 : 0.0f);
            int i13 = 0;
            while (i13 < 7) {
                float f18 = (i13 + f12) - 4.0f;
                float f19 = f17;
                this.f113964k.setAlpha((int) (this.f113969p * (f12 - ((Math.abs(f18) / 7.0f) * 2.0f)) * 255.0f * (1.0d - (1.0d / Math.pow((fM140263i / 800.0d) + 1.0d, 15.0d)))));
                float f21 = this.f113971r * (1.0f - (1.0f / ((fM140263i / 10.0f) + 1.0f)));
                canvas.drawCircle(((f11 / 2.0f) - (f21 / 2.0f)) + (f18 * f15), f19 / 2.0f, f21, this.f113964k);
                i13++;
                f17 = f19;
                f12 = 1.0f;
            }
            this.f113964k.setAlpha(255);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: e */
    public void mo121681e(float f11, int i11, int i12) {
        this.f113967n = i11;
        invalidate();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: g */
    public boolean mo121682g() {
        return this.f113962i;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        int i11 = C30085a.f113979a[refreshState2.ordinal()];
        if (i11 == 1 || i11 == 2) {
            this.f113969p = 1.0f;
            this.f113976w = 0.0f;
            this.f113972s = 0.0f;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        Animator animator = this.f113977x;
        if (animator != null) {
            animator.removeAllListeners();
            this.f113977x.end();
            this.f113977x = null;
        }
        int width = getWidth();
        int i11 = this.f113968o;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f113974u, (float) Math.sqrt((width * width) + (i11 * i11)));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new C30086b((byte) 3));
        valueAnimatorOfFloat.start();
        return 400;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        this.f113968o = i11;
        if (z11 || this.f113961h) {
            this.f113961h = true;
            this.f113965l = Math.min(i12, i11);
            this.f113966m = (int) (Math.max(0, i11 - i12) * 1.9f);
            this.f113970q = f11;
            invalidate();
        }
    }

    /* renamed from: l */
    public void m121683l(Canvas canvas, int i11, int i12) {
        if (this.f113977x != null || isInEditMode()) {
            float f11 = this.f113974u;
            float f12 = this.f113976w;
            float f13 = f11 * f12;
            float f14 = this.f113975v * f12;
            this.f113964k.setColor(this.f113957d);
            Paint paint = this.f113964k;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            float f15 = i11 / 2.0f;
            float f16 = i12 / 2.0f;
            canvas.drawCircle(f15, f16, f13, this.f113964k);
            Paint paint2 = this.f113964k;
            Paint.Style style2 = Paint.Style.STROKE;
            paint2.setStyle(style2);
            float f17 = f13 + f14;
            canvas.drawCircle(f15, f16, f17, this.f113964k);
            this.f113964k.setColor((this.f113958e & 16777215) | 1426063360);
            this.f113964k.setStyle(style);
            this.f113978y.set(f15 - f13, f16 - f13, f15 + f13, f13 + f16);
            canvas.drawArc(this.f113978y, 270.0f, this.f113973t, true, this.f113964k);
            this.f113964k.setStyle(style2);
            this.f113978y.set(f15 - f17, f16 - f17, f15 + f17, f16 + f17);
            canvas.drawArc(this.f113978y, 270.0f, this.f113973t, false, this.f113964k);
            this.f113964k.setStyle(style);
        }
    }

    /* renamed from: m */
    public void m121684m(Canvas canvas, int i11, int i12) {
        if (this.f113972s > 0.0f) {
            this.f113964k.setColor(this.f113957d);
            canvas.drawCircle(i11 / 2.0f, i12 / 2.0f, this.f113972s, this.f113964k);
        }
    }

    /* renamed from: n */
    public void m121685n(Canvas canvas, int i11) {
        this.f113963j.reset();
        this.f113963j.lineTo(0.0f, this.f113965l);
        Path path = this.f113963j;
        int i12 = this.f113967n;
        float f11 = i12 >= 0 ? i12 : i11 / 2.0f;
        float f12 = i11;
        path.quadTo(f11, this.f113966m + r3, f12, this.f113965l);
        this.f113963j.lineTo(f12, 0.0f);
        this.f113964k.setColor(this.f113958e);
        canvas.drawPath(this.f113963j, this.f113964k);
    }

    /* renamed from: o */
    public BezierRadarHeader m121686o(@ColorInt int i11) {
        this.f113957d = i11;
        this.f113960g = true;
        return this;
    }

    /* renamed from: q */
    public BezierRadarHeader m121688q(boolean z11) {
        this.f113962i = z11;
        if (!z11) {
            this.f113967n = -1;
        }
        return this;
    }

    /* renamed from: r */
    public BezierRadarHeader m121689r(@ColorInt int i11) {
        this.f113958e = i11;
        this.f113959f = true;
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int height;
        int width = getWidth();
        if (isInEditMode()) {
            height = getHeight();
        } else {
            height = this.f113968o;
        }
        m121685n(canvas, width);
        m121680b(canvas, width, height);
        m121683l(canvas, width, height);
        m121684m(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f113977x;
        if (animator != null) {
            animator.removeAllListeners();
            this.f113977x.end();
            this.f113977x = null;
        }
    }

    /* renamed from: p */
    public BezierRadarHeader m121687p(@ColorRes int i11) {
        m121686o(ContextCompat.getColor(getContext(), i11));
        return this;
    }

    /* renamed from: s */
    public BezierRadarHeader m121690s(@ColorRes int i11) {
        m121689r(ContextCompat.getColor(getContext(), i11));
        return this;
    }
}
