package p700jz;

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
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import java.util.HashSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C35233c extends Drawable {

    /* renamed from: u */
    public static final String f133097u = "RoundedDrawable";

    /* renamed from: v */
    public static final int f133098v = -16777216;

    /* renamed from: a */
    public final RectF f133099a = new RectF();

    /* renamed from: b */
    public final RectF f133100b = new RectF();

    /* renamed from: c */
    public final RectF f133101c;

    /* renamed from: d */
    public final Bitmap f133102d;

    /* renamed from: e */
    public final Paint f133103e;

    /* renamed from: f */
    public final int f133104f;

    /* renamed from: g */
    public final int f133105g;

    /* renamed from: h */
    public final RectF f133106h;

    /* renamed from: i */
    public final Paint f133107i;

    /* renamed from: j */
    public final Matrix f133108j;

    /* renamed from: k */
    public final RectF f133109k;

    /* renamed from: l */
    public Shader.TileMode f133110l;

    /* renamed from: m */
    public Shader.TileMode f133111m;

    /* renamed from: n */
    public boolean f133112n;

    /* renamed from: o */
    public float f133113o;

    /* renamed from: p */
    public final boolean[] f133114p;

    /* renamed from: q */
    public boolean f133115q;

    /* renamed from: r */
    public float f133116r;

    /* renamed from: s */
    public ColorStateList f133117s;

    /* renamed from: t */
    public ImageView.ScaleType f133118t;

    /* renamed from: a */
    public static boolean m140185a(boolean[] zArr) {
        for (boolean z11 : zArr) {
            if (z11) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m140186b(boolean[] zArr) {
        for (boolean z11 : zArr) {
            if (z11) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m140190p(int i11, boolean[] zArr) {
        int length = zArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                return true;
            }
            if (zArr[i12] != (i12 == i11)) {
                return false;
            }
            i12++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: x */
    public C35233c m140212x(int i11, float f11) {
        if (f11 != 0.0f) {
            float f12 = this.f133113o;
            if (f12 != 0.0f && f12 != f11) {
                throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
            }
        }
        if (f11 == 0.0f) {
            if (m140190p(i11, this.f133114p)) {
                this.f133113o = 0.0f;
            }
            this.f133114p[i11] = false;
            return this;
        }
        if (this.f133113o == 0.0f) {
            this.f133113o = f11;
        }
        this.f133114p[i11] = true;
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jz.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133119a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f133119a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f133119a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f133119a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f133119a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f133119a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f133119a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f133119a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: c */
    public static Bitmap m140187c(Drawable drawable) {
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

    /* renamed from: d */
    public static C35233c m140188d(Bitmap bitmap) {
        if (bitmap != null) {
            return new C35233c(bitmap);
        }
        return null;
    }

    /* renamed from: e */
    public static Drawable m140189e(Drawable drawable) {
        if (drawable == null || (drawable instanceof C35233c)) {
            return drawable;
        }
        if (!(drawable instanceof LayerDrawable)) {
            Bitmap bitmapM140187c = m140187c(drawable);
            return bitmapM140187c != null ? new C35233c(bitmapM140187c) : drawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i11 = 0; i11 < numberOfLayers; i11++) {
            layerDrawable.setDrawableByLayerId(layerDrawable.getId(i11), m140189e(layerDrawable.getDrawable(i11)));
        }
        return layerDrawable;
    }

    /* renamed from: A */
    public C35233c m140191A(Shader.TileMode tileMode) {
        if (this.f133110l != tileMode) {
            this.f133110l = tileMode;
            this.f133112n = true;
            invalidateSelf();
        }
        return this;
    }

    /* renamed from: B */
    public C35233c m140192B(Shader.TileMode tileMode) {
        if (this.f133111m != tileMode) {
            this.f133111m = tileMode;
            this.f133112n = true;
            invalidateSelf();
        }
        return this;
    }

    /* renamed from: D */
    public final void m140194D() {
        float fWidth;
        float fHeight;
        int i11 = a.f133119a[this.f133118t.ordinal()];
        if (i11 == 1) {
            this.f133106h.set(this.f133099a);
            RectF rectF = this.f133106h;
            float f11 = this.f133116r;
            rectF.inset(f11 / 2.0f, f11 / 2.0f);
            this.f133108j.reset();
            this.f133108j.setTranslate((int) (((this.f133106h.width() - this.f133104f) * 0.5f) + 0.5f), (int) (((this.f133106h.height() - this.f133105g) * 0.5f) + 0.5f));
        } else if (i11 == 2) {
            this.f133106h.set(this.f133099a);
            RectF rectF2 = this.f133106h;
            float f12 = this.f133116r;
            rectF2.inset(f12 / 2.0f, f12 / 2.0f);
            this.f133108j.reset();
            float fWidth2 = 0.0f;
            if (this.f133104f * this.f133106h.height() > this.f133106h.width() * this.f133105g) {
                fWidth = this.f133106h.height() / this.f133105g;
                fWidth2 = (this.f133106h.width() - (this.f133104f * fWidth)) * 0.5f;
                fHeight = 0.0f;
            } else {
                fWidth = this.f133106h.width() / this.f133104f;
                fHeight = (this.f133106h.height() - (this.f133105g * fWidth)) * 0.5f;
            }
            this.f133108j.setScale(fWidth, fWidth);
            Matrix matrix = this.f133108j;
            float f13 = this.f133116r;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + (f13 / 2.0f), ((int) (fHeight + 0.5f)) + (f13 / 2.0f));
        } else if (i11 == 3) {
            this.f133108j.reset();
            float fMin = (((float) this.f133104f) > this.f133099a.width() || ((float) this.f133105g) > this.f133099a.height()) ? Math.min(this.f133099a.width() / this.f133104f, this.f133099a.height() / this.f133105g) : 1.0f;
            float fWidth3 = (int) (((this.f133099a.width() - (this.f133104f * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.f133099a.height() - (this.f133105g * fMin)) * 0.5f) + 0.5f);
            this.f133108j.setScale(fMin, fMin);
            this.f133108j.postTranslate(fWidth3, fHeight2);
            this.f133106h.set(this.f133101c);
            this.f133108j.mapRect(this.f133106h);
            RectF rectF3 = this.f133106h;
            float f14 = this.f133116r;
            rectF3.inset(f14 / 2.0f, f14 / 2.0f);
            this.f133108j.setRectToRect(this.f133101c, this.f133106h, Matrix.ScaleToFit.FILL);
        } else if (i11 == 5) {
            this.f133106h.set(this.f133101c);
            this.f133108j.setRectToRect(this.f133101c, this.f133099a, Matrix.ScaleToFit.END);
            this.f133108j.mapRect(this.f133106h);
            RectF rectF4 = this.f133106h;
            float f15 = this.f133116r;
            rectF4.inset(f15 / 2.0f, f15 / 2.0f);
            this.f133108j.setRectToRect(this.f133101c, this.f133106h, Matrix.ScaleToFit.FILL);
        } else if (i11 == 6) {
            this.f133106h.set(this.f133101c);
            this.f133108j.setRectToRect(this.f133101c, this.f133099a, Matrix.ScaleToFit.START);
            this.f133108j.mapRect(this.f133106h);
            RectF rectF5 = this.f133106h;
            float f16 = this.f133116r;
            rectF5.inset(f16 / 2.0f, f16 / 2.0f);
            this.f133108j.setRectToRect(this.f133101c, this.f133106h, Matrix.ScaleToFit.FILL);
        } else if (i11 != 7) {
            this.f133106h.set(this.f133101c);
            this.f133108j.setRectToRect(this.f133101c, this.f133099a, Matrix.ScaleToFit.CENTER);
            this.f133108j.mapRect(this.f133106h);
            RectF rectF6 = this.f133106h;
            float f17 = this.f133116r;
            rectF6.inset(f17 / 2.0f, f17 / 2.0f);
            this.f133108j.setRectToRect(this.f133101c, this.f133106h, Matrix.ScaleToFit.FILL);
        } else {
            this.f133106h.set(this.f133099a);
            RectF rectF7 = this.f133106h;
            float f18 = this.f133116r;
            rectF7.inset(f18 / 2.0f, f18 / 2.0f);
            this.f133108j.reset();
            this.f133108j.setRectToRect(this.f133101c, this.f133106h, Matrix.ScaleToFit.FILL);
        }
        this.f133100b.set(this.f133106h);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f133112n) {
            BitmapShader bitmapShader = new BitmapShader(this.f133102d, this.f133110l, this.f133111m);
            Shader.TileMode tileMode = this.f133110l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f133111m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f133108j);
            }
            this.f133103e.setShader(bitmapShader);
            this.f133112n = false;
        }
        if (this.f133115q) {
            if (this.f133116r <= 0.0f) {
                canvas.drawOval(this.f133100b, this.f133103e);
                return;
            } else {
                canvas.drawOval(this.f133100b, this.f133103e);
                canvas.drawOval(this.f133106h, this.f133107i);
                return;
            }
        }
        if (!m140186b(this.f133114p)) {
            canvas.drawRect(this.f133100b, this.f133103e);
            if (this.f133116r > 0.0f) {
                canvas.drawRect(this.f133106h, this.f133107i);
                return;
            }
            return;
        }
        float f11 = this.f133113o;
        if (this.f133116r <= 0.0f) {
            canvas.drawRoundRect(this.f133100b, f11, f11, this.f133103e);
            m140205q(canvas);
        } else {
            canvas.drawRoundRect(this.f133100b, f11, f11, this.f133103e);
            canvas.drawRoundRect(this.f133106h, f11, f11, this.f133107i);
            m140205q(canvas);
            m140206r(canvas);
        }
    }

    /* renamed from: f */
    public int m140195f() {
        return this.f133117s.getDefaultColor();
    }

    /* renamed from: g */
    public ColorStateList m140196g() {
        return this.f133117s;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f133103e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f133103e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f133105g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f133104f;
    }

    /* renamed from: h */
    public float m140197h() {
        return this.f133116r;
    }

    /* renamed from: i */
    public float m140198i() {
        return this.f133113o;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f133117s.isStateful();
    }

    /* renamed from: j */
    public float m140199j(int i11) {
        if (this.f133114p[i11]) {
            return this.f133113o;
        }
        return 0.0f;
    }

    /* renamed from: k */
    public ImageView.ScaleType m140200k() {
        return this.f133118t;
    }

    /* renamed from: l */
    public Bitmap m140201l() {
        return this.f133102d;
    }

    /* renamed from: m */
    public Shader.TileMode m140202m() {
        return this.f133110l;
    }

    /* renamed from: n */
    public Shader.TileMode m140203n() {
        return this.f133111m;
    }

    /* renamed from: o */
    public boolean m140204o() {
        return this.f133115q;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.f133117s.getColorForState(iArr, 0);
        if (this.f133107i.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.f133107i.setColor(colorForState);
        return true;
    }

    /* renamed from: q */
    public final void m140205q(Canvas canvas) {
        if (m140185a(this.f133114p) || this.f133113o == 0.0f) {
            return;
        }
        RectF rectF = this.f133100b;
        float f11 = rectF.left;
        float f12 = rectF.top;
        float fWidth = rectF.width() + f11;
        float fHeight = this.f133100b.height() + f12;
        float f13 = this.f133113o;
        if (!this.f133114p[0]) {
            this.f133109k.set(f11, f12, f11 + f13, f12 + f13);
            canvas.drawRect(this.f133109k, this.f133103e);
        }
        if (!this.f133114p[1]) {
            this.f133109k.set(fWidth - f13, f12, fWidth, f13);
            canvas.drawRect(this.f133109k, this.f133103e);
        }
        if (!this.f133114p[2]) {
            this.f133109k.set(fWidth - f13, fHeight - f13, fWidth, fHeight);
            canvas.drawRect(this.f133109k, this.f133103e);
        }
        if (this.f133114p[3]) {
            return;
        }
        this.f133109k.set(f11, fHeight - f13, f13 + f11, fHeight);
        canvas.drawRect(this.f133109k, this.f133103e);
    }

    /* renamed from: r */
    public final void m140206r(Canvas canvas) {
        float f11;
        float f12;
        if (m140185a(this.f133114p) || this.f133113o == 0.0f) {
            return;
        }
        RectF rectF = this.f133100b;
        float f13 = rectF.left;
        float f14 = rectF.top;
        float fWidth = rectF.width() + f13;
        float fHeight = f14 + this.f133100b.height();
        float f15 = this.f133113o;
        float f16 = this.f133116r / 2.0f;
        if (this.f133114p[0]) {
            f11 = f14;
        } else {
            f11 = f14;
            canvas.drawLine(f13 - f16, f14, f13 + f15, f11, this.f133107i);
            canvas.drawLine(f13, f11 - f16, f13, f11 + f15, this.f133107i);
        }
        if (!this.f133114p[1]) {
            float f17 = f11;
            canvas.drawLine((fWidth - f15) - f16, f17, fWidth, f11, this.f133107i);
            canvas.drawLine(fWidth, f17 - f16, fWidth, f17 + f15, this.f133107i);
            fWidth = fWidth;
        }
        if (this.f133114p[2]) {
            f12 = fHeight;
        } else {
            canvas.drawLine((fWidth - f15) - f16, fHeight, fWidth + f16, fHeight, this.f133107i);
            float f18 = fWidth;
            canvas.drawLine(f18, fHeight - f15, fWidth, fHeight, this.f133107i);
            f12 = fHeight;
        }
        if (this.f133114p[3]) {
            return;
        }
        canvas.drawLine(f13 - f16, f12, f13 + f15, f12, this.f133107i);
        canvas.drawLine(f13, f12 - f15, f13, f12, this.f133107i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f133103e.setAlpha(i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f133103e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z11) {
        this.f133103e.setDither(z11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z11) {
        this.f133103e.setFilterBitmap(z11);
        invalidateSelf();
    }

    /* renamed from: t */
    public C35233c m140208t(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f133117s = colorStateList;
        this.f133107i.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    /* renamed from: u */
    public C35233c m140209u(float f11) {
        this.f133116r = f11;
        this.f133107i.setStrokeWidth(f11);
        return this;
    }

    /* renamed from: w */
    public C35233c m140211w(float f11, float f12, float f13, float f14) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f11));
        hashSet.add(Float.valueOf(f12));
        hashSet.add(Float.valueOf(f13));
        hashSet.add(Float.valueOf(f14));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
        }
        if (hashSet.isEmpty()) {
            this.f133113o = 0.0f;
        } else {
            float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
            if (Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue) || fFloatValue < 0.0f) {
                throw new IllegalArgumentException("Invalid radius value: " + fFloatValue);
            }
            this.f133113o = fFloatValue;
        }
        boolean[] zArr = this.f133114p;
        zArr[0] = f11 > 0.0f;
        zArr[1] = f12 > 0.0f;
        zArr[2] = f13 > 0.0f;
        zArr[3] = f14 > 0.0f;
        return this;
    }

    /* renamed from: y */
    public C35233c m140213y(boolean z11) {
        this.f133115q = z11;
        return this;
    }

    /* renamed from: z */
    public C35233c m140214z(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.f133118t != scaleType) {
            this.f133118t = scaleType;
            m140194D();
        }
        return this;
    }

    public C35233c(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f133101c = rectF;
        this.f133106h = new RectF();
        this.f133108j = new Matrix();
        this.f133109k = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f133110l = tileMode;
        this.f133111m = tileMode;
        this.f133112n = true;
        this.f133113o = 0.0f;
        this.f133114p = new boolean[]{true, true, true, true};
        this.f133115q = false;
        this.f133116r = 0.0f;
        this.f133117s = ColorStateList.valueOf(-16777216);
        this.f133118t = ImageView.ScaleType.FIT_CENTER;
        this.f133102d = bitmap;
        int width = bitmap.getWidth();
        this.f133104f = width;
        int height = bitmap.getHeight();
        this.f133105g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f133103e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f133107i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f133117s.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f133116r);
    }

    /* renamed from: C */
    public Bitmap m140193C() {
        return m140187c(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f133099a.set(rect);
        m140194D();
    }

    /* renamed from: s */
    public C35233c m140207s(@ColorInt int i11) {
        return m140208t(ColorStateList.valueOf(i11));
    }

    /* renamed from: v */
    public C35233c m140210v(float f11) {
        m140211w(f11, f11, f11, f11);
        return this;
    }
}
