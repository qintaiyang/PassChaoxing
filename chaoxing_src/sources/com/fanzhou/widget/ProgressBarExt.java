package com.fanzhou.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ProgressBarExt extends AppCompatTextView {

    /* renamed from: a */
    public int f100375a;

    /* renamed from: b */
    public int f100376b;

    /* renamed from: c */
    public float f100377c;

    /* renamed from: d */
    public Paint f100378d;

    /* renamed from: e */
    public int f100379e;

    /* renamed from: f */
    public int f100380f;

    /* renamed from: g */
    public int f100381g;

    /* renamed from: h */
    public int f100382h;

    /* renamed from: i */
    public int f100383i;

    /* renamed from: j */
    public int f100384j;

    /* renamed from: k */
    public int f100385k;

    /* renamed from: l */
    public RectF f100386l;

    /* renamed from: m */
    public boolean f100387m;

    /* renamed from: n */
    public InterfaceC26136a f100388n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.ProgressBarExt$a */
    public interface InterfaceC26136a {
        /* renamed from: a */
        void m107044a(ProgressBarExt progressBarExt);
    }

    public ProgressBarExt(Context context) {
        super(context);
        this.f100375a = 48;
        this.f100376b = 2;
        this.f100381g = -7829368;
        this.f100382h = 128;
        this.f100383i = -1;
        this.f100384j = 255;
        this.f100385k = 0;
    }

    /* renamed from: e */
    public final void m107037e(Canvas canvas) {
        this.f100378d.setStyle(Paint.Style.STROKE);
        this.f100378d.setColor(this.f100381g);
        this.f100378d.setAlpha(this.f100382h);
        this.f100378d.setStrokeWidth(this.f100380f);
        canvas.drawArc(this.f100386l, 0.0f, 360.0f, false, this.f100378d);
        m107043l();
    }

    /* renamed from: f */
    public final void m107038f(Canvas canvas) {
        setText("");
        this.f100378d.setStyle(Paint.Style.STROKE);
        this.f100378d.setColor(this.f100381g);
        this.f100378d.setAlpha(this.f100382h);
        this.f100378d.setStrokeWidth(C6514d.m23592a(getContext(), 1.0f));
        float f11 = ((this.f100379e - (this.f100380f * 2)) * 3.0f) / 10.0f;
        int i11 = this.f100380f;
        int i12 = this.f100379e;
        RectF rectF = new RectF(i11 + f11, i11 + f11, i12 - (i11 + f11), i12 - (i11 + f11));
        float f12 = rectF.left;
        RectF rectF2 = new RectF(f12, rectF.top, (rectF.width() / 3.0f) + f12, rectF.bottom);
        RectF rectF3 = new RectF(rectF.right - (rectF.width() / 3.0f), rectF.top, rectF.right, rectF.bottom);
        canvas.drawRect(rectF2, this.f100378d);
        canvas.drawRect(rectF3, this.f100378d);
        m107043l();
    }

    /* renamed from: g */
    public final void m107039g(Canvas canvas) {
        float f11 = this.f100377c;
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f11 > 100.0f) {
            f11 = 100.0f;
        }
        this.f100378d.setStyle(Paint.Style.STROKE);
        this.f100378d.setColor(this.f100383i);
        this.f100378d.setAlpha(this.f100384j);
        this.f100378d.setStrokeWidth(this.f100380f);
        canvas.drawArc(this.f100386l, -90.0f, (float) (f11 * 3.6d), false, this.f100378d);
        m107043l();
    }

    public InterfaceC26136a getOnCompleteListener() {
        return this.f100388n;
    }

    public float getProgress() {
        return this.f100377c;
    }

    /* renamed from: h */
    public final void m107040h(Canvas canvas) {
        setText(String.format("%d%%", Integer.valueOf((int) this.f100377c)));
    }

    /* renamed from: j */
    public final void m107041j() {
        int i11 = this.f100380f;
        int i12 = this.f100379e;
        this.f100386l = new RectF(i11 / 2, i11 / 2, i12 - (i11 / 2), i12 - (i11 / 2));
        Paint paint = new Paint(1);
        this.f100378d = paint;
        paint.setAntiAlias(true);
        this.f100378d.setColor(0);
        this.f100378d.setDither(true);
        this.f100378d.setFilterBitmap(true);
    }

    /* renamed from: k */
    public boolean m107042k() {
        return this.f100387m;
    }

    /* renamed from: l */
    public final void m107043l() {
        this.f100378d.reset();
        m107041j();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMin = this.f100385k;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(iMin, size) : iMin;
        }
        if (mode2 == 1073741824) {
            iMin = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, size2);
        }
        setMeasuredDimension(size, iMin);
        this.f100379e = Math.min(size, iMin);
    }

    public void setOnCompleteListener(InterfaceC26136a onCompleteListener) {
        this.f100388n = onCompleteListener;
    }

    public void setPause(boolean pause) {
        this.f100387m = pause;
        invalidate();
    }

    public void setProgress(float progress) {
        this.f100377c = progress;
        invalidate();
    }

    /* renamed from: i */
    private void m107036i() {
        this.f100385k = (int) ((this.f100375a * getContext().getResources().getDisplayMetrics().density) + 0.5f);
        m107041j();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m107037e(canvas);
        m107039g(canvas);
        if (this.f100387m) {
            m107038f(canvas);
        } else {
            m107040h(canvas);
        }
    }

    public ProgressBarExt(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ProgressBarExt(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100375a = 48;
        this.f100376b = 2;
        this.f100381g = -7829368;
        this.f100382h = 128;
        this.f100383i = -1;
        this.f100384j = 255;
        this.f100385k = 0;
        m107036i();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.ProgressBarExt, defStyleAttr, 0);
        this.f100380f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.ProgressBarExt_progressbarBorderWidth, this.f100376b);
        this.f100381g = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.ProgressBarExt_progressbarBackgroundColor, -7829368);
        this.f100383i = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.ProgressBarExt_progressbarProgressColor, -1);
        typedArrayObtainStyledAttributes.recycle();
        setGravity(17);
    }
}
