package com.chaoxing.videoplayer.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AnticipateInterpolator;
import com.chaoxing.videoplayer.C24946R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ENPlayView extends View {

    /* renamed from: q */
    public static int f95413q = 0;

    /* renamed from: r */
    public static int f95414r = 1;

    /* renamed from: s */
    public static int f95415s = -1;

    /* renamed from: t */
    public static int f95416t = -328966;

    /* renamed from: u */
    public static int f95417u = 4;

    /* renamed from: v */
    public static int f95418v = 4;

    /* renamed from: w */
    public static int f95419w = 1200;

    /* renamed from: a */
    public int f95420a;

    /* renamed from: b */
    public Paint f95421b;

    /* renamed from: c */
    public Paint f95422c;

    /* renamed from: d */
    public int f95423d;

    /* renamed from: e */
    public int f95424e;

    /* renamed from: f */
    public int f95425f;

    /* renamed from: g */
    public int f95426g;

    /* renamed from: h */
    public int f95427h;

    /* renamed from: i */
    public RectF f95428i;

    /* renamed from: j */
    public RectF f95429j;

    /* renamed from: k */
    public float f95430k;

    /* renamed from: l */
    public Path f95431l;

    /* renamed from: m */
    public Path f95432m;

    /* renamed from: n */
    public PathMeasure f95433n;

    /* renamed from: o */
    public float f95434o;

    /* renamed from: p */
    public int f95435p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.ENPlayView$a */
    public class C25024a implements ValueAnimator.AnimatorUpdateListener {
        public C25024a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f95430k = 1.0f - valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.ENPlayView$b */
    public class C25025b implements ValueAnimator.AnimatorUpdateListener {
        public C25025b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f95430k = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.f95420a = f95414r;
        this.f95430k = 1.0f;
    }

    /* renamed from: b */
    public final int m102626b(int dp2) {
        return (int) TypedValue.applyDimension(1, dp2, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public void m102627c() {
        int i11 = this.f95420a;
        int i12 = f95414r;
        if (i11 == i12) {
            return;
        }
        this.f95420a = i12;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(this.f95435p);
        valueAnimatorOfFloat.setInterpolator(new AnticipateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C25025b());
        if (valueAnimatorOfFloat.isRunning()) {
            return;
        }
        valueAnimatorOfFloat.start();
    }

    /* renamed from: d */
    public void m102628d() {
        int i11 = this.f95420a;
        int i12 = f95413q;
        if (i11 == i12) {
            return;
        }
        this.f95420a = i12;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(this.f95435p);
        valueAnimatorOfFloat.setInterpolator(new AnticipateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C25024a());
        if (valueAnimatorOfFloat.isRunning()) {
            return;
        }
        valueAnimatorOfFloat.start();
    }

    public int getCurrentState() {
        return this.f95420a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f95425f, this.f95426g, this.f95423d / 2, this.f95422c);
        float f11 = this.f95430k;
        if (f11 < 0.0f) {
            int i11 = this.f95425f;
            int i12 = this.f95427h;
            int i13 = this.f95426g;
            canvas.drawLine(i11 + i12, (i13 - (i12 * 1.6f)) + (i12 * 10 * f11), i11 + i12, i13 + (i12 * 1.6f) + (i12 * 10 * f11), this.f95421b);
            int i14 = this.f95425f;
            int i15 = this.f95427h;
            int i16 = this.f95426g;
            canvas.drawLine(i14 - i15, i16 - (i15 * 1.6f), i14 - i15, i16 + (i15 * 1.6f), this.f95421b);
            canvas.drawArc(this.f95429j, -105.0f, 360.0f, false, this.f95421b);
            return;
        }
        if (f11 <= 0.3d) {
            int i17 = this.f95425f;
            int i18 = this.f95427h;
            int i19 = this.f95426g;
            canvas.drawLine(i17 + i18, (i19 - (i18 * 1.6f)) + (((i18 * 3.2f) / 0.3f) * f11), i17 + i18, i19 + (i18 * 1.6f), this.f95421b);
            int i21 = this.f95425f;
            int i22 = this.f95427h;
            int i23 = this.f95426g;
            canvas.drawLine(i21 - i22, i23 - (i22 * 1.6f), i21 - i22, i23 + (i22 * 1.6f), this.f95421b);
            float f12 = this.f95430k;
            if (f12 != 0.0f) {
                canvas.drawArc(this.f95428i, 0.0f, f12 * 600.0f, false, this.f95421b);
            }
            canvas.drawArc(this.f95429j, (r1 * 360.0f) - 105.0f, (1.0f - this.f95430k) * 360.0f, false, this.f95421b);
            return;
        }
        if (f11 <= 0.6d) {
            canvas.drawArc(this.f95428i, (f11 - 0.3f) * 600.0f, 180.0f - ((f11 - 0.3f) * 600.0f), false, this.f95421b);
            this.f95432m.reset();
            PathMeasure pathMeasure = this.f95433n;
            float f13 = this.f95434o;
            pathMeasure.getSegment(0.02f * f13, (0.38f * f13) + (((f13 * 0.42f) / 0.3f) * (this.f95430k - 0.3f)), this.f95432m, true);
            canvas.drawPath(this.f95432m, this.f95421b);
            canvas.drawArc(this.f95429j, (r3 * 360.0f) - 105.0f, (1.0f - this.f95430k) * 360.0f, false, this.f95421b);
            return;
        }
        if (f11 > 0.8d) {
            this.f95432m.reset();
            this.f95433n.getSegment(this.f95427h * 10 * (this.f95430k - 1.0f), this.f95434o, this.f95432m, true);
            canvas.drawPath(this.f95432m, this.f95421b);
            return;
        }
        this.f95432m.reset();
        PathMeasure pathMeasure2 = this.f95433n;
        float f14 = this.f95434o;
        float f15 = this.f95430k;
        pathMeasure2.getSegment((0.02f * f14) + (((f14 * 0.2f) / 0.2f) * (f15 - 0.6f)), (0.8f * f14) + (((f14 * 0.2f) / 0.2f) * (f15 - 0.6f)), this.f95432m, true);
        canvas.drawPath(this.f95432m, this.f95421b);
        canvas.drawArc(this.f95429j, (r1 * 360.0f) - 105.0f, (1.0f - this.f95430k) * 360.0f, false, this.f95421b);
    }

    public void setDuration(int duration) {
        this.f95435p = duration;
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        int i11 = (w11 * 9) / 10;
        this.f95423d = i11;
        this.f95424e = (h11 * 9) / 10;
        this.f95427h = i11 / m102626b(4);
        this.f95425f = w11 / 2;
        this.f95426g = h11 / 2;
        int i12 = this.f95425f;
        int i13 = this.f95427h;
        int i14 = this.f95426g;
        this.f95428i = new RectF(i12 - i13, i14 + (i13 * 0.6f), i12 + i13, i14 + (i13 * 2.6f));
        int i15 = this.f95425f;
        int i16 = this.f95423d;
        int i17 = this.f95426g;
        int i18 = this.f95424e;
        this.f95429j = new RectF(i15 - (i16 / 2), i17 - (i18 / 2), i15 + (i16 / 2), i17 + (i18 / 2));
        Path path = this.f95431l;
        int i19 = this.f95425f;
        path.moveTo(i19 - r7, this.f95426g + (this.f95427h * 1.8f));
        Path path2 = this.f95431l;
        int i21 = this.f95425f;
        path2.lineTo(i21 - r7, this.f95426g - (this.f95427h * 1.8f));
        this.f95431l.lineTo(this.f95425f + this.f95427h, this.f95426g);
        this.f95431l.close();
        this.f95433n.setPath(this.f95431l, false);
        this.f95434o = this.f95433n.getLength();
    }

    public ENPlayView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95420a = f95414r;
        this.f95430k = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C24946R.styleable.play);
        int color = typedArrayObtainStyledAttributes.getColor(C24946R.styleable.play_play_line_color, f95415s);
        int color2 = typedArrayObtainStyledAttributes.getColor(C24946R.styleable.play_play_bg_line_color, f95416t);
        int integer = typedArrayObtainStyledAttributes.getInteger(C24946R.styleable.play_play_line_width, m102626b(f95417u));
        int integer2 = typedArrayObtainStyledAttributes.getInteger(C24946R.styleable.play_play_bg_line_width, m102626b(f95418v));
        typedArrayObtainStyledAttributes.recycle();
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f95421b = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f95421b;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.f95421b.setColor(color);
        this.f95421b.setStrokeWidth(integer);
        this.f95421b.setPathEffect(new CornerPathEffect(1.0f));
        Paint paint3 = new Paint(1);
        this.f95422c = paint3;
        paint3.setStyle(style);
        this.f95422c.setStrokeCap(cap);
        this.f95422c.setColor(color2);
        this.f95422c.setStrokeWidth(integer2);
        this.f95431l = new Path();
        this.f95432m = new Path();
        this.f95433n = new PathMeasure();
        this.f95435p = f95419w;
    }
}
