package com.chaoxing.mobile.coverFlow;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.coverFlow.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12027b extends RelativeLayout {

    /* renamed from: a */
    public float f41365a;

    /* renamed from: b */
    public boolean f41366b;

    /* renamed from: c */
    public float f41367c;

    /* renamed from: d */
    public int f41368d;

    /* renamed from: e */
    public float f41369e;

    /* renamed from: f */
    public ColorMatrix f41370f;

    /* renamed from: g */
    public Paint f41371g;

    /* renamed from: h */
    public Bitmap f41372h;

    /* renamed from: i */
    public Canvas f41373i;

    public C12027b(Context context) {
        super(context);
        this.f41366b = false;
        m46356b();
    }

    /* renamed from: c */
    public final void m46357c() {
        if (getChildAt(0) != null) {
            int measuredHeight = getMeasuredHeight();
            float f11 = 1.0f;
            if (this.f41366b) {
                float f12 = measuredHeight;
                f11 = (((1.0f - this.f41367c) * f12) - this.f41368d) / f12;
            }
            this.f41369e = f11;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * f11), Integer.MIN_VALUE);
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec((int) (f11 * getMeasuredWidth()), Integer.MIN_VALUE), iMakeMeasureSpec);
        }
    }

    /* renamed from: a */
    public final void m46355a() {
        int width = this.f41372h.getWidth();
        int height = this.f41372h.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f, -1.0f);
        float f11 = height;
        int i11 = (int) (this.f41369e * f11);
        int i12 = (height - i11) - this.f41368d;
        this.f41373i.drawBitmap(Bitmap.createBitmap(this.f41372h, 0, i11 - i12, width, i12, matrix, true), 0.0f, i11 + this.f41368d, (Paint) null);
        Paint paint = new Paint();
        paint.setShader(new LinearGradient(0.0f, (this.f41367c * f11) + this.f41368d, 0.0f, f11, 1895825407, 16777215, Shader.TileMode.CLAMP));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f41373i.drawRect(0.0f, f11 * (1.0f - this.f41367c), width, f11, paint);
    }

    /* renamed from: b */
    public final void m46356b() {
        this.f41371g = new Paint();
        this.f41370f = new ColorMatrix();
        m46361g(1.0f);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public void m46358d(boolean hasReflection) {
        if (hasReflection != this.f41366b) {
            this.f41366b = hasReflection;
            setLayerType(hasReflection ? 1 : 2, null);
            m46357c();
        }
    }

    /* renamed from: e */
    public void m46359e(int reflectionGap) {
        if (reflectionGap != this.f41368d) {
            this.f41368d = reflectionGap;
            m46357c();
        }
    }

    /* renamed from: f */
    public void m46360f(float imageReflectionRatio) {
        if (imageReflectionRatio != this.f41367c) {
            this.f41367c = imageReflectionRatio;
            m46357c();
        }
    }

    /* renamed from: g */
    public void m46361g(float saturation) {
        if (saturation != this.f41365a) {
            this.f41365a = saturation;
            this.f41370f.setSaturation(saturation);
            this.f41371g.setColorFilter(new ColorMatrixColorFilter(this.f41370f));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        if (changed) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Bitmap bitmap = this.f41372h;
            if (bitmap == null || bitmap.getWidth() != measuredWidth || this.f41372h.getHeight() != measuredHeight) {
                this.f41372h = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                this.f41373i = new Canvas(this.f41372h);
            }
            View childAt = getChildAt(0);
            int measuredWidth2 = (measuredWidth - childAt.getMeasuredWidth()) / 2;
            childAt.layout(measuredWidth2, 0, measuredWidth - measuredWidth2, childAt.getMeasuredHeight());
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        m46357c();
        if (this.f41366b) {
            setMeasuredDimension((int) (getMeasuredWidth() * this.f41369e), getMeasuredHeight());
        }
    }

    public C12027b(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f41366b = false;
        m46356b();
    }

    public C12027b(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f41366b = false;
        m46356b();
    }
}
