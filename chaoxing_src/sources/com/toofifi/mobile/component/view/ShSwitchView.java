package com.toofifi.mobile.component.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.toofifi.mobile.C30454R;
import p564f3.C32954a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ShSwitchView extends View {

    /* renamed from: A */
    public int f116703A;

    /* renamed from: B */
    public Paint f116704B;

    /* renamed from: C */
    public RectF f116705C;

    /* renamed from: D */
    public boolean f116706D;

    /* renamed from: E */
    public boolean f116707E;

    /* renamed from: F */
    public InterfaceC30588e f116708F;

    /* renamed from: a */
    public ValueAnimator f116709a;

    /* renamed from: b */
    public ValueAnimator f116710b;

    /* renamed from: c */
    public ValueAnimator f116711c;

    /* renamed from: d */
    public GestureDetector f116712d;

    /* renamed from: e */
    public GestureDetector.SimpleOnGestureListener f116713e;

    /* renamed from: f */
    public int f116714f;

    /* renamed from: g */
    public int f116715g;

    /* renamed from: h */
    public int f116716h;

    /* renamed from: i */
    public int f116717i;

    /* renamed from: j */
    public float f116718j;

    /* renamed from: k */
    public int f116719k;

    /* renamed from: l */
    public int f116720l;

    /* renamed from: m */
    public RectF f116721m;

    /* renamed from: n */
    public float f116722n;

    /* renamed from: o */
    public float f116723o;

    /* renamed from: p */
    public float f116724p;

    /* renamed from: q */
    public float f116725q;

    /* renamed from: r */
    public boolean f116726r;

    /* renamed from: s */
    public boolean f116727s;

    /* renamed from: t */
    public boolean f116728t;

    /* renamed from: u */
    public RectF f116729u;

    /* renamed from: v */
    public float f116730v;

    /* renamed from: w */
    public float f116731w;

    /* renamed from: x */
    public float f116732x;

    /* renamed from: y */
    public int f116733y;

    /* renamed from: z */
    public int f116734z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.ShSwitchView$a */
    public class C30584a extends GestureDetector.SimpleOnGestureListener {
        public C30584a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (!ShSwitchView.this.isEnabled()) {
                return false;
            }
            ShSwitchView shSwitchView = ShSwitchView.this;
            shSwitchView.f116728t = shSwitchView.f116727s;
            ShSwitchView.this.f116709a.setFloatValues(ShSwitchView.this.f116730v, 0.0f);
            ShSwitchView.this.f116709a.start();
            ShSwitchView.this.f116710b.setFloatValues(ShSwitchView.this.f116724p, 1.0f);
            ShSwitchView.this.f116710b.start();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            ShSwitchView shSwitchView = ShSwitchView.this;
            shSwitchView.f116727s = shSwitchView.f116726r;
            if (ShSwitchView.this.f116728t == ShSwitchView.this.f116727s) {
                ShSwitchView.this.f116727s = !r8.f116727s;
                ShSwitchView.this.f116726r = !r8.f116726r;
            }
            if (ShSwitchView.this.f116726r) {
                ShSwitchView.this.f116711c.setFloatValues(ShSwitchView.this.f116725q, 1.0f);
                ShSwitchView.this.f116711c.start();
                ShSwitchView.this.f116709a.setFloatValues(ShSwitchView.this.f116730v, 0.0f);
            } else {
                ShSwitchView.this.f116711c.setFloatValues(ShSwitchView.this.f116725q, 0.0f);
                ShSwitchView.this.f116711c.start();
                ShSwitchView.this.f116709a.setFloatValues(ShSwitchView.this.f116730v, 1.0f);
            }
            ShSwitchView.this.f116709a.start();
            ShSwitchView.this.f116710b.setFloatValues(ShSwitchView.this.f116724p, 0.0f);
            ShSwitchView.this.f116710b.start();
            if (ShSwitchView.this.f116708F != null && ShSwitchView.this.f116727s != ShSwitchView.this.f116728t) {
                ShSwitchView.this.f116708F.mo124139a(ShSwitchView.this.f116727s);
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            ValueAnimator valueAnimator;
            if (motionEvent2.getX() > ShSwitchView.this.f116716h) {
                if (!ShSwitchView.this.f116726r) {
                    ShSwitchView.this.f116726r = !r4.f116726r;
                    ShSwitchView.this.f116711c.setFloatValues(ShSwitchView.this.f116725q, 1.0f);
                    ShSwitchView.this.f116711c.start();
                    ShSwitchView.this.f116709a.setFloatValues(ShSwitchView.this.f116730v, 0.0f);
                    valueAnimator = ShSwitchView.this.f116709a;
                    valueAnimator.start();
                }
            } else if (ShSwitchView.this.f116726r) {
                ShSwitchView.this.f116726r = !r4.f116726r;
                ShSwitchView.this.f116711c.setFloatValues(ShSwitchView.this.f116725q, 0.0f);
                valueAnimator = ShSwitchView.this.f116711c;
                valueAnimator.start();
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.ShSwitchView$b */
    public class C30585b implements ValueAnimator.AnimatorUpdateListener {
        public C30585b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShSwitchView.this.setInnerContentRate(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.ShSwitchView$c */
    public class C30586c implements ValueAnimator.AnimatorUpdateListener {
        public C30586c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShSwitchView.this.setKnobExpandRate(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.ShSwitchView$d */
    public class C30587d implements ValueAnimator.AnimatorUpdateListener {
        public C30587d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShSwitchView.this.setKnobMoveRate(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.ShSwitchView$e */
    public interface InterfaceC30588e {
        /* renamed from: a */
        void mo124139a(boolean z11);
    }

    public ShSwitchView(Context context) {
        this(context, null);
    }

    public void setOn(boolean z11) {
        m124137g(z11, false, true);
    }

    public ShSwitchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final int m124135b(float f11, int i11, int i12) {
        return ((((i11 >> 16) & 255) + ((int) ((((i12 >> 16) & 255) - r0) * f11))) << 16) | (-16777216) | ((((i11 >> 8) & 255) + ((int) ((((i12 >> 8) & 255) - r1) * f11))) << 8) | ((i11 & 255) + ((int) (((i12 & 255) - r6) * f11)));
    }

    /* renamed from: f */
    public final void m124136f() {
        this.f116709a = ValueAnimator.ofFloat(this.f116730v, 1.0f);
        this.f116710b = ValueAnimator.ofFloat(this.f116724p, 1.0f);
        this.f116711c = ValueAnimator.ofFloat(this.f116725q, 1.0f);
        this.f116709a.setDuration(300L);
        this.f116710b.setDuration(300L);
        this.f116711c.setDuration(300L);
        this.f116709a.setInterpolator(new DecelerateInterpolator());
        this.f116710b.setInterpolator(new DecelerateInterpolator());
        this.f116711c.setInterpolator(new DecelerateInterpolator());
        this.f116709a.addUpdateListener(new C30585b());
        this.f116710b.addUpdateListener(new C30586c());
        this.f116711c.addUpdateListener(new C30587d());
    }

    /* renamed from: g */
    public void m124137g(boolean z11, boolean z12, boolean z13) {
        boolean z14;
        if (this.f116727s == z11) {
            return;
        }
        if (!this.f116707E && z12) {
            this.f116706D = true;
            this.f116727s = z11;
            return;
        }
        this.f116727s = z11;
        this.f116726r = z11;
        if (z12) {
            if (z11) {
                this.f116711c.setFloatValues(this.f116725q, 1.0f);
                this.f116711c.start();
                this.f116709a.setFloatValues(this.f116730v, 0.0f);
            } else {
                this.f116711c.setFloatValues(this.f116725q, 0.0f);
                this.f116711c.start();
                this.f116709a.setFloatValues(this.f116730v, 1.0f);
            }
            this.f116709a.start();
            this.f116710b.setFloatValues(this.f116724p, 0.0f);
            this.f116710b.start();
        } else {
            if (z11) {
                setKnobMoveRate(1.0f);
                setInnerContentRate(0.0f);
            } else {
                setKnobMoveRate(0.0f);
                setInnerContentRate(1.0f);
            }
            setKnobExpandRate(0.0f);
        }
        InterfaceC30588e interfaceC30588e = this.f116708F;
        if (interfaceC30588e == null || (z14 = this.f116727s) == this.f116728t || !z13) {
            return;
        }
        interfaceC30588e.mo124139a(z14);
    }

    public float getInnerContentRate() {
        return this.f116730v;
    }

    public float getKnobExpandRate() {
        return this.f116724p;
    }

    public float getKnobMoveRate() {
        return this.f116725q;
    }

    public InterfaceC30588e getOnSwitchStateChangeListener() {
        return this.f116708F;
    }

    public int getTintColor() {
        return this.f116733y;
    }

    /* renamed from: h */
    public boolean m124138h() {
        return this.f116727s;
    }

    public void setInnerContentRate(float f11) {
        this.f116730v = f11;
        invalidate();
    }

    public void setKnobExpandRate(float f11) {
        this.f116724p = f11;
        invalidate();
    }

    public void setKnobMoveRate(float f11) {
        this.f116725q = f11;
        invalidate();
    }

    public void setOnSwitchStateChangeListener(InterfaceC30588e interfaceC30588e) {
        this.f116708F = interfaceC30588e;
    }

    public void setTintColor(int i11) {
        this.f116733y = i11;
        this.f116734z = i11;
    }

    public ShSwitchView(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        this.f116713e = new C30584a();
        this.f116730v = 1.0f;
        this.f116703A = -3355444;
        this.f116706D = false;
        this.f116707E = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30454R.styleable.ShSwitchView);
        int color = typedArrayObtainStyledAttributes.getColor(C30454R.styleable.ShSwitchView_tintColor, -6493879);
        this.f116733y = color;
        this.f116734z = color;
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1.5f, context.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics());
        this.f116720l = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30454R.styleable.ShSwitchView_outerStrokeWidth, iApplyDimension);
        this.f116719k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30454R.styleable.ShSwitchView_shadowSpace, iApplyDimension2);
        typedArrayObtainStyledAttributes.recycle();
        this.f116721m = new RectF();
        this.f116729u = new RectF();
        new RectF();
        this.f116705C = new RectF();
        this.f116704B = new Paint(1);
        new Path();
        GestureDetector gestureDetector = new GestureDetector(context, this.f116713e);
        this.f116712d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        setLayerType(1, null);
        m124136f();
        context.getResources().getDrawable(C30454R.drawable.shadow);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        boolean z11;
        super.onAttachedToWindow();
        this.f116707E = true;
        if (this.f116706D) {
            boolean z12 = this.f116727s;
            this.f116726r = z12;
            if (z12) {
                this.f116711c.setFloatValues(this.f116725q, 1.0f);
                this.f116711c.start();
                this.f116709a.setFloatValues(this.f116730v, 0.0f);
            } else {
                this.f116711c.setFloatValues(this.f116725q, 0.0f);
                this.f116711c.start();
                this.f116709a.setFloatValues(this.f116730v, 1.0f);
            }
            this.f116709a.start();
            this.f116710b.setFloatValues(this.f116724p, 0.0f);
            this.f116710b.start();
            InterfaceC30588e interfaceC30588e = this.f116708F;
            if (interfaceC30588e != null && (z11 = this.f116727s) != this.f116728t) {
                interfaceC30588e.mo124139a(z11);
            }
            this.f116706D = false;
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f116707E = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i11;
        super.onDraw(canvas);
        float f11 = this.f116731w / 2.0f;
        float f12 = this.f116730v;
        float f13 = f11 * f12;
        float f14 = (this.f116732x / 2.0f) * f12;
        RectF rectF = this.f116729u;
        float f15 = this.f116716h;
        rectF.left = f15 - f13;
        float f16 = this.f116717i;
        rectF.top = f16 - f14;
        rectF.right = f15 + f13;
        rectF.bottom = f16 + f14;
        float f17 = this.f116723o;
        float f18 = f17 + ((this.f116722n - f17) * this.f116724p);
        RectF rectF2 = this.f116721m;
        if (rectF2.left + (rectF2.width() / 2.0f) > this.f116716h) {
            RectF rectF3 = this.f116721m;
            rectF3.left = rectF3.right - f18;
        } else {
            RectF rectF4 = this.f116721m;
            rectF4.right = rectF4.left + f18;
        }
        float fWidth = this.f116721m.width();
        float f19 = this.f116725q;
        float f21 = ((this.f116714f - fWidth) - ((this.f116719k + this.f116720l) * 2)) * f19;
        int iM124135b = m124135b(f19, -3355444, this.f116733y);
        this.f116703A = iM124135b;
        RectF rectF5 = this.f116721m;
        float f22 = this.f116719k + this.f116720l + f21;
        rectF5.left = f22;
        rectF5.right = f22 + fWidth;
        this.f116704B.setColor(iM124135b);
        this.f116704B.setStyle(Paint.Style.FILL);
        int i12 = this.f116719k;
        float f23 = i12;
        float f24 = this.f116714f - i12;
        float f25 = this.f116715g - i12;
        float f26 = this.f116718j;
        Paint paint = this.f116704B;
        RectF rectF6 = this.f116705C;
        rectF6.left = f23;
        rectF6.top = f23;
        rectF6.right = f24;
        rectF6.bottom = f25;
        canvas.drawRoundRect(rectF6, f26, f26, paint);
        this.f116704B.setColor(C32954a.f126982p0);
        RectF rectF7 = this.f116729u;
        canvas.drawRoundRect(rectF7, rectF7.height() / 2.0f, this.f116729u.height() / 2.0f, this.f116704B);
        Paint paint2 = this.f116704B;
        float f27 = this.f116719k / 2;
        if (isEnabled()) {
            i11 = 536870912;
        } else {
            i11 = 268435456;
        }
        paint2.setShadowLayer(2.0f, 0.0f, f27, i11);
        RectF rectF8 = this.f116721m;
        float f28 = this.f116718j - this.f116720l;
        canvas.drawRoundRect(rectF8, f28, f28, this.f116704B);
        this.f116704B.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        this.f116704B.setColor(-3355444);
        this.f116704B.setStyle(Paint.Style.STROKE);
        this.f116704B.setStrokeWidth(1.0f);
        RectF rectF9 = this.f116721m;
        float f29 = this.f116718j - this.f116720l;
        canvas.drawRoundRect(rectF9, f29, f29, this.f116704B);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f116714f = View.MeasureSpec.getSize(i11);
        int size = View.MeasureSpec.getSize(i12);
        this.f116715g = size;
        int i13 = this.f116714f;
        float f11 = i13;
        if (size / f11 < 0.33333f) {
            this.f116715g = (int) (f11 * 0.33333f);
            super.setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(i13, View.MeasureSpec.getMode(i11)), View.MeasureSpec.makeMeasureSpec(this.f116715g, View.MeasureSpec.getMode(i12)));
        }
        this.f116716h = this.f116714f / 2;
        this.f116717i = this.f116715g / 2;
        int i14 = this.f116719k;
        this.f116718j = r0 - i14;
        RectF rectF = this.f116729u;
        float f12 = this.f116720l + i14;
        rectF.left = f12;
        rectF.top = f12;
        rectF.right = (r5 - r2) - i14;
        rectF.bottom = (r6 - r2) - i14;
        this.f116731w = rectF.width();
        this.f116732x = this.f116729u.height();
        RectF rectF2 = this.f116721m;
        int i15 = this.f116720l;
        int i16 = this.f116719k;
        float f13 = i15 + i16;
        rectF2.left = f13;
        rectF2.top = f13;
        float f14 = (this.f116715g - i15) - i16;
        rectF2.right = f14;
        rectF2.bottom = f14;
        this.f116723o = rectF2.height();
        float f15 = this.f116714f * 0.7f;
        this.f116722n = f15;
        if (f15 > this.f116721m.width() * 1.25f) {
            this.f116722n = this.f116721m.width() * 1.25f;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            if (!this.f116726r) {
                this.f116709a.setFloatValues(this.f116730v, 1.0f);
                this.f116709a.start();
            }
            this.f116710b.setFloatValues(this.f116724p, 0.0f);
            this.f116710b.start();
            boolean z11 = this.f116726r;
            this.f116727s = z11;
            InterfaceC30588e interfaceC30588e = this.f116708F;
            if (interfaceC30588e != null && z11 != this.f116728t) {
                interfaceC30588e.mo124139a(z11);
            }
        }
        return this.f116712d.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        int iM124135b;
        super.setEnabled(z11);
        if (z11) {
            iM124135b = this.f116734z;
        } else {
            iM124135b = m124135b(0.5f, this.f116734z, -1);
        }
        this.f116733y = iM124135b;
    }
}
