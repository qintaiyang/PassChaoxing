package com.chaoxing.reader.epub.widget;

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
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.reader.C23502R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RoundedImageView extends AppCompatImageView {

    /* renamed from: o */
    public static final int f88286o = -2;

    /* renamed from: p */
    public static final int f88287p = 0;

    /* renamed from: q */
    public static final int f88288q = 1;

    /* renamed from: r */
    public static final int f88289r = 2;

    /* renamed from: s */
    public static final String f88290s = "RoundedImageView";

    /* renamed from: t */
    public static final float f88291t = 0.0f;

    /* renamed from: u */
    public static final float f88292u = 0.0f;

    /* renamed from: v */
    public static final Shader.TileMode f88293v = Shader.TileMode.CLAMP;

    /* renamed from: w */
    public static final ImageView.ScaleType[] f88294w = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: x */
    public static final /* synthetic */ boolean f88295x = false;

    /* renamed from: a */
    public float f88296a;

    /* renamed from: b */
    public float f88297b;

    /* renamed from: c */
    public ColorStateList f88298c;

    /* renamed from: d */
    public boolean f88299d;

    /* renamed from: e */
    public boolean f88300e;

    /* renamed from: f */
    public Shader.TileMode f88301f;

    /* renamed from: g */
    public Shader.TileMode f88302g;

    /* renamed from: h */
    public ColorFilter f88303h;

    /* renamed from: i */
    public boolean f88304i;

    /* renamed from: j */
    public boolean f88305j;

    /* renamed from: k */
    public int f88306k;

    /* renamed from: l */
    public Drawable f88307l;

    /* renamed from: m */
    public Drawable f88308m;

    /* renamed from: n */
    public ImageView.ScaleType f88309n;

    public RoundedImageView(Context context) {
        super(context);
        this.f88296a = 0.0f;
        this.f88297b = 0.0f;
        this.f88298c = ColorStateList.valueOf(-16777216);
        this.f88299d = false;
        this.f88300e = false;
        Shader.TileMode tileMode = f88293v;
        this.f88301f = tileMode;
        this.f88302g = tileMode;
        this.f88303h = null;
        this.f88304i = false;
        this.f88305j = false;
    }

    public void setBorderColor(int color) {
        setBorderColor(ColorStateList.valueOf(color));
    }

    public void setBorderWidth(int resId) {
        setBorderWidth(getResources().getDimension(resId));
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bm2) {
        this.f88306k = 0;
        this.f88307l = C23707c.m95783b(bm2);
        m95749k();
        super.setImageDrawable(this.f88307l);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f88306k = 0;
        this.f88307l = C23707c.m95784c(drawable);
        m95749k();
        super.setImageDrawable(this.f88307l);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.RoundedImageView$a */
    public static /* synthetic */ class C23701a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f88310a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f88310a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88310a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f88310a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f88310a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f88310a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f88310a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f88310a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    private void m95744a() {
        Drawable drawable = this.f88307l;
        if (drawable == null || !this.f88305j) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f88307l = drawableMutate;
        if (this.f88304i) {
            drawableMutate.setColorFilter(this.f88303h);
        }
    }

    /* renamed from: g */
    private static Shader.TileMode m95745g(int tileMode) {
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

    /* renamed from: i */
    private void m95747i(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof C23707c) {
            ((C23707c) drawable).m95798q(this.f88309n).m95796o(this.f88296a).m95795n(this.f88297b).m95794m(this.f88298c).m95797p(this.f88299d).m95799r(this.f88301f).m95800s(this.f88302g);
            m95744a();
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i11 = 0; i11 < numberOfLayers; i11++) {
                m95747i(layerDrawable.getDrawable(i11));
            }
        }
    }

    /* renamed from: j */
    private void m95748j(boolean convert) {
        if (this.f88300e) {
            if (convert) {
                this.f88308m = C23707c.m95784c(this.f88308m);
            }
            m95747i(this.f88308m);
        }
    }

    /* renamed from: k */
    private void m95749k() {
        m95747i(this.f88307l);
    }

    /* renamed from: b */
    public boolean m95750b() {
        return this.f88299d;
    }

    /* renamed from: c */
    public void m95751c(boolean mutate) {
        if (this.f88300e == mutate) {
            return;
        }
        this.f88300e = mutate;
        m95748j(true);
        invalidate();
    }

    /* renamed from: f */
    public boolean m95752f() {
        return this.f88300e;
    }

    public int getBorderColor() {
        return this.f88298c.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f88298c;
    }

    public float getBorderWidth() {
        return this.f88297b;
    }

    public float getCornerRadius() {
        return this.f88296a;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f88309n;
    }

    public Shader.TileMode getTileModeX() {
        return this.f88301f;
    }

    public Shader.TileMode getTileModeY() {
        return this.f88302g;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable background) {
        this.f88308m = background;
        m95748j(true);
        super.setBackgroundDrawable(this.f88308m);
    }

    public void setBorderColor(ColorStateList colors) {
        if (this.f88298c.equals(colors)) {
            return;
        }
        if (colors == null) {
            colors = ColorStateList.valueOf(-16777216);
        }
        this.f88298c = colors;
        m95749k();
        m95748j(false);
        if (this.f88297b > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float width) {
        if (this.f88297b == width) {
            return;
        }
        this.f88297b = width;
        m95749k();
        m95748j(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter cf2) {
        if (this.f88303h != cf2) {
            this.f88303h = cf2;
            this.f88304i = true;
            this.f88305j = true;
            m95744a();
            invalidate();
        }
    }

    public void setCornerRadius(float radius) {
        if (this.f88296a == radius) {
            return;
        }
        this.f88296a = radius;
        m95749k();
        m95748j(false);
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int resId) {
        if (this.f88306k != resId) {
            this.f88306k = resId;
            this.f88307l = m95746h();
            m95749k();
            super.setImageDrawable(this.f88307l);
        }
    }

    public void setOval(boolean oval) {
        this.f88299d = oval;
        m95749k();
        m95748j(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.f88309n != scaleType) {
            this.f88309n = scaleType;
            switch (C23701a.f88310a[scaleType.ordinal()]) {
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
            m95749k();
            m95748j(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileModeX) {
        if (this.f88301f == tileModeX) {
            return;
        }
        this.f88301f = tileModeX;
        m95749k();
        m95748j(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileModeY) {
        if (this.f88302g == tileModeY) {
            return;
        }
        this.f88302g = tileModeY;
        m95749k();
        m95748j(false);
        invalidate();
    }

    /* renamed from: h */
    private Drawable m95746h() throws Resources.NotFoundException {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i11 = this.f88306k;
        if (i11 != 0) {
            try {
                drawable = resources.getDrawable(i11);
            } catch (Exception e11) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f88306k, e11);
                this.f88306k = 0;
            }
        }
        return C23707c.m95784c(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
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
        this.f88296a = 0.0f;
        this.f88297b = 0.0f;
        this.f88298c = ColorStateList.valueOf(-16777216);
        this.f88299d = false;
        this.f88300e = false;
        Shader.TileMode tileMode = f88293v;
        this.f88301f = tileMode;
        this.f88302g = tileMode;
        this.f88303h = null;
        this.f88304i = false;
        this.f88305j = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C23502R.styleable.lib_reader_RoundedImageView, defStyle, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_scaleType, -1);
        if (i11 >= 0) {
            setScaleType(f88294w[i11]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        this.f88296a = typedArrayObtainStyledAttributes.getDimensionPixelSize(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_riv_corner_radius, -1);
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_riv_border_width, -1);
        this.f88297b = dimensionPixelSize;
        if (this.f88296a < 0.0f) {
            this.f88296a = 0.0f;
        }
        if (dimensionPixelSize < 0.0f) {
            this.f88297b = 0.0f;
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_riv_border_color);
        this.f88298c = colorStateList;
        if (colorStateList == null) {
            this.f88298c = ColorStateList.valueOf(getContext().getResources().getColor(C23502R.color.lib_reader_dash_divider_color));
        }
        this.f88300e = typedArrayObtainStyledAttributes.getBoolean(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_riv_mutate_background, false);
        this.f88299d = typedArrayObtainStyledAttributes.getBoolean(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_riv_oval, true);
        int i12 = typedArrayObtainStyledAttributes.getInt(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_riv_tile_mode, -2);
        if (i12 != -2) {
            setTileModeX(m95745g(i12));
            setTileModeY(m95745g(i12));
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_riv_tile_mode_x, -2);
        if (i13 != -2) {
            setTileModeX(m95745g(i13));
        }
        int i14 = typedArrayObtainStyledAttributes.getInt(C23502R.styleable.lib_reader_RoundedImageView_lib_reader_riv_tile_mode_y, -2);
        if (i14 != -2) {
            setTileModeY(m95745g(i14));
        }
        m95749k();
        m95748j(true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
