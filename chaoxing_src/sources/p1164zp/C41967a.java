package p1164zp;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.ImageView;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41967a extends Drawable {

    /* renamed from: t */
    public static final String f152470t = "RoundedDrawable";

    /* renamed from: u */
    public static final int f152471u = -16777216;

    /* renamed from: a */
    public final RectF f152472a = new RectF();

    /* renamed from: b */
    public final RectF f152473b = new RectF();

    /* renamed from: c */
    public final RectF f152474c;

    /* renamed from: d */
    public final Bitmap f152475d;

    /* renamed from: e */
    public final Paint f152476e;

    /* renamed from: f */
    public final int f152477f;

    /* renamed from: g */
    public final int f152478g;

    /* renamed from: h */
    public final RectF f152479h;

    /* renamed from: i */
    public final Paint f152480i;

    /* renamed from: j */
    public final Matrix f152481j;

    /* renamed from: k */
    public BitmapShader f152482k;

    /* renamed from: l */
    public Shader.TileMode f152483l;

    /* renamed from: m */
    public Shader.TileMode f152484m;

    /* renamed from: n */
    public boolean f152485n;

    /* renamed from: o */
    public float f152486o;

    /* renamed from: p */
    public boolean f152487p;

    /* renamed from: q */
    public float f152488q;

    /* renamed from: r */
    public ColorStateList f152489r;

    /* renamed from: s */
    public ImageView.ScaleType f152490s;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zp.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f152491a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f152491a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f152491a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f152491a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f152491a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f152491a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f152491a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f152491a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    public static Bitmap m169951a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22911w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    /* renamed from: b */
    public static C41967a m169952b(Bitmap bitmap) {
        if (bitmap != null) {
            return new C41967a(bitmap);
        }
        return null;
    }

    /* renamed from: c */
    public static Drawable m169953c(Drawable drawable) {
        if (drawable == null || (drawable instanceof C41967a)) {
            return drawable;
        }
        if (!(drawable instanceof LayerDrawable)) {
            Bitmap bitmapM169951a = m169951a(drawable);
            return bitmapM169951a != null ? new C41967a(bitmapM169951a) : drawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i11 = 0; i11 < numberOfLayers; i11++) {
            layerDrawable.setDrawableByLayerId(layerDrawable.getId(i11), m169953c(layerDrawable.getDrawable(i11)));
        }
        return layerDrawable;
    }

    /* renamed from: d */
    public int m169954d() {
        return this.f152489r.getDefaultColor();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f152485n) {
            BitmapShader bitmapShader = new BitmapShader(this.f152475d, this.f152483l, this.f152484m);
            this.f152482k = bitmapShader;
            Shader.TileMode tileMode = this.f152483l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f152484m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f152481j);
            }
            this.f152476e.setShader(this.f152482k);
            this.f152485n = false;
        }
        if (this.f152487p) {
            if (this.f152488q <= 0.0f) {
                canvas.drawOval(this.f152473b, this.f152476e);
                return;
            } else {
                canvas.drawOval(this.f152473b, this.f152476e);
                canvas.drawOval(this.f152479h, this.f152480i);
                return;
            }
        }
        if (this.f152488q <= 0.0f) {
            RectF rectF = this.f152473b;
            float f11 = this.f152486o;
            canvas.drawRoundRect(rectF, f11, f11, this.f152476e);
        } else {
            canvas.drawRoundRect(this.f152473b, Math.max(this.f152486o, 0.0f), Math.max(this.f152486o, 0.0f), this.f152476e);
            RectF rectF2 = this.f152479h;
            float f12 = this.f152486o;
            canvas.drawRoundRect(rectF2, f12, f12, this.f152480i);
        }
    }

    /* renamed from: e */
    public ColorStateList m169955e() {
        return this.f152489r;
    }

    /* renamed from: f */
    public float m169956f() {
        return this.f152488q;
    }

    /* renamed from: g */
    public float m169957g() {
        return this.f152486o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f152476e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f152476e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f152478g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f152477f;
    }

    /* renamed from: h */
    public ImageView.ScaleType m169958h() {
        return this.f152490s;
    }

    /* renamed from: i */
    public Shader.TileMode m169959i() {
        return this.f152483l;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f152489r.isStateful();
    }

    /* renamed from: j */
    public Shader.TileMode m169960j() {
        return this.f152484m;
    }

    /* renamed from: k */
    public boolean m169961k() {
        return this.f152487p;
    }

    /* renamed from: m */
    public C41967a m169963m(ColorStateList colors) {
        if (colors == null) {
            colors = ColorStateList.valueOf(0);
        }
        this.f152489r = colors;
        this.f152480i.setColor(colors.getColorForState(getState(), -16777216));
        return this;
    }

    /* renamed from: n */
    public C41967a m169964n(float width) {
        this.f152488q = width;
        this.f152480i.setStrokeWidth(width);
        return this;
    }

    /* renamed from: o */
    public C41967a m169965o(float radius) {
        this.f152486o = radius;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] state) {
        int colorForState = this.f152489r.getColorForState(state, 0);
        if (this.f152480i.getColor() == colorForState) {
            return super.onStateChange(state);
        }
        this.f152480i.setColor(colorForState);
        return true;
    }

    /* renamed from: p */
    public C41967a m169966p(boolean oval) {
        this.f152487p = oval;
        return this;
    }

    /* renamed from: q */
    public C41967a m169967q(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.f152490s != scaleType) {
            this.f152490s = scaleType;
            m169971u();
        }
        return this;
    }

    /* renamed from: r */
    public C41967a m169968r(Shader.TileMode tileModeX) {
        if (this.f152483l != tileModeX) {
            this.f152483l = tileModeX;
            this.f152485n = true;
            invalidateSelf();
        }
        return this;
    }

    /* renamed from: s */
    public C41967a m169969s(Shader.TileMode tileModeY) {
        if (this.f152484m != tileModeY) {
            this.f152484m = tileModeY;
            this.f152485n = true;
            invalidateSelf();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.f152476e.setAlpha(alpha);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf2) {
        this.f152476e.setColorFilter(cf2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean dither) {
        this.f152476e.setDither(dither);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean filter) {
        this.f152476e.setFilterBitmap(filter);
        invalidateSelf();
    }

    /* renamed from: u */
    public final void m169971u() {
        float fWidth;
        float fHeight;
        int i11 = a.f152491a[this.f152490s.ordinal()];
        if (i11 == 1) {
            this.f152479h.set(this.f152472a);
            RectF rectF = this.f152479h;
            float f11 = this.f152488q;
            rectF.inset(f11 / 2.0f, f11 / 2.0f);
            this.f152481j.reset();
            this.f152481j.setTranslate((int) (((this.f152479h.width() - this.f152477f) * 0.5f) + 0.5f), (int) (((this.f152479h.height() - this.f152478g) * 0.5f) + 0.5f));
        } else if (i11 == 2) {
            this.f152479h.set(this.f152472a);
            RectF rectF2 = this.f152479h;
            float f12 = this.f152488q;
            rectF2.inset(f12 / 2.0f, f12 / 2.0f);
            this.f152481j.reset();
            float fWidth2 = 0.0f;
            if (this.f152477f * this.f152479h.height() > this.f152479h.width() * this.f152478g) {
                fWidth = this.f152479h.height() / this.f152478g;
                fWidth2 = (this.f152479h.width() - (this.f152477f * fWidth)) * 0.5f;
                fHeight = 0.0f;
            } else {
                fWidth = this.f152479h.width() / this.f152477f;
                fHeight = (this.f152479h.height() - (this.f152478g * fWidth)) * 0.5f;
            }
            this.f152481j.setScale(fWidth, fWidth);
            Matrix matrix = this.f152481j;
            float f13 = this.f152488q;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + f13, ((int) (fHeight + 0.5f)) + f13);
        } else if (i11 == 3) {
            this.f152481j.reset();
            float fMin = (((float) this.f152477f) > this.f152472a.width() || ((float) this.f152478g) > this.f152472a.height()) ? Math.min(this.f152472a.width() / this.f152477f, this.f152472a.height() / this.f152478g) : 1.0f;
            float fWidth3 = (int) (((this.f152472a.width() - (this.f152477f * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.f152472a.height() - (this.f152478g * fMin)) * 0.5f) + 0.5f);
            this.f152481j.setScale(fMin, fMin);
            this.f152481j.postTranslate(fWidth3, fHeight2);
            this.f152479h.set(this.f152474c);
            this.f152481j.mapRect(this.f152479h);
            RectF rectF3 = this.f152479h;
            float f14 = this.f152488q;
            rectF3.inset(f14 / 2.0f, f14 / 2.0f);
            this.f152481j.setRectToRect(this.f152474c, this.f152479h, Matrix.ScaleToFit.FILL);
        } else if (i11 == 5) {
            this.f152479h.set(this.f152474c);
            this.f152481j.setRectToRect(this.f152474c, this.f152472a, Matrix.ScaleToFit.END);
            this.f152481j.mapRect(this.f152479h);
            RectF rectF4 = this.f152479h;
            float f15 = this.f152488q;
            rectF4.inset(f15 / 2.0f, f15 / 2.0f);
            this.f152481j.setRectToRect(this.f152474c, this.f152479h, Matrix.ScaleToFit.FILL);
        } else if (i11 == 6) {
            this.f152479h.set(this.f152474c);
            this.f152481j.setRectToRect(this.f152474c, this.f152472a, Matrix.ScaleToFit.START);
            this.f152481j.mapRect(this.f152479h);
            RectF rectF5 = this.f152479h;
            float f16 = this.f152488q;
            rectF5.inset(f16 / 2.0f, f16 / 2.0f);
            this.f152481j.setRectToRect(this.f152474c, this.f152479h, Matrix.ScaleToFit.FILL);
        } else if (i11 != 7) {
            this.f152479h.set(this.f152474c);
            this.f152481j.setRectToRect(this.f152474c, this.f152472a, Matrix.ScaleToFit.CENTER);
            this.f152481j.mapRect(this.f152479h);
            RectF rectF6 = this.f152479h;
            float f17 = this.f152488q;
            rectF6.inset(f17 / 2.0f, f17 / 2.0f);
            this.f152481j.setRectToRect(this.f152474c, this.f152479h, Matrix.ScaleToFit.FILL);
        } else {
            this.f152479h.set(this.f152472a);
            RectF rectF7 = this.f152479h;
            float f18 = this.f152488q;
            rectF7.inset(f18 / 2.0f, f18 / 2.0f);
            this.f152481j.reset();
            this.f152481j.setRectToRect(this.f152474c, this.f152479h, Matrix.ScaleToFit.FILL);
        }
        this.f152473b.set(this.f152479h);
    }

    public C41967a(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f152474c = rectF;
        this.f152479h = new RectF();
        this.f152481j = new Matrix();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f152483l = tileMode;
        this.f152484m = tileMode;
        this.f152485n = true;
        this.f152486o = 0.0f;
        this.f152487p = false;
        this.f152488q = 0.0f;
        this.f152489r = ColorStateList.valueOf(-16777216);
        this.f152490s = ImageView.ScaleType.FIT_CENTER;
        this.f152475d = bitmap;
        int width = bitmap.getWidth();
        this.f152477f = width;
        int height = bitmap.getHeight();
        this.f152478g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f152476e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f152480i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f152489r.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f152488q);
    }

    /* renamed from: l */
    public C41967a m169962l(int color) {
        return m169963m(ColorStateList.valueOf(color));
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        this.f152472a.set(bounds);
        m169971u();
    }

    /* renamed from: t */
    public Bitmap m169970t() {
        return m169951a(this);
    }
}
