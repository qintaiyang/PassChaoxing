package com.chaoxing.reader.epub.widget;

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
import android.util.Log;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23707c extends Drawable {

    /* renamed from: s */
    public static final String f88369s = "RoundedDrawable";

    /* renamed from: t */
    public static final int f88370t = -16777216;

    /* renamed from: a */
    public final RectF f88371a = new RectF();

    /* renamed from: b */
    public final RectF f88372b = new RectF();

    /* renamed from: c */
    public final RectF f88373c;

    /* renamed from: d */
    public final Bitmap f88374d;

    /* renamed from: e */
    public final Paint f88375e;

    /* renamed from: f */
    public final int f88376f;

    /* renamed from: g */
    public final int f88377g;

    /* renamed from: h */
    public final RectF f88378h;

    /* renamed from: i */
    public final Paint f88379i;

    /* renamed from: j */
    public final Matrix f88380j;

    /* renamed from: k */
    public Shader.TileMode f88381k;

    /* renamed from: l */
    public Shader.TileMode f88382l;

    /* renamed from: m */
    public boolean f88383m;

    /* renamed from: n */
    public float f88384n;

    /* renamed from: o */
    public boolean f88385o;

    /* renamed from: p */
    public float f88386p;

    /* renamed from: q */
    public ColorStateList f88387q;

    /* renamed from: r */
    public ImageView.ScaleType f88388r;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f88389a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f88389a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88389a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f88389a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f88389a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f88389a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f88389a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f88389a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    public static Bitmap m95782a(Drawable drawable) {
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
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    /* renamed from: b */
    public static C23707c m95783b(Bitmap bitmap) {
        if (bitmap != null) {
            return new C23707c(bitmap);
        }
        return null;
    }

    /* renamed from: c */
    public static Drawable m95784c(Drawable drawable) {
        if (drawable == null || (drawable instanceof C23707c)) {
            return drawable;
        }
        if (!(drawable instanceof LayerDrawable)) {
            Bitmap bitmapM95782a = m95782a(drawable);
            return bitmapM95782a != null ? new C23707c(bitmapM95782a) : drawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i11 = 0; i11 < numberOfLayers; i11++) {
            layerDrawable.setDrawableByLayerId(layerDrawable.getId(i11), m95784c(layerDrawable.getDrawable(i11)));
        }
        return layerDrawable;
    }

    /* renamed from: d */
    public int m95785d() {
        return this.f88387q.getDefaultColor();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f88383m) {
            BitmapShader bitmapShader = new BitmapShader(this.f88374d, this.f88381k, this.f88382l);
            Shader.TileMode tileMode = this.f88381k;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f88382l == tileMode2) {
                bitmapShader.setLocalMatrix(this.f88380j);
            }
            this.f88375e.setShader(bitmapShader);
            this.f88383m = false;
        }
        if (this.f88385o) {
            if (this.f88386p <= 0.0f) {
                canvas.drawOval(this.f88372b, this.f88375e);
                return;
            } else {
                canvas.drawOval(this.f88372b, this.f88375e);
                canvas.drawOval(this.f88378h, this.f88379i);
                return;
            }
        }
        if (this.f88386p <= 0.0f) {
            RectF rectF = this.f88372b;
            float f11 = this.f88384n;
            canvas.drawRoundRect(rectF, f11, f11, this.f88375e);
        } else {
            canvas.drawRoundRect(this.f88372b, Math.max(this.f88384n, 0.0f), Math.max(this.f88384n, 0.0f), this.f88375e);
            RectF rectF2 = this.f88378h;
            float f12 = this.f88384n;
            canvas.drawRoundRect(rectF2, f12, f12, this.f88379i);
        }
    }

    /* renamed from: e */
    public ColorStateList m95786e() {
        return this.f88387q;
    }

    /* renamed from: f */
    public float m95787f() {
        return this.f88386p;
    }

    /* renamed from: g */
    public float m95788g() {
        return this.f88384n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f88375e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f88375e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f88377g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f88376f;
    }

    /* renamed from: h */
    public ImageView.ScaleType m95789h() {
        return this.f88388r;
    }

    /* renamed from: i */
    public Shader.TileMode m95790i() {
        return this.f88381k;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f88387q.isStateful();
    }

    /* renamed from: j */
    public Shader.TileMode m95791j() {
        return this.f88382l;
    }

    /* renamed from: k */
    public boolean m95792k() {
        return this.f88385o;
    }

    /* renamed from: m */
    public C23707c m95794m(ColorStateList colors) {
        if (colors == null) {
            colors = ColorStateList.valueOf(0);
        }
        this.f88387q = colors;
        this.f88379i.setColor(colors.getColorForState(getState(), -16777216));
        return this;
    }

    /* renamed from: n */
    public C23707c m95795n(float width) {
        this.f88386p = width;
        this.f88379i.setStrokeWidth(width);
        return this;
    }

    /* renamed from: o */
    public C23707c m95796o(float radius) {
        this.f88384n = radius;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] state) {
        int colorForState = this.f88387q.getColorForState(state, 0);
        if (this.f88379i.getColor() == colorForState) {
            return super.onStateChange(state);
        }
        this.f88379i.setColor(colorForState);
        return true;
    }

    /* renamed from: p */
    public C23707c m95797p(boolean oval) {
        this.f88385o = oval;
        return this;
    }

    /* renamed from: q */
    public C23707c m95798q(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.f88388r != scaleType) {
            this.f88388r = scaleType;
            m95802u();
        }
        return this;
    }

    /* renamed from: r */
    public C23707c m95799r(Shader.TileMode tileModeX) {
        if (this.f88381k != tileModeX) {
            this.f88381k = tileModeX;
            this.f88383m = true;
            invalidateSelf();
        }
        return this;
    }

    /* renamed from: s */
    public C23707c m95800s(Shader.TileMode tileModeY) {
        if (this.f88382l != tileModeY) {
            this.f88382l = tileModeY;
            this.f88383m = true;
            invalidateSelf();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.f88375e.setAlpha(alpha);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf2) {
        this.f88375e.setColorFilter(cf2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean dither) {
        this.f88375e.setDither(dither);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean filter) {
        this.f88375e.setFilterBitmap(filter);
        invalidateSelf();
    }

    /* renamed from: u */
    public final void m95802u() {
        float fWidth;
        float fHeight;
        int i11 = a.f88389a[this.f88388r.ordinal()];
        if (i11 == 1) {
            this.f88378h.set(this.f88371a);
            RectF rectF = this.f88378h;
            float f11 = this.f88386p;
            rectF.inset(f11 / 2.0f, f11 / 2.0f);
            this.f88380j.reset();
            this.f88380j.setTranslate((int) (((this.f88378h.width() - this.f88376f) * 0.5f) + 0.5f), (int) (((this.f88378h.height() - this.f88377g) * 0.5f) + 0.5f));
        } else if (i11 == 2) {
            this.f88378h.set(this.f88371a);
            RectF rectF2 = this.f88378h;
            float f12 = this.f88386p;
            rectF2.inset(f12 / 2.0f, f12 / 2.0f);
            this.f88380j.reset();
            float fWidth2 = 0.0f;
            if (this.f88376f * this.f88378h.height() > this.f88378h.width() * this.f88377g) {
                fWidth = this.f88378h.height() / this.f88377g;
                fWidth2 = (this.f88378h.width() - (this.f88376f * fWidth)) * 0.5f;
                fHeight = 0.0f;
            } else {
                fWidth = this.f88378h.width() / this.f88376f;
                fHeight = (this.f88378h.height() - (this.f88377g * fWidth)) * 0.5f;
            }
            this.f88380j.setScale(fWidth, fWidth);
            Matrix matrix = this.f88380j;
            float f13 = this.f88386p;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + f13, ((int) (fHeight + 0.5f)) + f13);
        } else if (i11 == 3) {
            this.f88380j.reset();
            float fMin = (((float) this.f88376f) > this.f88371a.width() || ((float) this.f88377g) > this.f88371a.height()) ? Math.min(this.f88371a.width() / this.f88376f, this.f88371a.height() / this.f88377g) : 1.0f;
            float fWidth3 = (int) (((this.f88371a.width() - (this.f88376f * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.f88371a.height() - (this.f88377g * fMin)) * 0.5f) + 0.5f);
            this.f88380j.setScale(fMin, fMin);
            this.f88380j.postTranslate(fWidth3, fHeight2);
            this.f88378h.set(this.f88373c);
            this.f88380j.mapRect(this.f88378h);
            RectF rectF3 = this.f88378h;
            float f14 = this.f88386p;
            rectF3.inset(f14 / 2.0f, f14 / 2.0f);
            this.f88380j.setRectToRect(this.f88373c, this.f88378h, Matrix.ScaleToFit.FILL);
        } else if (i11 == 5) {
            this.f88378h.set(this.f88373c);
            this.f88380j.setRectToRect(this.f88373c, this.f88371a, Matrix.ScaleToFit.END);
            this.f88380j.mapRect(this.f88378h);
            RectF rectF4 = this.f88378h;
            float f15 = this.f88386p;
            rectF4.inset(f15 / 2.0f, f15 / 2.0f);
            this.f88380j.setRectToRect(this.f88373c, this.f88378h, Matrix.ScaleToFit.FILL);
        } else if (i11 == 6) {
            this.f88378h.set(this.f88373c);
            this.f88380j.setRectToRect(this.f88373c, this.f88371a, Matrix.ScaleToFit.START);
            this.f88380j.mapRect(this.f88378h);
            RectF rectF5 = this.f88378h;
            float f16 = this.f88386p;
            rectF5.inset(f16 / 2.0f, f16 / 2.0f);
            this.f88380j.setRectToRect(this.f88373c, this.f88378h, Matrix.ScaleToFit.FILL);
        } else if (i11 != 7) {
            this.f88378h.set(this.f88373c);
            this.f88380j.setRectToRect(this.f88373c, this.f88371a, Matrix.ScaleToFit.CENTER);
            this.f88380j.mapRect(this.f88378h);
            RectF rectF6 = this.f88378h;
            float f17 = this.f88386p;
            rectF6.inset(f17 / 2.0f, f17 / 2.0f);
            this.f88380j.setRectToRect(this.f88373c, this.f88378h, Matrix.ScaleToFit.FILL);
        } else {
            this.f88378h.set(this.f88371a);
            RectF rectF7 = this.f88378h;
            float f18 = this.f88386p;
            rectF7.inset(f18 / 2.0f, f18 / 2.0f);
            this.f88380j.reset();
            this.f88380j.setRectToRect(this.f88373c, this.f88378h, Matrix.ScaleToFit.FILL);
        }
        this.f88372b.set(this.f88378h);
    }

    public C23707c(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f88373c = rectF;
        this.f88378h = new RectF();
        this.f88380j = new Matrix();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f88381k = tileMode;
        this.f88382l = tileMode;
        this.f88383m = true;
        this.f88384n = 0.0f;
        this.f88385o = false;
        this.f88386p = 0.0f;
        this.f88387q = ColorStateList.valueOf(-16777216);
        this.f88388r = ImageView.ScaleType.FIT_CENTER;
        this.f88374d = bitmap;
        int width = bitmap.getWidth();
        this.f88376f = width;
        int height = bitmap.getHeight();
        this.f88377g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f88375e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f88379i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f88387q.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f88386p);
    }

    /* renamed from: l */
    public C23707c m95793l(int color) {
        return m95794m(ColorStateList.valueOf(color));
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        this.f88371a.set(bounds);
        m95802u();
    }

    /* renamed from: t */
    public Bitmap m95801t() {
        return m95782a(this);
    }
}
