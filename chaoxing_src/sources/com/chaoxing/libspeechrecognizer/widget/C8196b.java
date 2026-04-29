package com.chaoxing.libspeechrecognizer.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8196b extends Drawable {

    /* renamed from: i */
    public static final int f26685i = 1;

    /* renamed from: j */
    public static final int f26686j = 2;

    /* renamed from: k */
    public static final int f26687k = 3;

    /* renamed from: l */
    public static final int[] f26688l = {R.attr.textAppearance};

    /* renamed from: m */
    public static final int[] f26689m = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor};

    /* renamed from: a */
    public Resources f26690a;

    /* renamed from: b */
    public TextPaint f26691b;

    /* renamed from: c */
    public StaticLayout f26692c;

    /* renamed from: e */
    public Path f26694e;

    /* renamed from: f */
    public ColorStateList f26695f;

    /* renamed from: d */
    public Layout.Alignment f26693d = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: h */
    public CharSequence f26697h = "";

    /* renamed from: g */
    public Rect f26696g = new Rect();

    /* renamed from: n */
    public void m31457n(float f11) {
        m31458o(2, f11);
    }

    /* renamed from: q */
    public void m31460q(Typeface typeface, int i11) {
        if (i11 <= 0) {
            this.f26691b.setFakeBoldText(false);
            this.f26691b.setTextSkewX(0.0f);
            m31459p(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i11) : Typeface.create(typeface, i11);
            m31459p(typefaceDefaultFromStyle);
            int i12 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i11;
            this.f26691b.setFakeBoldText((i12 & 1) != 0);
            this.f26691b.setTextSkewX((i12 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    /* renamed from: a */
    public CharSequence m31444a() {
        return this.f26697h;
    }

    /* renamed from: b */
    public Layout.Alignment m31445b() {
        return this.f26693d;
    }

    /* renamed from: c */
    public float m31446c() {
        return this.f26691b.getTextScaleX();
    }

    /* renamed from: d */
    public float m31447d() {
        return this.f26691b.getTextSize();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f26694e != null) {
            canvas.drawTextOnPath(this.f26697h.toString(), this.f26694e, 0.0f, 0.0f, this.f26691b);
        } else {
            canvas.drawColor(-286331154);
            this.f26692c.draw(canvas);
        }
    }

    /* renamed from: e */
    public Typeface m31448e() {
        return this.f26691b.getTypeface();
    }

    /* renamed from: f */
    public final void m31449f() {
        if (this.f26694e != null) {
            this.f26692c = null;
            this.f26696g.setEmpty();
        } else {
            StaticLayout staticLayout = new StaticLayout(this.f26697h, this.f26691b, (int) Layout.getDesiredWidth(this.f26697h, this.f26691b), this.f26693d, 1.0f, 0.0f, false);
            this.f26692c = staticLayout;
            this.f26696g.set(0, 0, staticLayout.getWidth(), this.f26692c.getHeight());
        }
        invalidateSelf();
    }

    /* renamed from: g */
    public final void m31450g(float f11) {
        if (f11 != this.f26691b.getTextSize()) {
            this.f26691b.setTextSize(f11);
            m31449f();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f26696g.isEmpty()) {
            return -1;
        }
        Rect rect = this.f26696g;
        return rect.bottom - rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f26696g.isEmpty()) {
            return -1;
        }
        Rect rect = this.f26696g;
        return rect.right - rect.left;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f26691b.getAlpha();
    }

    /* renamed from: h */
    public void m31451h(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        this.f26697h = charSequence;
        m31449f();
    }

    /* renamed from: i */
    public void m31452i(Layout.Alignment alignment) {
        if (this.f26693d != alignment) {
            this.f26693d = alignment;
            m31449f();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f26695f.isStateful();
    }

    /* renamed from: k */
    public void m31454k(ColorStateList colorStateList) {
        this.f26695f = colorStateList;
        m31461r(getState());
    }

    /* renamed from: l */
    public void m31455l(Path path) {
        if (this.f26694e != path) {
            this.f26694e = path;
            m31449f();
        }
    }

    /* renamed from: m */
    public void m31456m(float f11) {
        if (f11 != this.f26691b.getTextScaleX()) {
            this.f26691b.setTextScaleX(f11);
            m31449f();
        }
    }

    /* renamed from: o */
    public void m31458o(int i11, float f11) {
        m31450g(TypedValue.applyDimension(i11, f11, this.f26690a.getDisplayMetrics()));
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f26696g.set(rect);
    }

    /* renamed from: p */
    public void m31459p(Typeface typeface) {
        if (this.f26691b.getTypeface() != typeface) {
            this.f26691b.setTypeface(typeface);
            m31449f();
        }
    }

    /* renamed from: r */
    public final boolean m31461r(int[] iArr) {
        int colorForState = this.f26695f.getColorForState(iArr, -1);
        if (this.f26691b.getColor() == colorForState) {
            return false;
        }
        this.f26691b.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (this.f26691b.getAlpha() != i11) {
            this.f26691b.setAlpha(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f26691b.getColorFilter() != colorFilter) {
            this.f26691b.setColorFilter(colorFilter);
        }
    }

    @SuppressLint({"ResourceType"})
    public C8196b(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes;
        this.f26690a = context.getResources();
        TextPaint textPaint = new TextPaint(1);
        this.f26691b = textPaint;
        textPaint.density = this.f26690a.getDisplayMetrics().density;
        this.f26691b.setDither(true);
        TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(f26688l);
        int i11 = -1;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
        typedArrayObtainStyledAttributes2.recycle();
        Typeface typeface = null;
        if (resourceId != -1) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId, f26689m);
        } else {
            typedArrayObtainStyledAttributes = null;
        }
        ColorStateList colorStateList = null;
        int i12 = -1;
        int dimensionPixelSize = 15;
        if (typedArrayObtainStyledAttributes != null) {
            for (int i13 = 0; i13 < typedArrayObtainStyledAttributes.getIndexCount(); i13++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i13);
                if (index != 0) {
                    if (index != 1) {
                        if (index != 2) {
                            if (index == 3) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(index);
                            }
                        } else {
                            i12 = typedArrayObtainStyledAttributes2.getInt(index, i12);
                        }
                    } else {
                        i11 = typedArrayObtainStyledAttributes2.getInt(index, i11);
                    }
                } else {
                    dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(index, dimensionPixelSize);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        m31454k(colorStateList == null ? ColorStateList.valueOf(-16777216) : colorStateList);
        m31450g(dimensionPixelSize);
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    typeface = Typeface.MONOSPACE;
                }
            } else {
                typeface = Typeface.SERIF;
            }
        } else {
            typeface = Typeface.SANS_SERIF;
        }
        m31460q(typeface, i12);
    }

    /* renamed from: j */
    public void m31453j(int i11) {
        m31454k(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        return m31461r(iArr);
    }
}
