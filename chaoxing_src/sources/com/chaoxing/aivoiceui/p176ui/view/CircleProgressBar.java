package com.chaoxing.aivoiceui.p176ui.view;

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
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CircleProgressBar extends View {

    /* renamed from: a */
    public int f17109a;

    /* renamed from: b */
    public int f17110b;

    /* renamed from: c */
    public Paint f17111c;

    /* renamed from: d */
    public Paint f17112d;

    /* renamed from: e */
    public String f17113e;

    /* renamed from: f */
    public BitmapDrawable f17114f;

    /* renamed from: g */
    public boolean f17115g;

    /* renamed from: h */
    public int f17116h;

    /* renamed from: i */
    public Paint f17117i;

    /* renamed from: j */
    public int f17118j;

    /* renamed from: k */
    public int f17119k;

    /* renamed from: l */
    public RectF f17120l;

    /* renamed from: m */
    public Shader f17121m;

    /* renamed from: n */
    public Matrix f17122n;

    /* renamed from: o */
    public float f17123o;

    /* renamed from: p */
    public float f17124p;

    /* renamed from: q */
    public ObjectAnimator f17125q;

    public CircleProgressBar(Context context) {
        super(context);
        this.f17109a = 40;
        this.f17110b = 40;
        this.f17111c = new Paint();
        this.f17112d = new Paint();
        this.f17113e = "";
        this.f17115g = false;
        this.f17116h = -1;
        this.f17123o = 8.0f;
        this.f17124p = 0.0f;
        m18868b(context, null);
    }

    /* renamed from: c */
    public final void m18869c(float f10, float f11) {
        if (f10 > f11) {
            RectF rectF = this.f17120l;
            float f12 = (f10 - f11) / 2.0f;
            rectF.left = f12;
            rectF.right = f10 - f12;
            rectF.top = 0.0f;
            rectF.bottom = f11;
        } else {
            RectF rectF2 = this.f17120l;
            rectF2.left = 0.0f;
            rectF2.right = f10;
            float f13 = (f11 - f10) / 2.0f;
            rectF2.top = f13;
            rectF2.bottom = f11 - f13;
        }
        RectF rectF3 = this.f17120l;
        float f14 = rectF3.left;
        float f15 = this.f17123o;
        rectF3.left = f14 + (f15 / 2.0f);
        rectF3.right -= f15 / 2.0f;
        rectF3.top += f15 / 2.0f;
        rectF3.bottom -= f15 / 2.0f;
        float f16 = f10 / 2.0f;
        float f17 = f11 / 2.0f;
        this.f17121m = new SweepGradient(f16, f17, this.f17119k, this.f17118j);
        Matrix matrix = new Matrix();
        this.f17122n = matrix;
        matrix.setRotate(-70.0f, f16, f17);
        this.f17121m.setLocalMatrix(this.f17122n);
        this.f17117i.setShader(this.f17121m);
    }

    /* renamed from: e */
    public void m18871e() {
        this.f17115g = false;
        this.f17113e = "";
        this.f17116h = -1;
        this.f17124p = 0.0f;
        this.f17125q.cancel();
        this.f17111c.setFlags(1);
        this.f17111c.setColor(Color.parseColor("#EBEEF2"));
        this.f17111c.setStrokeWidth(this.f17123o);
        this.f17111c.setStrokeCap(Paint.Cap.ROUND);
        this.f17111c.setStyle(Paint.Style.STROKE);
        invalidate();
    }

    /* renamed from: a */
    public void m18867a() {
        ObjectAnimator objectAnimator = this.f17125q;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f17125q.cancel();
        }
        this.f17116h = 2;
        this.f17115g = true;
        invalidate();
    }

    /* renamed from: b */
    public final void m18868b(Context context, AttributeSet attributeSet) {
        this.f17118j = Color.parseColor("#0099FF");
        this.f17119k = Color.parseColor("#0099FFB3");
        this.f17123o = C5133d.m15540a(getContext(), 2.5f);
        this.f17112d.setFlags(1);
        this.f17112d.setColor(Color.parseColor("#0099ff"));
        this.f17112d.setTextAlign(Paint.Align.CENTER);
        this.f17112d.setTextSize(C5133d.m15540a(getContext(), 15.0f));
        this.f17112d.setTypeface(Typeface.DEFAULT_BOLD);
        this.f17111c.setFlags(1);
        this.f17111c.setColor(Color.parseColor("#EBEEF2"));
        this.f17111c.setStrokeWidth(this.f17123o);
        Paint paint = this.f17111c;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = this.f17111c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f17117i = paint3;
        paint3.setAntiAlias(true);
        this.f17117i.setStrokeWidth(this.f17123o);
        this.f17117i.setStrokeCap(cap);
        this.f17117i.setStyle(style);
        this.f17120l = new RectF();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "rate", 0.0f, 1.0f);
        this.f17125q = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(800L);
        this.f17125q.setInterpolator(new LinearInterpolator());
        this.f17125q.setRepeatCount(-1);
        this.f17114f = (BitmapDrawable) ResourcesCompat.getDrawable(getResources(), C5421R.drawable.cxai_ic_check, null);
    }

    /* renamed from: d */
    public final void m18870d() {
        Matrix matrix;
        if (this.f17117i == null || (matrix = this.f17122n) == null || this.f17121m == null) {
            return;
        }
        matrix.setRotate((this.f17124p * 360.0f) - 70.0f, getWidth() / 2, getHeight() / 2);
        this.f17121m.setLocalMatrix(this.f17122n);
        this.f17117i.setShader(this.f17121m);
        invalidate();
    }

    /* renamed from: f */
    public void m18872f() {
        ObjectAnimator objectAnimator = this.f17125q;
        if (objectAnimator == null || objectAnimator.isStarted()) {
            return;
        }
        this.f17125q.start();
        this.f17116h = 1;
    }

    public float getRate() {
        return this.f17124p;
    }

    public void setCenterText(String str) {
        this.f17113e = str;
    }

    public void setDrawCheckMark(boolean z9) {
        this.f17115g = z9;
    }

    public void setRate(float f10) {
        this.f17124p = f10;
        m18870d();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        BitmapDrawable bitmapDrawable;
        super.onDraw(canvas);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        float fMin = Math.min(width, height);
        float f10 = width;
        float f11 = height;
        canvas.drawCircle(f10, f11, fMin - (this.f17123o / 2.0f), this.f17111c);
        if (this.f17116h == 1) {
            canvas.drawArc(this.f17120l, (-60.0f) + (this.f17124p * 360.0f), 330.0f, false, this.f17117i);
        }
        Paint.FontMetrics fontMetrics = this.f17112d.getFontMetrics();
        float f12 = fontMetrics.bottom;
        canvas.drawText(this.f17113e, f10, (((f12 - fontMetrics.top) / 2.0f) - f12) + f11, this.f17112d);
        if (this.f17116h == 2) {
            this.f17111c.setFlags(1);
            this.f17111c.setColor(Color.parseColor("#0099ff"));
            this.f17111c.setStyle(Paint.Style.FILL);
            canvas.drawCircle(f10, f11, fMin, this.f17111c);
            this.f17117i.setFlags(1);
            this.f17117i.setStrokeWidth(6.0f);
            this.f17117i.setStrokeCap(Paint.Cap.ROUND);
            this.f17117i.setStyle(Paint.Style.STROKE);
            this.f17117i.setShader(null);
            this.f17117i.setColor(Color.parseColor("#0099FF"));
            canvas.drawArc(this.f17120l, 0.0f, 360.0f, false, this.f17117i);
            if (this.f17115g && (bitmapDrawable = this.f17114f) != null) {
                float f13 = fMin / 2.0f;
                bitmapDrawable.setBounds((int) (f10 - f13), (int) (f11 - f13), (int) (f10 + f13), (int) (f11 + f13));
                this.f17114f.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        int mode = View.MeasureSpec.getMode(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(this.f17109a, this.f17110b);
        } else if (mode == Integer.MIN_VALUE) {
            setMeasuredDimension(this.f17109a, i10);
        } else if (mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(i9, this.f17110b);
        }
        m18869c(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        m18869c(i9, i10);
    }

    public CircleProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17109a = 40;
        this.f17110b = 40;
        this.f17111c = new Paint();
        this.f17112d = new Paint();
        this.f17113e = "";
        this.f17115g = false;
        this.f17116h = -1;
        this.f17123o = 8.0f;
        this.f17124p = 0.0f;
        m18868b(context, attributeSet);
    }

    public CircleProgressBar(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f17109a = 40;
        this.f17110b = 40;
        this.f17111c = new Paint();
        this.f17112d = new Paint();
        this.f17113e = "";
        this.f17115g = false;
        this.f17116h = -1;
        this.f17123o = 8.0f;
        this.f17124p = 0.0f;
        m18868b(context, attributeSet);
    }
}
