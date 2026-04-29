package com.chaoxing.mobile.widget.roundedimageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import p1164zp.C41967a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RoundedImageView extends AppCompatImageView {

    /* renamed from: o */
    public static final int f86667o = -2;

    /* renamed from: p */
    public static final int f86668p = 0;

    /* renamed from: q */
    public static final int f86669q = 1;

    /* renamed from: r */
    public static final int f86670r = 2;

    /* renamed from: s */
    public static final String f86671s = "RoundedImageView";

    /* renamed from: t */
    public static final float f86672t = 0.0f;

    /* renamed from: u */
    public static final float f86673u = 0.0f;

    /* renamed from: v */
    public static final Shader.TileMode f86674v = Shader.TileMode.CLAMP;

    /* renamed from: w */
    public static final ImageView.ScaleType[] f86675w = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: x */
    public static final /* synthetic */ boolean f86676x = false;

    /* renamed from: a */
    public float f86677a;

    /* renamed from: b */
    public float f86678b;

    /* renamed from: c */
    public ColorStateList f86679c;

    /* renamed from: d */
    public boolean f86680d;

    /* renamed from: e */
    public boolean f86681e;

    /* renamed from: f */
    public Shader.TileMode f86682f;

    /* renamed from: g */
    public Shader.TileMode f86683g;

    /* renamed from: h */
    public ColorFilter f86684h;

    /* renamed from: i */
    public boolean f86685i;

    /* renamed from: j */
    public boolean f86686j;

    /* renamed from: k */
    public int f86687k;

    /* renamed from: l */
    public Drawable f86688l;

    /* renamed from: m */
    public Drawable f86689m;

    /* renamed from: n */
    public ImageView.ScaleType f86690n;

    public RoundedImageView(Context context) {
        super(context);
        this.f86677a = 0.0f;
        this.f86678b = 0.0f;
        this.f86679c = ColorStateList.valueOf(-16777216);
        this.f86680d = false;
        this.f86681e = false;
        Shader.TileMode tileMode = f86674v;
        this.f86682f = tileMode;
        this.f86683g = tileMode;
        this.f86684h = null;
        this.f86685i = false;
        this.f86686j = false;
    }

    public void setBorderColor(int color) {
        setBorderColor(ColorStateList.valueOf(color));
    }

    public void setBorderWidth(int resId) {
        setBorderWidth(getResources().getDimension(resId));
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bm2) {
        this.f86687k = 0;
        this.f86688l = C41967a.m169952b(bm2);
        m94011k();
        super.setImageDrawable(this.f86688l);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f86687k = 0;
        this.f86688l = C41967a.m169953c(drawable);
        m94011k();
        super.setImageDrawable(this.f86688l);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.roundedimageview.RoundedImageView$a */
    public static /* synthetic */ class C23419a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f86691a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f86691a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86691a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86691a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86691a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86691a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86691a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86691a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: g */
    public static Shader.TileMode m94003g(int tileMode) {
        if (tileMode == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (tileMode == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (tileMode != 2) {
            return null;
        }
        return Shader.TileMode.MIRROR;
    }

    /* renamed from: a */
    public final void m94004a() {
        Drawable drawable = this.f86688l;
        if (drawable == null || !this.f86686j) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f86688l = drawableMutate;
        if (this.f86685i) {
            drawableMutate.setColorFilter(this.f86684h);
        }
    }

    /* renamed from: b */
    public boolean m94005b() {
        return this.f86680d;
    }

    /* renamed from: c */
    public void m94006c(boolean mutate) {
        if (this.f86681e == mutate) {
            return;
        }
        this.f86681e = mutate;
        m94010j(true);
        invalidate();
    }

    /* renamed from: f */
    public boolean m94007f() {
        return this.f86681e;
    }

    public int getBorderColor() {
        return this.f86679c.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f86679c;
    }

    public float getBorderWidth() {
        return this.f86678b;
    }

    public float getCornerRadius() {
        return this.f86677a;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f86690n;
    }

    public Shader.TileMode getTileModeX() {
        return this.f86682f;
    }

    public Shader.TileMode getTileModeY() {
        return this.f86683g;
    }

    /* renamed from: i */
    public final void m94009i(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof C41967a) {
            ((C41967a) drawable).m169967q(this.f86690n).m169965o(this.f86677a).m169964n(this.f86678b).m169963m(this.f86679c).m169966p(this.f86680d).m169968r(this.f86682f).m169969s(this.f86683g);
            m94004a();
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i11 = 0; i11 < numberOfLayers; i11++) {
                m94009i(layerDrawable.getDrawable(i11));
            }
        }
    }

    /* renamed from: j */
    public final void m94010j(boolean convert) {
        if (this.f86681e) {
            if (convert) {
                this.f86689m = C41967a.m169953c(this.f86689m);
            }
            m94009i(this.f86689m);
        }
    }

    /* renamed from: k */
    public final void m94011k() {
        m94009i(this.f86688l);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable background) {
        this.f86689m = background;
        m94010j(true);
        super.setBackgroundDrawable(this.f86689m);
    }

    public void setBorderColor(ColorStateList colors) {
        if (this.f86679c.equals(colors)) {
            return;
        }
        if (colors == null) {
            colors = ColorStateList.valueOf(-16777216);
        }
        this.f86679c = colors;
        m94011k();
        m94010j(false);
        if (this.f86678b > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float width) {
        if (this.f86678b == width) {
            return;
        }
        this.f86678b = width;
        m94011k();
        m94010j(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter cf2) {
        if (this.f86684h != cf2) {
            this.f86684h = cf2;
            this.f86685i = true;
            this.f86686j = true;
            m94004a();
            invalidate();
        }
    }

    public void setCornerRadius(float radius) {
        if (this.f86677a == radius) {
            return;
        }
        this.f86677a = radius;
        m94011k();
        m94010j(false);
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int resId) {
        if (this.f86687k != resId) {
            this.f86687k = resId;
            this.f86688l = m94008h();
            m94011k();
            super.setImageDrawable(this.f86688l);
        }
    }

    public void setOval(boolean oval) {
        this.f86680d = oval;
        m94011k();
        m94010j(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.f86690n != scaleType) {
            this.f86690n = scaleType;
            switch (C23419a.f86691a[scaleType.ordinal()]) {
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
            m94011k();
            m94010j(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileModeX) {
        if (this.f86682f == tileModeX) {
            return;
        }
        this.f86682f = tileModeX;
        m94011k();
        m94010j(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileModeY) {
        if (this.f86683g == tileModeY) {
            return;
        }
        this.f86683g = tileModeY;
        m94011k();
        m94010j(false);
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    /* renamed from: h */
    public final Drawable m94008h() throws Resources.NotFoundException {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i11 = this.f86687k;
        if (i11 != 0) {
            try {
                drawable = resources.getDrawable(i11);
            } catch (Exception e11) {
                C6335d.m22919d().mo22912w("RoundedImageView", "Unable to find resource: " + this.f86687k, e11);
                this.f86687k = 0;
            }
        }
        return C41967a.m169953c(drawable);
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
        setBackgroundDrawable(background);
    }

    public void setCornerRadiusDimen(int resId) {
        setCornerRadius(getResources().getDimension(resId));
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public RoundedImageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public RoundedImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f86677a = 0.0f;
        this.f86678b = 0.0f;
        this.f86679c = ColorStateList.valueOf(-16777216);
        this.f86680d = false;
        this.f86681e = false;
        Shader.TileMode tileMode = f86674v;
        this.f86682f = tileMode;
        this.f86683g = tileMode;
        this.f86684h = null;
        this.f86685i = false;
        this.f86686j = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C8207R.styleable.RoundedImageView, defStyle, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.RoundedImageView_android_scaleType, -1);
        if (i11 >= 0) {
            setScaleType(f86675w[i11]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        this.f86677a = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RoundedImageView_riv_corner_radius, -1);
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RoundedImageView_riv_border_width, -1);
        this.f86678b = dimensionPixelSize;
        if (this.f86677a < 0.0f) {
            this.f86677a = 0.0f;
        }
        if (dimensionPixelSize < 0.0f) {
            this.f86678b = 0.0f;
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(C8207R.styleable.RoundedImageView_riv_border_color);
        this.f86679c = colorStateList;
        if (colorStateList == null) {
            this.f86679c = ColorStateList.valueOf(-16777216);
        }
        this.f86681e = typedArrayObtainStyledAttributes.getBoolean(C8207R.styleable.RoundedImageView_riv_mutate_background, false);
        this.f86680d = typedArrayObtainStyledAttributes.getBoolean(C8207R.styleable.RoundedImageView_riv_oval, false);
        int i12 = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.RoundedImageView_riv_tile_mode, -2);
        if (i12 != -2) {
            setTileModeX(m94003g(i12));
            setTileModeY(m94003g(i12));
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.RoundedImageView_riv_tile_mode_x, -2);
        if (i13 != -2) {
            setTileModeX(m94003g(i13));
        }
        int i14 = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.RoundedImageView_riv_tile_mode_y, -2);
        if (i14 != -2) {
            setTileModeY(m94003g(i14));
        }
        m94011k();
        m94010j(true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
