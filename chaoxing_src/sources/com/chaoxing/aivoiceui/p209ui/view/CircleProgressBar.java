package com.chaoxing.aivoiceui.p209ui.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.mobile.fanya.view.WheelView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CircleProgressBar extends View {

    /* renamed from: a */
    public int f18836a;

    /* renamed from: b */
    public int f18837b;

    /* renamed from: c */
    public Paint f18838c;

    /* renamed from: d */
    public Paint f18839d;

    /* renamed from: e */
    public String f18840e;

    /* renamed from: f */
    public BitmapDrawable f18841f;

    /* renamed from: g */
    public boolean f18842g;

    /* renamed from: h */
    public int f18843h;

    /* renamed from: i */
    public Paint f18844i;

    /* renamed from: j */
    public int f18845j;

    /* renamed from: k */
    public int f18846k;

    /* renamed from: l */
    public RectF f18847l;

    /* renamed from: m */
    public Shader f18848m;

    /* renamed from: n */
    public Matrix f18849n;

    /* renamed from: o */
    public float f18850o;

    /* renamed from: p */
    public float f18851p;

    /* renamed from: q */
    public ObjectAnimator f18852q;

    public CircleProgressBar(Context context) {
        super(context);
        this.f18836a = 40;
        this.f18837b = 40;
        this.f18838c = new Paint();
        this.f18839d = new Paint();
        this.f18840e = "";
        this.f18842g = false;
        this.f18843h = -1;
        this.f18850o = 8.0f;
        this.f18851p = 0.0f;
        m22107b(context, null);
    }

    /* renamed from: c */
    public final void m22108c(float f11, float f12) {
        if (f11 > f12) {
            RectF rectF = this.f18847l;
            float f13 = (f11 - f12) / 2.0f;
            rectF.left = f13;
            rectF.right = f11 - f13;
            rectF.top = 0.0f;
            rectF.bottom = f12;
        } else {
            RectF rectF2 = this.f18847l;
            rectF2.left = 0.0f;
            rectF2.right = f11;
            float f14 = (f12 - f11) / 2.0f;
            rectF2.top = f14;
            rectF2.bottom = f12 - f14;
        }
        RectF rectF3 = this.f18847l;
        float f15 = rectF3.left;
        float f16 = this.f18850o;
        rectF3.left = f15 + (f16 / 2.0f);
        rectF3.right -= f16 / 2.0f;
        rectF3.top += f16 / 2.0f;
        rectF3.bottom -= f16 / 2.0f;
        float f17 = f11 / 2.0f;
        float f18 = f12 / 2.0f;
        this.f18848m = new SweepGradient(f17, f18, this.f18846k, this.f18845j);
        Matrix matrix = new Matrix();
        this.f18849n = matrix;
        matrix.setRotate(-70.0f, f17, f18);
        this.f18848m.setLocalMatrix(this.f18849n);
        this.f18844i.setShader(this.f18848m);
    }

    /* renamed from: e */
    public void m22110e() {
        this.f18842g = false;
        this.f18840e = "";
        this.f18843h = -1;
        this.f18851p = 0.0f;
        this.f18852q.cancel();
        this.f18838c.setFlags(1);
        this.f18838c.setColor(Color.parseColor("#EBEEF2"));
        this.f18838c.setStrokeWidth(this.f18850o);
        this.f18838c.setStrokeCap(Paint.Cap.ROUND);
        this.f18838c.setStyle(Paint.Style.STROKE);
        invalidate();
    }

    /* renamed from: a */
    public void m22106a() {
        ObjectAnimator objectAnimator = this.f18852q;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f18852q.cancel();
        }
        this.f18843h = 2;
        this.f18842g = true;
        invalidate();
    }

    /* renamed from: b */
    public final void m22107b(Context context, AttributeSet attributeSet) {
        this.f18845j = Color.parseColor(WheelView.f45509w);
        this.f18846k = Color.parseColor("#0099FFB3");
        this.f18850o = C5659d.m18810a(getContext(), 2.5f);
        this.f18839d.setFlags(1);
        this.f18839d.setColor(Color.parseColor("#0099ff"));
        this.f18839d.setTextAlign(Paint.Align.CENTER);
        this.f18839d.setTextSize(C5659d.m18810a(getContext(), 15.0f));
        this.f18839d.setTypeface(Typeface.DEFAULT_BOLD);
        this.f18838c.setFlags(1);
        this.f18838c.setColor(Color.parseColor("#EBEEF2"));
        this.f18838c.setStrokeWidth(this.f18850o);
        Paint paint = this.f18838c;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = this.f18838c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f18844i = paint3;
        paint3.setAntiAlias(true);
        this.f18844i.setStrokeWidth(this.f18850o);
        this.f18844i.setStrokeCap(cap);
        this.f18844i.setStyle(style);
        this.f18847l = new RectF();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "rate", 0.0f, 1.0f);
        this.f18852q = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(800L);
        this.f18852q.setInterpolator(new LinearInterpolator());
        this.f18852q.setRepeatCount(-1);
        this.f18841f = (BitmapDrawable) ResourcesCompat.getDrawable(getResources(), C5947R.drawable.cxai_ic_check, null);
    }

    /* renamed from: d */
    public final void m22109d() {
        Matrix matrix;
        if (this.f18844i == null || (matrix = this.f18849n) == null || this.f18848m == null) {
            return;
        }
        matrix.setRotate((this.f18851p * 360.0f) - 70.0f, getWidth() / 2, getHeight() / 2);
        this.f18848m.setLocalMatrix(this.f18849n);
        this.f18844i.setShader(this.f18848m);
        invalidate();
    }

    /* renamed from: f */
    public void m22111f() {
        ObjectAnimator objectAnimator = this.f18852q;
        if (objectAnimator == null || objectAnimator.isStarted()) {
            return;
        }
        this.f18852q.start();
        this.f18843h = 1;
    }

    public float getRate() {
        return this.f18851p;
    }

    public void setCenterText(String str) {
        this.f18840e = str;
    }

    public void setDrawCheckMark(boolean z11) {
        this.f18842g = z11;
    }

    public void setRate(float f11) {
        this.f18851p = f11;
        m22109d();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        BitmapDrawable bitmapDrawable;
        super.onDraw(canvas);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        float fMin = Math.min(width, height);
        float f11 = width;
        float f12 = height;
        canvas.drawCircle(f11, f12, fMin - (this.f18850o / 2.0f), this.f18838c);
        if (this.f18843h == 1) {
            canvas.drawArc(this.f18847l, (-60.0f) + (this.f18851p * 360.0f), 330.0f, false, this.f18844i);
        }
        Paint.FontMetrics fontMetrics = this.f18839d.getFontMetrics();
        float f13 = fontMetrics.bottom;
        canvas.drawText(this.f18840e, f11, (((f13 - fontMetrics.top) / 2.0f) - f13) + f12, this.f18839d);
        if (this.f18843h == 2) {
            this.f18838c.setFlags(1);
            this.f18838c.setColor(Color.parseColor("#0099ff"));
            this.f18838c.setStyle(Paint.Style.FILL);
            canvas.drawCircle(f11, f12, fMin, this.f18838c);
            this.f18844i.setFlags(1);
            this.f18844i.setStrokeWidth(6.0f);
            this.f18844i.setStrokeCap(Paint.Cap.ROUND);
            this.f18844i.setStyle(Paint.Style.STROKE);
            this.f18844i.setShader(null);
            this.f18844i.setColor(Color.parseColor(WheelView.f45509w));
            canvas.drawArc(this.f18847l, 0.0f, 360.0f, false, this.f18844i);
            if (this.f18842g && (bitmapDrawable = this.f18841f) != null) {
                float f14 = fMin / 2.0f;
                bitmapDrawable.setBounds((int) (f11 - f14), (int) (f12 - f14), (int) (f11 + f14), (int) (f12 + f14));
                this.f18841f.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(this.f18836a, this.f18837b);
        } else if (mode == Integer.MIN_VALUE) {
            setMeasuredDimension(this.f18836a, i12);
        } else if (mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(i11, this.f18837b);
        }
        m22108c(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        m22108c(i11, i12);
    }

    public CircleProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18836a = 40;
        this.f18837b = 40;
        this.f18838c = new Paint();
        this.f18839d = new Paint();
        this.f18840e = "";
        this.f18842g = false;
        this.f18843h = -1;
        this.f18850o = 8.0f;
        this.f18851p = 0.0f;
        m22107b(context, attributeSet);
    }

    public CircleProgressBar(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18836a = 40;
        this.f18837b = 40;
        this.f18838c = new Paint();
        this.f18839d = new Paint();
        this.f18840e = "";
        this.f18842g = false;
        this.f18843h = -1;
        this.f18850o = 8.0f;
        this.f18851p = 0.0f;
        m22107b(context, attributeSet);
    }
}
