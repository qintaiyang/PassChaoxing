package com.makeramen.roundedimageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import p700jz.C35233c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RoundedImageView extends ImageView {

    /* renamed from: p */
    public static final int f108688p = -2;

    /* renamed from: q */
    public static final int f108689q = 0;

    /* renamed from: r */
    public static final int f108690r = 1;

    /* renamed from: s */
    public static final int f108691s = 2;

    /* renamed from: t */
    public static final String f108692t = "RoundedImageView";

    /* renamed from: u */
    public static final float f108693u = 0.0f;

    /* renamed from: v */
    public static final float f108694v = 0.0f;

    /* renamed from: w */
    public static final Shader.TileMode f108695w = Shader.TileMode.CLAMP;

    /* renamed from: x */
    public static final ImageView.ScaleType[] f108696x = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: y */
    public static final /* synthetic */ boolean f108697y = false;

    /* renamed from: a */
    public final float[] f108698a;

    /* renamed from: b */
    public Drawable f108699b;

    /* renamed from: c */
    public ColorStateList f108700c;

    /* renamed from: d */
    public float f108701d;

    /* renamed from: e */
    public ColorFilter f108702e;

    /* renamed from: f */
    public boolean f108703f;

    /* renamed from: g */
    public Drawable f108704g;

    /* renamed from: h */
    public boolean f108705h;

    /* renamed from: i */
    public boolean f108706i;

    /* renamed from: j */
    public boolean f108707j;

    /* renamed from: k */
    public int f108708k;

    /* renamed from: l */
    public int f108709l;

    /* renamed from: m */
    public ImageView.ScaleType f108710m;

    /* renamed from: n */
    public Shader.TileMode f108711n;

    /* renamed from: o */
    public Shader.TileMode f108712o;

    public RoundedImageView(Context context) {
        super(context);
        this.f108698a = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.f108700c = ColorStateList.valueOf(-16777216);
        this.f108701d = 0.0f;
        this.f108702e = null;
        this.f108703f = false;
        this.f108705h = false;
        this.f108706i = false;
        this.f108707j = false;
        Shader.TileMode tileMode = f108695w;
        this.f108711n = tileMode;
        this.f108712o = tileMode;
    }

    public void setBorderColor(@ColorInt int i11) {
        setBorderColor(ColorStateList.valueOf(i11));
    }

    public void setBorderWidth(@DimenRes int i11) {
        setBorderWidth(getResources().getDimension(i11));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f108708k = 0;
        this.f108704g = C35233c.m140188d(bitmap);
        m115397n();
        super.setImageDrawable(this.f108704g);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f108708k = 0;
        this.f108704g = C35233c.m140189e(drawable);
        m115397n();
        super.setImageDrawable(this.f108704g);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.makeramen.roundedimageview.RoundedImageView$a */
    public static /* synthetic */ class C28868a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f108713a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f108713a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f108713a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f108713a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f108713a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f108713a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f108713a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f108713a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: f */
    public static Shader.TileMode m115384f(int i11) {
        if (i11 == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i11 == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i11 != 2) {
            return null;
        }
        return Shader.TileMode.MIRROR;
    }

    /* renamed from: a */
    public final void m115385a() {
        Drawable drawable = this.f108704g;
        if (drawable == null || !this.f108703f) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f108704g = drawableMutate;
        if (this.f108705h) {
            drawableMutate.setColorFilter(this.f108702e);
        }
    }

    /* renamed from: b */
    public float m115386b(int i11) {
        return this.f108698a[i11];
    }

    /* renamed from: c */
    public boolean m115387c() {
        return this.f108706i;
    }

    /* renamed from: d */
    public void m115388d(boolean z11) {
        if (this.f108707j == z11) {
            return;
        }
        this.f108707j = z11;
        m115396m(true);
        invalidate();
    }

    /* renamed from: e */
    public boolean m115389e() {
        return this.f108707j;
    }

    @ColorInt
    public int getBorderColor() {
        return this.f108700c.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f108700c;
    }

    public float getBorderWidth() {
        return this.f108701d;
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f11 : this.f108698a) {
            fMax = Math.max(f11, fMax);
        }
        return fMax;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f108710m;
    }

    public Shader.TileMode getTileModeX() {
        return this.f108711n;
    }

    public Shader.TileMode getTileModeY() {
        return this.f108712o;
    }

    /* renamed from: i */
    public void m115392i(float f11, float f12, float f13, float f14) {
        float[] fArr = this.f108698a;
        if (fArr[0] == f11 && fArr[1] == f12 && fArr[2] == f14 && fArr[3] == f13) {
            return;
        }
        fArr[0] = f11;
        fArr[1] = f12;
        fArr[3] = f13;
        fArr[2] = f14;
        m115397n();
        m115396m(false);
        invalidate();
    }

    /* renamed from: j */
    public void m115393j(int i11, float f11) {
        float[] fArr = this.f108698a;
        if (fArr[i11] == f11) {
            return;
        }
        fArr[i11] = f11;
        m115397n();
        m115396m(false);
        invalidate();
    }

    /* renamed from: l */
    public final void m115395l(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof C35233c) {
            C35233c c35233c = (C35233c) drawable;
            c35233c.m140214z(scaleType).m140209u(this.f108701d).m140208t(this.f108700c).m140213y(this.f108706i).m140191A(this.f108711n).m140192B(this.f108712o);
            float[] fArr = this.f108698a;
            if (fArr != null) {
                c35233c.m140211w(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            m115385a();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i11 = 0; i11 < numberOfLayers; i11++) {
                m115395l(layerDrawable.getDrawable(i11), scaleType);
            }
        }
    }

    /* renamed from: m */
    public final void m115396m(boolean z11) {
        if (this.f108707j) {
            if (z11) {
                this.f108699b = C35233c.m140189e(this.f108699b);
            }
            m115395l(this.f108699b, ImageView.ScaleType.FIT_XY);
        }
    }

    /* renamed from: n */
    public final void m115397n() {
        m115395l(this.f108704g, this.f108710m);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        ColorDrawable colorDrawable = new ColorDrawable(i11);
        this.f108699b = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.f108699b = drawable;
        m115396m(true);
        super.setBackgroundDrawable(this.f108699b);
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) throws Resources.NotFoundException {
        if (this.f108709l != i11) {
            this.f108709l = i11;
            Drawable drawableM115390g = m115390g();
            this.f108699b = drawableM115390g;
            setBackgroundDrawable(drawableM115390g);
        }
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.f108700c.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.f108700c = colorStateList;
        m115397n();
        m115396m(false);
        if (this.f108701d > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f11) {
        if (this.f108701d == f11) {
            return;
        }
        this.f108701d = f11;
        m115397n();
        m115396m(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f108702e != colorFilter) {
            this.f108702e = colorFilter;
            this.f108705h = true;
            this.f108703f = true;
            m115385a();
            invalidate();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i11) {
        if (this.f108708k != i11) {
            this.f108708k = i11;
            this.f108704g = m115391h();
            m115397n();
            super.setImageDrawable(this.f108704g);
        }
    }

    public void setOval(boolean z11) {
        this.f108706i = z11;
        m115397n();
        m115396m(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.f108710m != scaleType) {
            this.f108710m = scaleType;
            switch (C28868a.f108713a[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            m115397n();
            m115396m(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.f108711n == tileMode) {
            return;
        }
        this.f108711n = tileMode;
        m115397n();
        m115396m(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.f108712o == tileMode) {
            return;
        }
        this.f108712o = tileMode;
        m115397n();
        m115396m(false);
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    /* renamed from: g */
    public final Drawable m115390g() throws Resources.NotFoundException {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i11 = this.f108709l;
        if (i11 != 0) {
            try {
                drawable = resources.getDrawable(i11);
            } catch (Exception e11) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f108709l, e11);
                this.f108709l = 0;
            }
        }
        return C35233c.m140189e(drawable);
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    /* renamed from: h */
    public final Drawable m115391h() throws Resources.NotFoundException {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i11 = this.f108708k;
        if (i11 != 0) {
            try {
                drawable = resources.getDrawable(i11);
            } catch (Exception e11) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f108708k, e11);
                this.f108708k = 0;
            }
        }
        return C35233c.m140189e(drawable);
    }

    /* renamed from: k */
    public void m115394k(int i11, @DimenRes int i12) {
        m115393j(i11, getResources().getDimensionPixelSize(i12));
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setCornerRadius(float f11) {
        m115392i(f11, f11, f11, f11);
    }

    public void setCornerRadiusDimen(@DimenRes int i11) throws Resources.NotFoundException {
        float dimension = getResources().getDimension(i11);
        m115392i(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        this.f108698a = fArr;
        this.f108700c = ColorStateList.valueOf(-16777216);
        this.f108701d = 0.0f;
        this.f108702e = null;
        this.f108703f = false;
        this.f108705h = false;
        this.f108706i = false;
        this.f108707j = false;
        Shader.TileMode tileMode = f108695w;
        this.f108711n = tileMode;
        this.f108712o = tileMode;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C28867R.styleable.RoundedImageView, i11, 0);
        int i12 = typedArrayObtainStyledAttributes.getInt(C28867R.styleable.RoundedImageView_android_scaleType, -1);
        if (i12 >= 0) {
            setScaleType(f108696x[i12]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C28867R.styleable.RoundedImageView_riv_corner_radius, -1);
        fArr[0] = typedArrayObtainStyledAttributes.getDimensionPixelSize(C28867R.styleable.RoundedImageView_riv_corner_radius_top_left, -1);
        fArr[1] = typedArrayObtainStyledAttributes.getDimensionPixelSize(C28867R.styleable.RoundedImageView_riv_corner_radius_top_right, -1);
        fArr[2] = typedArrayObtainStyledAttributes.getDimensionPixelSize(C28867R.styleable.RoundedImageView_riv_corner_radius_bottom_right, -1);
        fArr[3] = typedArrayObtainStyledAttributes.getDimensionPixelSize(C28867R.styleable.RoundedImageView_riv_corner_radius_bottom_left, -1);
        int length = fArr.length;
        boolean z11 = false;
        for (int i13 = 0; i13 < length; i13++) {
            float[] fArr2 = this.f108698a;
            if (fArr2[i13] < 0.0f) {
                fArr2[i13] = 0.0f;
            } else {
                z11 = true;
            }
        }
        if (!z11) {
            dimensionPixelSize = dimensionPixelSize < 0.0f ? 0.0f : dimensionPixelSize;
            int length2 = this.f108698a.length;
            for (int i14 = 0; i14 < length2; i14++) {
                this.f108698a[i14] = dimensionPixelSize;
            }
        }
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C28867R.styleable.RoundedImageView_riv_border_width, -1);
        this.f108701d = dimensionPixelSize2;
        if (dimensionPixelSize2 < 0.0f) {
            this.f108701d = 0.0f;
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(C28867R.styleable.RoundedImageView_riv_border_color);
        this.f108700c = colorStateList;
        if (colorStateList == null) {
            this.f108700c = ColorStateList.valueOf(-16777216);
        }
        this.f108707j = typedArrayObtainStyledAttributes.getBoolean(C28867R.styleable.RoundedImageView_riv_mutate_background, false);
        this.f108706i = typedArrayObtainStyledAttributes.getBoolean(C28867R.styleable.RoundedImageView_riv_oval, false);
        int i15 = typedArrayObtainStyledAttributes.getInt(C28867R.styleable.RoundedImageView_riv_tile_mode, -2);
        if (i15 != -2) {
            setTileModeX(m115384f(i15));
            setTileModeY(m115384f(i15));
        }
        int i16 = typedArrayObtainStyledAttributes.getInt(C28867R.styleable.RoundedImageView_riv_tile_mode_x, -2);
        if (i16 != -2) {
            setTileModeX(m115384f(i16));
        }
        int i17 = typedArrayObtainStyledAttributes.getInt(C28867R.styleable.RoundedImageView_riv_tile_mode_y, -2);
        if (i17 != -2) {
            setTileModeY(m115384f(i17));
        }
        m115397n();
        m115396m(true);
        if (this.f108707j) {
            super.setBackgroundDrawable(this.f108699b);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
