package com.chaoxing.mobile.widget;

import android.R;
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
/* renamed from: com.chaoxing.mobile.widget.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23409j extends Drawable {

    /* renamed from: i */
    public static final int f86572i = 1;

    /* renamed from: j */
    public static final int f86573j = 2;

    /* renamed from: k */
    public static final int f86574k = 3;

    /* renamed from: l */
    public static final int[] f86575l = {R.attr.textAppearance};

    /* renamed from: m */
    public static final int[] f86576m = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor};

    /* renamed from: a */
    public Resources f86577a;

    /* renamed from: b */
    public TextPaint f86578b;

    /* renamed from: c */
    public StaticLayout f86579c;

    /* renamed from: e */
    public Path f86581e;

    /* renamed from: f */
    public ColorStateList f86582f;

    /* renamed from: d */
    public Layout.Alignment f86580d = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: h */
    public CharSequence f86584h = "";

    /* renamed from: g */
    public Rect f86583g = new Rect();

    /* renamed from: n */
    public void m93936n(float size) {
        m93937o(2, size);
    }

    /* renamed from: q */
    public void m93939q(Typeface tf2, int style) {
        if (style <= 0) {
            this.f86578b.setFakeBoldText(false);
            this.f86578b.setTextSkewX(0.0f);
            m93938p(tf2);
        } else {
            Typeface typefaceDefaultFromStyle = tf2 == null ? Typeface.defaultFromStyle(style) : Typeface.create(tf2, style);
            m93938p(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & style;
            this.f86578b.setFakeBoldText((i11 & 1) != 0);
            this.f86578b.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    /* renamed from: a */
    public CharSequence m93923a() {
        return this.f86584h;
    }

    /* renamed from: b */
    public Layout.Alignment m93924b() {
        return this.f86580d;
    }

    /* renamed from: c */
    public float m93925c() {
        return this.f86578b.getTextScaleX();
    }

    /* renamed from: d */
    public float m93926d() {
        return this.f86578b.getTextSize();
    }

    /* renamed from: e */
    public Typeface m93927e() {
        return this.f86578b.getTypeface();
    }

    /* renamed from: f */
    public final void m93928f() {
        if (this.f86581e != null) {
            this.f86579c = null;
            this.f86583g.setEmpty();
        } else {
            StaticLayout staticLayout = new StaticLayout(this.f86584h, this.f86578b, (int) Math.ceil(Layout.getDesiredWidth(this.f86584h, this.f86578b)), this.f86580d, 1.0f, 0.0f, false);
            this.f86579c = staticLayout;
            this.f86583g.set(0, 0, staticLayout.getWidth(), this.f86579c.getHeight());
        }
        setBounds(this.f86583g);
        invalidateSelf();
    }

    /* renamed from: g */
    public final void m93929g(float size) {
        if (size != this.f86578b.getTextSize()) {
            this.f86578b.setTextSize(size);
            m93928f();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f86583g.isEmpty()) {
            return -1;
        }
        Rect rect = this.f86583g;
        return rect.bottom - rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f86583g.isEmpty()) {
            return -1;
        }
        Rect rect = this.f86583g;
        return rect.right - rect.left;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f86578b.getAlpha();
    }

    /* renamed from: h */
    public void m93930h(CharSequence text) {
        if (text == null) {
            text = "";
        }
        this.f86584h = text;
        m93928f();
    }

    /* renamed from: i */
    public void m93931i(Layout.Alignment align) {
        if (this.f86580d != align) {
            this.f86580d = align;
            m93928f();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f86582f.isStateful();
    }

    /* renamed from: k */
    public void m93933k(ColorStateList colorStateList) {
        this.f86582f = colorStateList;
        m93940r(getState());
    }

    /* renamed from: l */
    public void m93934l(Path path) {
        if (this.f86581e != path) {
            this.f86581e = path;
            m93928f();
        }
    }

    /* renamed from: m */
    public void m93935m(float size) {
        if (size != this.f86578b.getTextScaleX()) {
            this.f86578b.setTextScaleX(size);
            m93928f();
        }
    }

    /* renamed from: o */
    public void m93937o(int unit, float size) {
        m93929g(TypedValue.applyDimension(unit, size, this.f86577a.getDisplayMetrics()));
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        this.f86583g.set(bounds);
    }

    /* renamed from: p */
    public void m93938p(Typeface tf2) {
        if (this.f86578b.getTypeface() != tf2) {
            this.f86578b.setTypeface(tf2);
            m93928f();
        }
    }

    /* renamed from: r */
    public final boolean m93940r(int[] stateSet) {
        int colorForState = this.f86582f.getColorForState(stateSet, -1);
        if (this.f86578b.getColor() == colorForState) {
            return false;
        }
        this.f86578b.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (this.f86578b.getAlpha() != alpha) {
            this.f86578b.setAlpha(alpha);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf2) {
        if (this.f86578b.getColorFilter() != cf2) {
            this.f86578b.setColorFilter(cf2);
        }
    }

    public C23409j(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes;
        this.f86577a = context.getResources();
        TextPaint textPaint = new TextPaint(1);
        this.f86578b = textPaint;
        textPaint.density = this.f86577a.getDisplayMetrics().density;
        this.f86578b.setDither(true);
        TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(f86575l);
        int i11 = -1;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
        typedArrayObtainStyledAttributes2.recycle();
        Typeface typeface = null;
        if (resourceId != -1) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId, f86576m);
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
                                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(index);
                            }
                        } else {
                            i12 = typedArrayObtainStyledAttributes.getInt(index, i12);
                        }
                    } else {
                        i11 = typedArrayObtainStyledAttributes.getInt(index, i11);
                    }
                } else {
                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dimensionPixelSize);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        m93933k(colorStateList == null ? ColorStateList.valueOf(-16777216) : colorStateList);
        m93929g(dimensionPixelSize);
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
        m93939q(typeface, i12);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        if (this.f86581e == null) {
            this.f86579c.draw(canvas);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawTextOnPath(this.f86584h.toString(), this.f86581e, 0.0f, 0.0f, this.f86578b);
        }
        canvas2.restoreToCount(iSave);
    }

    /* renamed from: j */
    public void m93932j(int color) {
        m93933k(ColorStateList.valueOf(color));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] state) {
        return m93940r(state);
    }
}
