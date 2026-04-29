package ru.noties.jlatexmath;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import ru.noties.jlatexmath.android.C39618R;
import v80.AbstractC40698a;
import w80.C41157c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class JLatexMathView extends View {

    /* renamed from: j */
    public static final int f143790j = 0;

    /* renamed from: k */
    public static final int f143791k = 1;

    /* renamed from: l */
    public static final int f143792l = 2;

    /* renamed from: a */
    public int f143793a;

    /* renamed from: b */
    public int f143794b;

    /* renamed from: c */
    public Drawable f143795c;

    /* renamed from: d */
    public int f143796d;

    /* renamed from: e */
    public int f143797e;

    /* renamed from: f */
    public C39617a f143798f;

    /* renamed from: g */
    public float f143799g;

    /* renamed from: h */
    public float f143800h;

    /* renamed from: i */
    public float f143801i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.CLASS)
    /* renamed from: ru.noties.jlatexmath.JLatexMathView$a */
    public @interface InterfaceC39616a {
    }

    public JLatexMathView(Context context) {
        super(context);
        m160822e(context, null);
    }

    /* renamed from: d */
    public void m160821d() {
        this.f143798f = null;
        requestLayout();
    }

    /* renamed from: b */
    public static float m160818b(int i11, float f11) {
        if (i11 == 0) {
            return 0.0f;
        }
        return 1 == i11 ? f11 / 2.0f : f11;
    }

    @NonNull
    /* renamed from: a */
    public JLatexMathView m160819a(@InterfaceC39616a int i11, @InterfaceC39616a int i12) {
        this.f143796d = i11;
        this.f143797e = i12;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public JLatexMathView m160820c(@Nullable Drawable drawable) {
        this.f143795c = drawable;
        return this;
    }

    /* renamed from: e */
    public final void m160822e(Context context, @Nullable AttributeSet attributeSet) {
        Drawable colorDrawable;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C39618R.styleable.JLatexMathView);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C39618R.styleable.JLatexMathView_jlmv_background, 0);
            if (resourceId != 0) {
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                if ("drawable".equals(resourceTypeName)) {
                    colorDrawable = typedArrayObtainStyledAttributes.getDrawable(C39618R.styleable.JLatexMathView_jlmv_background);
                } else {
                    if (!"color".equals(resourceTypeName)) {
                        throw new IllegalStateException(String.format("Unexpected background reference: %s is of type: %s. Supported: drawable, color", context.getResources().getResourceName(resourceId), resourceTypeName));
                    }
                    colorDrawable = new ColorDrawable(typedArrayObtainStyledAttributes.getColor(C39618R.styleable.JLatexMathView_jlmv_background, 0));
                }
            } else {
                colorDrawable = null;
            }
            m160824g(typedArrayObtainStyledAttributes.getDimensionPixelSize(C39618R.styleable.JLatexMathView_jlmv_textSize, 0)).m160823f(typedArrayObtainStyledAttributes.getColor(C39618R.styleable.JLatexMathView_jlmv_textColor, C41157c.f149452b.m166538d())).m160820c(colorDrawable).m160819a(typedArrayObtainStyledAttributes.getInteger(C39618R.styleable.JLatexMathView_jlmv_alignVertical, 0), typedArrayObtainStyledAttributes.getInteger(C39618R.styleable.JLatexMathView_jlmv_alignHorizontal, 0));
            typedArrayObtainStyledAttributes.recycle();
            if (isInEditMode()) {
                AbstractC40698a.m165540c(context);
                setLatex((((((((("\\begin{array}{l}\\forall\\varepsilon\\in\\mathbb{R}_+^*\\ \\exists\\eta>0\\ |x-x_0|\\leq\\eta\\Longrightarrow|f(x)-f(x_0)|\\leq\\varepsilon\\\\") + "\\det\\begin{bmatrix}a_{11}&a_{12}&\\cdots&a_{1n}\\\\a_{21}&\\ddots&&\\vdots\\\\\\vdots&&\\ddots&\\vdots\\\\a_{n1}&\\cdots&\\cdots&a_{nn}\\end{bmatrix}\\overset{\\mathrm{def}}{=}\\sum_{\\sigma\\in\\mathfrak{S}_n}\\varepsilon(\\sigma)\\prod_{k=1}^n a_{k\\sigma(k)}\\\\") + "\\sideset{_\\alpha^\\beta}{_\\gamma^\\delta}{\\begin{pmatrix}a&b\\\\c&d\\end{pmatrix}}\\\\") + "\\int_0^\\infty{x^{2n} e^{-a x^2}\\,dx} = \\frac{2n-1}{2a} \\int_0^\\infty{x^{2(n-1)} e^{-a x^2}\\,dx} = \\frac{(2n-1)!!}{2^{n+1}} \\sqrt{\\frac{\\pi}{a^{2n+1}}}\\\\") + "\\int_a^b{f(x)\\,dx} = (b - a) \\sum\\limits_{n = 1}^\\infty  {\\sum\\limits_{m = 1}^{2^n  - 1} {\\left( { - 1} \\right)^{m + 1} } } 2^{ - n} f(a + m\\left( {b - a} \\right)2^{-n} )\\\\") + "\\int_{-\\pi}^{\\pi} \\sin(\\alpha x) \\sin^n(\\beta x) dx = \\textstyle{\\left \\{ \\begin{array}{cc} (-1)^{(n+1)/2} (-1)^m \\frac{2 \\pi}{2^n} \\binom{n}{m} & n \\mbox{ odd},\\ \\alpha = \\beta (2m-n) \\\\ 0 & \\mbox{otherwise} \\\\ \\end{array} \\right .}\\\\") + "L = \\int_a^b \\sqrt{ \\left|\\sum_{i,j=1}^ng_{ij}(\\gamma(t))\\left(\\frac{d}{dt}x^i\\circ\\gamma(t)\\right)\\left(\\frac{d}{dt}x^j\\circ\\gamma(t)\\right)\\right|}\\,dt\\\\") + "\\begin{array}{rl} s &= \\int_a^b\\left\\|\\frac{d}{dt}\\vec{r}\\,(u(t),v(t))\\right\\|\\,dt \\\\ &= \\int_a^b \\sqrt{u'(t)^2\\,\\vec{r}_u\\cdot\\vec{r}_u + 2u'(t)v'(t)\\, \\vec{r}_u\\cdot\\vec{r}_v+ v'(t)^2\\,\\vec{r}_v\\cdot\\vec{r}_v}\\,\\,\\, dt. \\end{array}\\\\") + "\\end{array}");
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @NonNull
    /* renamed from: f */
    public JLatexMathView m160823f(@Px int i11) {
        this.f143794b = i11;
        return this;
    }

    @NonNull
    /* renamed from: g */
    public JLatexMathView m160824g(@Px int i11) {
        this.f143793a = i11;
        return this;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f143798f == null) {
            super.onMeasure(i11, i12);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int intrinsicWidth = this.f143798f.getIntrinsicWidth();
        int intrinsicHeight = this.f143798f.getIntrinsicHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (1073741824 != mode) {
            int paddingRight = intrinsicWidth + paddingLeft + getPaddingRight();
            size = size > 0 ? Math.min(size, paddingRight) : paddingRight;
        }
        if (1073741824 != mode2) {
            int paddingBottom = intrinsicHeight + paddingTop + getPaddingBottom();
            size2 = size2 > 0 ? Math.min(size2, paddingBottom) : paddingBottom;
        }
        int paddingRight2 = (size - paddingLeft) - getPaddingRight();
        int paddingBottom2 = (size2 - paddingTop) - getPaddingBottom();
        float fMin = (intrinsicWidth >= paddingRight2 || intrinsicHeight >= paddingBottom2) ? Math.min(paddingRight2 / intrinsicWidth, paddingBottom2 / intrinsicHeight) : 1.0f;
        int i13 = (int) ((intrinsicWidth * fMin) + 0.5f);
        int i14 = (int) ((intrinsicHeight * fMin) + 0.5f);
        if (1073741824 != mode) {
            size = i13 + paddingLeft + getPaddingRight();
        }
        if (1073741824 != mode2) {
            size2 = i14 + paddingTop + getPaddingBottom();
        }
        float fM160818b = m160818b(this.f143797e, ((size - paddingLeft) - getPaddingRight()) - i13);
        float fM160818b2 = m160818b(this.f143796d, ((size2 - paddingTop) - getPaddingBottom()) - i14);
        this.f143799g = fMin;
        this.f143800h = paddingLeft + fM160818b;
        this.f143801i = paddingTop + fM160818b2;
        setMeasuredDimension(size, size2);
    }

    public void setLatexDrawable(@NonNull C39617a c39617a) {
        this.f143798f = c39617a;
        requestLayout();
    }

    public JLatexMathView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m160822e(context, attributeSet);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f143798f == null) {
            return;
        }
        int iSave = canvas.save();
        try {
            float f11 = this.f143800h;
            if (f11 > 0.0f) {
                canvas.translate(f11, 0.0f);
            }
            float f12 = this.f143801i;
            if (f12 > 0.0f) {
                canvas.translate(0.0f, f12);
            }
            float f13 = this.f143799g;
            if (f13 > 0.0f && Float.compare(f13, 1.0f) != 0) {
                float f14 = this.f143799g;
                canvas.scale(f14, f14);
            }
            this.f143798f.draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            canvas.restoreToCount(iSave);
            throw th2;
        }
    }

    public void setLatex(@NonNull String str) {
        setLatexDrawable(C39617a.m160825a(str).m160841o(this.f143793a).m160837k(this.f143794b).m160835i(this.f143795c).m160838l(false).m160836j());
    }
}
