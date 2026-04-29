package com.fanzhou.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CircleImageView extends ImageView {

    /* renamed from: s */
    public static final ImageView.ScaleType f100261s = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: t */
    public static final Bitmap.Config f100262t = Bitmap.Config.ARGB_8888;

    /* renamed from: u */
    public static final int f100263u = 1;

    /* renamed from: v */
    public static final int f100264v = 0;

    /* renamed from: w */
    public static final int f100265w = 0;

    /* renamed from: x */
    public static final int f100266x = 16;

    /* renamed from: y */
    public static final int f100267y = 16;

    /* renamed from: a */
    public final RectF f100268a;

    /* renamed from: b */
    public final RectF f100269b;

    /* renamed from: c */
    public final Matrix f100270c;

    /* renamed from: d */
    public final Paint f100271d;

    /* renamed from: e */
    public final Paint f100272e;

    /* renamed from: f */
    public int f100273f;

    /* renamed from: g */
    public int f100274g;

    /* renamed from: h */
    public Bitmap f100275h;

    /* renamed from: i */
    public BitmapShader f100276i;

    /* renamed from: j */
    public int f100277j;

    /* renamed from: k */
    public int f100278k;

    /* renamed from: l */
    public float f100279l;

    /* renamed from: m */
    public float f100280m;

    /* renamed from: n */
    public boolean f100281n;

    /* renamed from: o */
    public int f100282o;

    /* renamed from: p */
    public int f100283p;

    /* renamed from: q */
    public boolean f100284q;

    /* renamed from: r */
    public boolean f100285r;

    public CircleImageView(Context context) {
        super(context);
        this.f100268a = new RectF();
        this.f100269b = new RectF();
        this.f100270c = new Matrix();
        this.f100271d = new Paint();
        this.f100272e = new Paint();
        this.f100273f = 0;
        this.f100274g = 0;
        this.f100281n = true;
        this.f100282o = 0;
        this.f100283p = 0;
    }

    /* renamed from: b */
    public final Bitmap m106962b(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(1, 1, f100262t) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f100262t);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        canvas.drawARGB(0, 0, 0, 0);
        if (this.f100281n) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f100279l, this.f100271d);
            if (this.f100274g > 0) {
                canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f100280m, this.f100272e);
                return;
            }
            return;
        }
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f100282o, this.f100283p, this.f100271d);
        if (this.f100274g > 0) {
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f100282o, this.f100283p, this.f100272e);
        }
    }

    /* renamed from: c */
    public final void m106963c() {
        if (!this.f100284q) {
            this.f100285r = true;
            return;
        }
        if (this.f100275h == null) {
            return;
        }
        Bitmap bitmap = this.f100275h;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f100276i = new BitmapShader(bitmap, tileMode, tileMode);
        this.f100271d.setAntiAlias(true);
        this.f100271d.setShader(this.f100276i);
        this.f100272e.setStyle(Paint.Style.STROKE);
        this.f100272e.setAntiAlias(true);
        this.f100272e.setColor(this.f100273f);
        this.f100272e.setStrokeWidth(this.f100274g);
        this.f100278k = this.f100275h.getHeight();
        this.f100277j = this.f100275h.getWidth();
        this.f100269b.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF rectF = this.f100268a;
        int i11 = this.f100274g;
        rectF.set(i11, i11, this.f100269b.width() - this.f100274g, this.f100269b.height() - this.f100274g);
        this.f100280m = Math.min(this.f100268a.height() / 2.0f, this.f100268a.width() / 2.0f);
        this.f100279l = Math.min((this.f100269b.height() / 2.0f) - this.f100274g, (this.f100269b.width() / 2.0f) - this.f100274g);
        m106964d();
        invalidate();
    }

    /* renamed from: d */
    public final void m106964d() {
        float fWidth;
        float fHeight;
        this.f100270c.set(null);
        float fWidth2 = 0.0f;
        if (this.f100277j * this.f100268a.height() > this.f100268a.width() * this.f100278k) {
            fWidth = this.f100268a.height() / this.f100278k;
            fWidth2 = (this.f100268a.width() - (this.f100277j * fWidth)) * 0.5f;
            fHeight = 0.0f;
        } else {
            fWidth = this.f100268a.width() / this.f100277j;
            fHeight = (this.f100268a.height() - (this.f100278k * fWidth)) * 0.5f;
        }
        this.f100270c.setScale(fWidth, fWidth);
        Matrix matrix = this.f100270c;
        int i11 = this.f100274g;
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + i11, ((int) (fHeight + 0.5f)) + i11);
        this.f100276i.setLocalMatrix(this.f100270c);
    }

    public int getBorderColor() {
        return this.f100273f;
    }

    public int getBorderWidth() {
        return this.f100274g;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f100281n ? f100261s : super.getScaleType();
    }

    public void setBorderColor(int borderColor) {
        if (borderColor == this.f100273f) {
            return;
        }
        this.f100273f = borderColor;
        this.f100272e.setColor(borderColor);
        invalidate();
    }

    public void setBorderWidth(int borderWidth) {
        if (borderWidth == this.f100274g) {
            return;
        }
        this.f100274g = borderWidth;
        m106963c();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!this.f100281n) {
            super.setScaleType(scaleType);
        } else if (scaleType != f100261s) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported. Only support CENTER_CROP", scaleType));
        }
    }

    /* renamed from: a */
    public static Bitmap m106961a(Drawable drawable) {
        Bitmap.Config config;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable.getOpacity() != -1) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        m106963c();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bm2) {
        super.setImageBitmap(bm2);
        this.f100275h = bm2;
        m106963c();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.f100275h = m106962b(drawable);
        m106963c();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int resId) {
        super.setImageResource(resId);
        this.f100275h = m106962b(getDrawable());
        m106963c();
    }

    public CircleImageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CircleImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100268a = new RectF();
        this.f100269b = new RectF();
        this.f100270c = new Matrix();
        this.f100271d = new Paint();
        this.f100272e = new Paint();
        this.f100273f = 0;
        this.f100274g = 0;
        this.f100281n = true;
        this.f100282o = 0;
        this.f100283p = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.CircleImageView, defStyle, 0);
        this.f100274g = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CircleImageView_border_width, 0);
        this.f100273f = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.CircleImageView_border_color, 0);
        this.f100281n = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.CircleImageView_is_circle, true);
        this.f100282o = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CircleImageView_x_radius, 16);
        this.f100283p = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CircleImageView_y_radius, 16);
        typedArrayObtainStyledAttributes.recycle();
        this.f100284q = true;
        if (this.f100281n) {
            super.setScaleType(f100261s);
        }
        if (this.f100285r) {
            m106963c();
            this.f100285r = false;
        }
    }
}
