package com.kyleduo.switchbutton;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SwitchButton extends CompoundButton {

    /* renamed from: W0 */
    public static final float f108262W0 = 1.8f;

    /* renamed from: X0 */
    public static final int f108263X0 = 20;

    /* renamed from: Y0 */
    public static final int f108264Y0 = 2;

    /* renamed from: Z0 */
    public static final int f108265Z0 = 250;

    /* renamed from: a1 */
    public static final int f108266a1 = 3309506;

    /* renamed from: b1 */
    public static final int[] f108267b1 = {16842912, 16842910, 16842919};

    /* renamed from: c1 */
    public static final int[] f108268c1 = {-16842912, 16842910, 16842919};

    /* renamed from: A */
    public RectF f108269A;

    /* renamed from: B */
    public Paint f108270B;

    /* renamed from: C */
    public boolean f108271C;

    /* renamed from: C0 */
    public boolean f108272C0;

    /* renamed from: D */
    public boolean f108273D;

    /* renamed from: E */
    public boolean f108274E;

    /* renamed from: F */
    public ValueAnimator f108275F;

    /* renamed from: G */
    public float f108276G;

    /* renamed from: H */
    public RectF f108277H;

    /* renamed from: I */
    public float f108278I;

    /* renamed from: J */
    public float f108279J;

    /* renamed from: K */
    public float f108280K;

    /* renamed from: L */
    public int f108281L;

    /* renamed from: M */
    public int f108282M;

    /* renamed from: N */
    public Paint f108283N;

    /* renamed from: O */
    public CharSequence f108284O;

    /* renamed from: P */
    public CharSequence f108285P;

    /* renamed from: P0 */
    public RunnableC28456b f108286P0;

    /* renamed from: Q */
    public TextPaint f108287Q;

    /* renamed from: R */
    public Layout f108288R;

    /* renamed from: S */
    public Layout f108289S;

    /* renamed from: T */
    public float f108290T;

    /* renamed from: U */
    public float f108291U;

    /* renamed from: V */
    public int f108292V;

    /* renamed from: V0 */
    public CompoundButton.OnCheckedChangeListener f108293V0;

    /* renamed from: W */
    public int f108294W;

    /* renamed from: a */
    public Drawable f108295a;

    /* renamed from: a0 */
    public int f108296a0;

    /* renamed from: b */
    public Drawable f108297b;

    /* renamed from: b0 */
    public boolean f108298b0;

    /* renamed from: c */
    public ColorStateList f108299c;

    /* renamed from: c0 */
    public boolean f108300c0;

    /* renamed from: d */
    public ColorStateList f108301d;

    /* renamed from: e */
    public float f108302e;

    /* renamed from: f */
    public float f108303f;

    /* renamed from: g */
    public RectF f108304g;

    /* renamed from: h */
    public float f108305h;

    /* renamed from: i */
    public long f108306i;

    /* renamed from: j */
    public boolean f108307j;

    /* renamed from: k */
    public int f108308k;

    /* renamed from: l */
    public int f108309l;

    /* renamed from: m */
    public int f108310m;

    /* renamed from: n */
    public int f108311n;

    /* renamed from: o */
    public int f108312o;

    /* renamed from: p */
    public int f108313p;

    /* renamed from: q */
    public int f108314q;

    /* renamed from: r */
    public int f108315r;

    /* renamed from: s */
    public int f108316s;

    /* renamed from: t */
    public int f108317t;

    /* renamed from: u */
    public Drawable f108318u;

    /* renamed from: v */
    public Drawable f108319v;

    /* renamed from: w */
    public RectF f108320w;

    /* renamed from: x */
    public RectF f108321x;

    /* renamed from: y */
    public RectF f108322y;

    /* renamed from: z */
    public RectF f108323z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C28454a();
        CharSequence offText;
        CharSequence onText;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.kyleduo.switchbutton.SwitchButton$SavedState$a */
        public static class C28454a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C28455a c28455a) {
            this(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.onText = (CharSequence) creator.createFromParcel(parcel);
            this.offText = (CharSequence) creator.createFromParcel(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            TextUtils.writeToParcel(this.onText, parcel, i11);
            TextUtils.writeToParcel(this.offText, parcel, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.kyleduo.switchbutton.SwitchButton$a */
    public class C28455a implements ValueAnimator.AnimatorUpdateListener {
        public C28455a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwitchButton.this.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kyleduo.switchbutton.SwitchButton$b */
    public final class RunnableC28456b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC28456b() {
        }

        public /* synthetic */ RunnableC28456b(SwitchButton switchButton, C28455a c28455a) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SwitchButton.this.setPressed(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f108274E = false;
        this.f108298b0 = false;
        this.f108300c0 = false;
        this.f108272C0 = false;
        m114671h(attributeSet);
    }

    /* renamed from: g */
    public static int m114665g(Context context, int i11) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(android.R.attr.colorAccent, typedValue, true) ? typedValue.data : i11;
    }

    private float getProgress() {
        return this.f108276G;
    }

    private void setDrawableState(Drawable drawable) {
        if (drawable != null) {
            drawable.setState(getDrawableState());
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgress(float f11) {
        if (f11 > 1.0f) {
            f11 = 1.0f;
        } else if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        this.f108276G = f11;
        invalidate();
    }

    /* renamed from: b */
    public void m114666b(boolean z11) {
        ValueAnimator valueAnimator = this.f108275F;
        if (valueAnimator == null) {
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f108275F.cancel();
        }
        this.f108275F.setDuration(this.f108306i);
        if (z11) {
            this.f108275F.setFloatValues(this.f108276G, 1.0f);
        } else {
            this.f108275F.setFloatValues(this.f108276G, 0.0f);
        }
        this.f108275F.start();
    }

    /* renamed from: e */
    public final ColorStateList m114669e(Context context, int i11) {
        return Build.VERSION.SDK_INT >= 23 ? context.getColorStateList(i11) : context.getResources().getColorStateList(i11);
    }

    public long getAnimationDuration() {
        return this.f108306i;
    }

    public ColorStateList getBackColor() {
        return this.f108299c;
    }

    public Drawable getBackDrawable() {
        return this.f108297b;
    }

    public float getBackRadius() {
        return this.f108303f;
    }

    public PointF getBackSizeF() {
        return new PointF(this.f108321x.width(), this.f108321x.height());
    }

    public CharSequence getTextOff() {
        return this.f108285P;
    }

    public CharSequence getTextOn() {
        return this.f108284O;
    }

    public ColorStateList getThumbColor() {
        return this.f108301d;
    }

    public Drawable getThumbDrawable() {
        return this.f108295a;
    }

    public float getThumbHeight() {
        return this.f108310m;
    }

    public RectF getThumbMargin() {
        return this.f108304g;
    }

    public float getThumbRadius() {
        return this.f108302e;
    }

    public float getThumbRangeRatio() {
        return this.f108305h;
    }

    public float getThumbWidth() {
        return this.f108309l;
    }

    public int getTintColor() {
        return this.f108308k;
    }

    /* renamed from: h */
    public final void m114671h(AttributeSet attributeSet) {
        float f11;
        String str;
        float f12;
        float f13;
        String str2;
        int i11;
        int i12;
        int i13;
        int i14;
        Drawable drawable;
        float f14;
        ColorStateList colorStateList;
        Drawable drawable2;
        float f15;
        ColorStateList colorStateList2;
        boolean z11;
        int i15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f21;
        float f22;
        ColorStateList colorStateList3;
        TypedArray typedArrayObtainStyledAttributes;
        boolean z12;
        this.f108281L = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f108282M = ViewConfiguration.getPressedStateDuration() + ViewConfiguration.getTapTimeout();
        this.f108270B = new Paint(1);
        Paint paint = new Paint(1);
        this.f108283N = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f108283N.setStrokeWidth(getResources().getDisplayMetrics().density);
        this.f108287Q = getPaint();
        this.f108320w = new RectF();
        this.f108321x = new RectF();
        this.f108322y = new RectF();
        this.f108304g = new RectF();
        this.f108323z = new RectF();
        this.f108269A = new RectF();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 0.0f).setDuration(250L);
        this.f108275F = duration;
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f108275F.addUpdateListener(new C28455a());
        this.f108277H = new RectF();
        float f23 = getResources().getDisplayMetrics().density * 2.0f;
        TypedArray typedArrayObtainStyledAttributes2 = attributeSet == null ? null : getContext().obtainStyledAttributes(attributeSet, C28453R.styleable.SwitchButton);
        if (typedArrayObtainStyledAttributes2 != null) {
            Drawable drawable3 = typedArrayObtainStyledAttributes2.getDrawable(C28453R.styleable.SwitchButton_kswThumbDrawable);
            colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(C28453R.styleable.SwitchButton_kswThumbColor);
            float dimension = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswThumbMargin, f23);
            float dimension2 = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswThumbMarginLeft, dimension);
            float dimension3 = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswThumbMarginRight, dimension);
            float dimension4 = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswThumbMarginTop, dimension);
            float dimension5 = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswThumbMarginBottom, dimension);
            float dimension6 = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswThumbWidth, 0.0f);
            float dimension7 = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswThumbHeight, 0.0f);
            f11 = 0.0f;
            float dimension8 = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswThumbRadius, -1.0f);
            float dimension9 = typedArrayObtainStyledAttributes2.getDimension(C28453R.styleable.SwitchButton_kswBackRadius, -1.0f);
            Drawable drawable4 = typedArrayObtainStyledAttributes2.getDrawable(C28453R.styleable.SwitchButton_kswBackDrawable);
            ColorStateList colorStateList4 = typedArrayObtainStyledAttributes2.getColorStateList(C28453R.styleable.SwitchButton_kswBackColor);
            float f24 = typedArrayObtainStyledAttributes2.getFloat(C28453R.styleable.SwitchButton_kswThumbRangeRatio, 1.8f);
            int integer = typedArrayObtainStyledAttributes2.getInteger(C28453R.styleable.SwitchButton_kswAnimationDuration, 250);
            boolean z13 = typedArrayObtainStyledAttributes2.getBoolean(C28453R.styleable.SwitchButton_kswFadeBack, true);
            int color = typedArrayObtainStyledAttributes2.getColor(C28453R.styleable.SwitchButton_kswTintColor, 0);
            String string = typedArrayObtainStyledAttributes2.getString(C28453R.styleable.SwitchButton_kswTextOn);
            String string2 = typedArrayObtainStyledAttributes2.getString(C28453R.styleable.SwitchButton_kswTextOff);
            int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(C28453R.styleable.SwitchButton_kswTextThumbInset, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(C28453R.styleable.SwitchButton_kswTextExtra, 0);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(C28453R.styleable.SwitchButton_kswTextAdjust, 0);
            typedArrayObtainStyledAttributes2.recycle();
            f19 = dimension3;
            f21 = dimension4;
            f12 = dimension5;
            str2 = string;
            colorStateList2 = colorStateList4;
            f15 = dimension2;
            i15 = integer;
            z11 = z13;
            i14 = color;
            f17 = dimension8;
            f18 = f24;
            drawable2 = drawable3;
            i11 = dimensionPixelSize;
            i13 = dimensionPixelSize3;
            f14 = dimension6;
            f13 = dimension7;
            drawable = drawable4;
            str = string2;
            f16 = dimension9;
            i12 = dimensionPixelSize2;
        } else {
            f11 = 0.0f;
            str = null;
            f12 = 0.0f;
            f13 = 0.0f;
            str2 = null;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            drawable = null;
            f14 = 0.0f;
            colorStateList = null;
            drawable2 = null;
            f15 = 0.0f;
            colorStateList2 = null;
            z11 = true;
            i15 = 250;
            f16 = -1.0f;
            f17 = -1.0f;
            f18 = 1.8f;
            f19 = 0.0f;
            f21 = 0.0f;
        }
        float f25 = f12;
        if (attributeSet == null) {
            f22 = f15;
            colorStateList3 = colorStateList2;
            typedArrayObtainStyledAttributes = null;
        } else {
            f22 = f15;
            colorStateList3 = colorStateList2;
            typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.focusable, android.R.attr.clickable});
        }
        if (typedArrayObtainStyledAttributes != null) {
            z12 = true;
            boolean z14 = typedArrayObtainStyledAttributes.getBoolean(0, true);
            boolean z15 = typedArrayObtainStyledAttributes.getBoolean(1, z14);
            setFocusable(z14);
            setClickable(z15);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            z12 = true;
            setFocusable(true);
            setClickable(true);
        }
        this.f108284O = str2;
        this.f108285P = str;
        this.f108292V = i11;
        this.f108294W = i12;
        this.f108296a0 = i13;
        this.f108295a = drawable2;
        this.f108301d = colorStateList;
        this.f108271C = drawable2 != null;
        this.f108308k = i14;
        if (i14 == 0) {
            this.f108308k = m114665g(getContext(), f108266a1);
        }
        if (!this.f108271C && this.f108301d == null) {
            ColorStateList colorStateListM114687b = C28458b.m114687b(this.f108308k);
            this.f108301d = colorStateListM114687b;
            this.f108313p = colorStateListM114687b.getDefaultColor();
        }
        this.f108309l = m114668d(f14);
        this.f108310m = m114668d(f13);
        this.f108297b = drawable;
        ColorStateList colorStateList5 = colorStateList3;
        this.f108299c = colorStateList5;
        if (drawable == null) {
            z12 = false;
        }
        this.f108273D = z12;
        if (!z12 && colorStateList5 == null) {
            ColorStateList colorStateListM114686a = C28458b.m114686a(this.f108308k);
            this.f108299c = colorStateListM114686a;
            int defaultColor = colorStateListM114686a.getDefaultColor();
            this.f108314q = defaultColor;
            this.f108315r = this.f108299c.getColorForState(f108267b1, defaultColor);
        }
        this.f108304g.set(f22, f21, f19, f25);
        float f26 = f18;
        this.f108305h = this.f108304g.width() >= f11 ? Math.max(f26, 1.0f) : f26;
        this.f108302e = f17;
        this.f108303f = f16;
        long j11 = i15;
        this.f108306i = j11;
        this.f108307j = z11;
        this.f108275F.setDuration(j11);
        if (isChecked()) {
            setProgress(1.0f);
        }
    }

    /* renamed from: i */
    public boolean m114672i() {
        return this.f108274E;
    }

    /* renamed from: j */
    public boolean m114673j() {
        return this.f108307j;
    }

    /* renamed from: k */
    public final Layout m114674k(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.f108287Q, (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    /* renamed from: n */
    public void m114677n(CharSequence charSequence, CharSequence charSequence2) {
        this.f108284O = charSequence;
        this.f108285P = charSequence2;
        this.f108288R = null;
        this.f108289S = null;
        this.f108300c0 = false;
        requestLayout();
        invalidate();
    }

    /* renamed from: o */
    public void m114678o(float f11, float f12, float f13, float f14) {
        this.f108304g.set(f11, f12, f13, f14);
        this.f108300c0 = false;
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f108288R == null && !TextUtils.isEmpty(this.f108284O)) {
            this.f108288R = m114674k(this.f108284O);
        }
        if (this.f108289S == null && !TextUtils.isEmpty(this.f108285P)) {
            this.f108289S = m114674k(this.f108285P);
        }
        float width = this.f108288R != null ? r0.getWidth() : 0.0f;
        float width2 = this.f108289S != null ? r2.getWidth() : 0.0f;
        if (width == 0.0f && width2 == 0.0f) {
            this.f108290T = 0.0f;
        } else {
            this.f108290T = Math.max(width, width2);
        }
        float height = this.f108288R != null ? r0.getHeight() : 0.0f;
        float height2 = this.f108289S != null ? r2.getHeight() : 0.0f;
        if (height == 0.0f && height2 == 0.0f) {
            this.f108291U = 0.0f;
        } else {
            this.f108291U = Math.max(height, height2);
        }
        setMeasuredDimension(m114676m(i11), m114675l(i12));
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        m114677n(savedState.onText, savedState.offText);
        this.f108298b0 = true;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f108298b0 = false;
    }

    /* renamed from: p */
    public void m114679p(int i11, int i12) {
        this.f108309l = i11;
        this.f108310m = i12;
        this.f108300c0 = false;
        requestLayout();
    }

    /* renamed from: q */
    public final void m114680q() {
        int i11;
        if (this.f108309l == 0 || (i11 = this.f108310m) == 0 || this.f108311n == 0 || this.f108312o == 0) {
            return;
        }
        if (this.f108302e == -1.0f) {
            this.f108302e = Math.min(r0, i11) / 2.0f;
        }
        if (this.f108303f == -1.0f) {
            this.f108303f = Math.min(this.f108311n, this.f108312o) / 2.0f;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int iM114668d = m114668d((this.f108311n - Math.min(0.0f, this.f108304g.left)) - Math.min(0.0f, this.f108304g.right));
        float paddingTop = measuredHeight <= m114668d((this.f108312o - Math.min(0.0f, this.f108304g.top)) - Math.min(0.0f, this.f108304g.bottom)) ? getPaddingTop() + Math.max(0.0f, this.f108304g.top) : (((measuredHeight - r3) + 1) / 2.0f) + getPaddingTop() + Math.max(0.0f, this.f108304g.top);
        float paddingLeft = measuredWidth <= this.f108311n ? getPaddingLeft() + Math.max(0.0f, this.f108304g.left) : (((measuredWidth - iM114668d) + 1) / 2.0f) + getPaddingLeft() + Math.max(0.0f, this.f108304g.left);
        this.f108320w.set(paddingLeft, paddingTop, this.f108309l + paddingLeft, this.f108310m + paddingTop);
        RectF rectF = this.f108320w;
        float f11 = rectF.left;
        RectF rectF2 = this.f108304g;
        float f12 = f11 - rectF2.left;
        RectF rectF3 = this.f108321x;
        float f13 = rectF.top;
        float f14 = rectF2.top;
        rectF3.set(f12, f13 - f14, this.f108311n + f12, (f13 - f14) + this.f108312o);
        RectF rectF4 = this.f108322y;
        RectF rectF5 = this.f108320w;
        rectF4.set(rectF5.left, 0.0f, (this.f108321x.right - this.f108304g.right) - rectF5.width(), 0.0f);
        this.f108303f = Math.min(Math.min(this.f108321x.width(), this.f108321x.height()) / 2.0f, this.f108303f);
        Drawable drawable = this.f108297b;
        if (drawable != null) {
            RectF rectF6 = this.f108321x;
            drawable.setBounds((int) rectF6.left, (int) rectF6.top, m114668d(rectF6.right), m114668d(this.f108321x.bottom));
        }
        if (this.f108288R != null) {
            RectF rectF7 = this.f108321x;
            float fWidth = (rectF7.left + (((((rectF7.width() + this.f108292V) - this.f108309l) - this.f108304g.right) - this.f108288R.getWidth()) / 2.0f)) - this.f108296a0;
            RectF rectF8 = this.f108321x;
            float fHeight = rectF8.top + ((rectF8.height() - this.f108288R.getHeight()) / 2.0f);
            this.f108323z.set(fWidth, fHeight, this.f108288R.getWidth() + fWidth, this.f108288R.getHeight() + fHeight);
        }
        if (this.f108289S != null) {
            RectF rectF9 = this.f108321x;
            float fWidth2 = ((rectF9.right - (((((rectF9.width() + this.f108292V) - this.f108309l) - this.f108304g.left) - this.f108289S.getWidth()) / 2.0f)) - this.f108289S.getWidth()) + this.f108296a0;
            RectF rectF10 = this.f108321x;
            float fHeight2 = rectF10.top + ((rectF10.height() - this.f108289S.getHeight()) / 2.0f);
            this.f108269A.set(fWidth2, fHeight2, this.f108289S.getWidth() + fWidth2, this.f108289S.getHeight() + fHeight2);
        }
        this.f108300c0 = true;
    }

    /* renamed from: s */
    public void m114682s() {
        if (this.f108293V0 == null) {
            m114681r();
            return;
        }
        super.setOnCheckedChangeListener(null);
        m114681r();
        super.setOnCheckedChangeListener(this.f108293V0);
    }

    public void setAnimationDuration(long j11) {
        this.f108306i = j11;
    }

    public void setBackColor(ColorStateList colorStateList) {
        this.f108299c = colorStateList;
        if (colorStateList != null) {
            setBackDrawable(null);
        }
        invalidate();
    }

    public void setBackDrawable(Drawable drawable) {
        this.f108297b = drawable;
        this.f108273D = drawable != null;
        refreshDrawableState();
        this.f108300c0 = false;
        requestLayout();
        invalidate();
    }

    public void setBackRadius(float f11) {
        this.f108303f = f11;
        if (this.f108273D) {
            return;
        }
        invalidate();
    }

    public void setCheckedImmediatelyNoEvent(boolean z11) {
        if (this.f108293V0 == null) {
            setCheckedImmediately(z11);
            return;
        }
        super.setOnCheckedChangeListener(null);
        setCheckedImmediately(z11);
        super.setOnCheckedChangeListener(this.f108293V0);
    }

    public void setCheckedNoEvent(boolean z11) {
        if (this.f108293V0 == null) {
            setChecked(z11);
            return;
        }
        super.setOnCheckedChangeListener(null);
        setChecked(z11);
        super.setOnCheckedChangeListener(this.f108293V0);
    }

    public void setDrawDebugRect(boolean z11) {
        this.f108274E = z11;
        invalidate();
    }

    public void setFadeBack(boolean z11) {
        this.f108307j = z11;
    }

    public void setTextAdjust(int i11) {
        this.f108296a0 = i11;
        this.f108300c0 = false;
        requestLayout();
        invalidate();
    }

    public void setTextExtra(int i11) {
        this.f108294W = i11;
        this.f108300c0 = false;
        requestLayout();
        invalidate();
    }

    public void setTextThumbInset(int i11) {
        this.f108292V = i11;
        this.f108300c0 = false;
        requestLayout();
        invalidate();
    }

    public void setThumbColor(ColorStateList colorStateList) {
        this.f108301d = colorStateList;
        if (colorStateList != null) {
            setThumbDrawable(null);
        }
        invalidate();
    }

    public void setThumbDrawable(Drawable drawable) {
        this.f108295a = drawable;
        this.f108271C = drawable != null;
        refreshDrawableState();
        this.f108300c0 = false;
        requestLayout();
        invalidate();
    }

    public void setThumbMargin(RectF rectF) {
        if (rectF == null) {
            m114678o(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            m114678o(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public void setThumbRadius(float f11) {
        this.f108302e = f11;
        if (this.f108271C) {
            return;
        }
        invalidate();
    }

    public void setThumbRangeRatio(float f11) {
        this.f108305h = f11;
        this.f108300c0 = false;
        requestLayout();
    }

    public void setTintColor(int i11) {
        this.f108308k = i11;
        this.f108301d = C28458b.m114687b(i11);
        this.f108299c = C28458b.m114686a(this.f108308k);
        this.f108273D = false;
        this.f108271C = false;
        refreshDrawableState();
        invalidate();
    }

    /* renamed from: t */
    public void m114683t() {
        if (this.f108293V0 == null) {
            toggle();
            return;
        }
        super.setOnCheckedChangeListener(null);
        toggle();
        super.setOnCheckedChangeListener(this.f108293V0);
    }

    private boolean getStatusBasedOnPos() {
        if (getProgress() > 0.5f) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public final void m114667c() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        this.f108272C0 = true;
    }

    /* renamed from: d */
    public final int m114668d(double d11) {
        return (int) Math.ceil(d11);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        int[] iArr;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        super.drawableStateChanged();
        if (!this.f108271C && (colorStateList2 = this.f108301d) != null) {
            this.f108313p = colorStateList2.getColorForState(getDrawableState(), this.f108313p);
        } else {
            setDrawableState(this.f108295a);
        }
        if (isChecked()) {
            iArr = f108268c1;
        } else {
            iArr = f108267b1;
        }
        ColorStateList textColors = getTextColors();
        if (textColors != null) {
            int defaultColor = textColors.getDefaultColor();
            this.f108316s = textColors.getColorForState(f108267b1, defaultColor);
            this.f108317t = textColors.getColorForState(f108268c1, defaultColor);
        }
        if (!this.f108273D && (colorStateList = this.f108299c) != null) {
            int colorForState = colorStateList.getColorForState(getDrawableState(), this.f108314q);
            this.f108314q = colorForState;
            this.f108315r = this.f108299c.getColorForState(iArr, colorForState);
            return;
        }
        Drawable drawable = this.f108297b;
        if ((drawable instanceof StateListDrawable) && this.f108307j) {
            drawable.setState(iArr);
            this.f108319v = this.f108297b.getCurrent().mutate();
        } else {
            this.f108319v = null;
        }
        setDrawableState(this.f108297b);
        Drawable drawable2 = this.f108297b;
        if (drawable2 != null) {
            this.f108318u = drawable2.getCurrent().mutate();
        }
    }

    /* renamed from: f */
    public final Drawable m114670f(Context context, int i11) {
        return context.getDrawable(i11);
    }

    /* renamed from: l */
    public final int m114675l(int i11) {
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (this.f108310m == 0 && this.f108271C) {
            this.f108310m = this.f108295a.getIntrinsicHeight();
        }
        if (mode == 1073741824) {
            if (this.f108310m != 0) {
                RectF rectF = this.f108304g;
                this.f108312o = m114668d(r6 + rectF.top + rectF.bottom);
                this.f108312o = m114668d(Math.max(r6, this.f108291U));
                if ((((r6 + getPaddingTop()) + getPaddingBottom()) - Math.min(0.0f, this.f108304g.top)) - Math.min(0.0f, this.f108304g.bottom) > size) {
                    this.f108310m = 0;
                }
            }
            if (this.f108310m == 0) {
                int iM114668d = m114668d(((size - getPaddingTop()) - getPaddingBottom()) + Math.min(0.0f, this.f108304g.top) + Math.min(0.0f, this.f108304g.bottom));
                this.f108312o = iM114668d;
                if (iM114668d < 0) {
                    this.f108312o = 0;
                    this.f108310m = 0;
                    return size;
                }
                RectF rectF2 = this.f108304g;
                this.f108310m = m114668d((iM114668d - rectF2.top) - rectF2.bottom);
            }
            if (this.f108310m < 0) {
                this.f108312o = 0;
                this.f108310m = 0;
            }
            return size;
        }
        if (this.f108310m == 0) {
            this.f108310m = m114668d(getResources().getDisplayMetrics().density * 20.0f);
        }
        float f11 = this.f108310m;
        RectF rectF3 = this.f108304g;
        int iM114668d2 = m114668d(f11 + rectF3.top + rectF3.bottom);
        this.f108312o = iM114668d2;
        if (iM114668d2 < 0) {
            this.f108312o = 0;
            this.f108310m = 0;
            return size;
        }
        int iM114668d3 = m114668d(this.f108291U - iM114668d2);
        if (iM114668d3 > 0) {
            this.f108312o += iM114668d3;
            this.f108310m += iM114668d3;
        }
        int iMax = Math.max(this.f108310m, this.f108312o);
        return Math.max(Math.max(iMax, getPaddingTop() + iMax + getPaddingBottom()), getSuggestedMinimumHeight());
    }

    /* renamed from: m */
    public final int m114676m(int i11) {
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (this.f108309l == 0 && this.f108271C) {
            this.f108309l = this.f108295a.getIntrinsicWidth();
        }
        int iM114668d = m114668d(this.f108290T);
        if (this.f108305h == 0.0f) {
            this.f108305h = 1.8f;
        }
        if (mode == 1073741824) {
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            if (this.f108309l != 0) {
                int iM114668d2 = m114668d(r2 * this.f108305h);
                int i12 = this.f108294W + iM114668d;
                int i13 = iM114668d2 - this.f108309l;
                RectF rectF = this.f108304g;
                int iM114668d3 = i12 - (i13 + m114668d(Math.max(rectF.left, rectF.right)));
                float f11 = iM114668d2;
                RectF rectF2 = this.f108304g;
                int iM114668d4 = m114668d(rectF2.left + f11 + rectF2.right + Math.max(iM114668d3, 0));
                this.f108311n = iM114668d4;
                if (iM114668d4 < 0) {
                    this.f108309l = 0;
                }
                if (f11 + Math.max(this.f108304g.left, 0.0f) + Math.max(this.f108304g.right, 0.0f) + Math.max(iM114668d3, 0) > paddingLeft) {
                    this.f108309l = 0;
                }
            }
            if (this.f108309l == 0) {
                int iM114668d5 = m114668d((((size - getPaddingLeft()) - getPaddingRight()) - Math.max(this.f108304g.left, 0.0f)) - Math.max(this.f108304g.right, 0.0f));
                if (iM114668d5 < 0) {
                    this.f108309l = 0;
                    this.f108311n = 0;
                    return size;
                }
                float f12 = iM114668d5;
                this.f108309l = m114668d(f12 / this.f108305h);
                RectF rectF3 = this.f108304g;
                int iM114668d6 = m114668d(f12 + rectF3.left + rectF3.right);
                this.f108311n = iM114668d6;
                if (iM114668d6 < 0) {
                    this.f108309l = 0;
                    this.f108311n = 0;
                    return size;
                }
                int i14 = iM114668d + this.f108294W;
                int i15 = iM114668d5 - this.f108309l;
                RectF rectF4 = this.f108304g;
                int iM114668d7 = i14 - (i15 + m114668d(Math.max(rectF4.left, rectF4.right)));
                if (iM114668d7 > 0) {
                    this.f108309l -= iM114668d7;
                }
                if (this.f108309l < 0) {
                    this.f108309l = 0;
                    this.f108311n = 0;
                }
            }
            return size;
        }
        if (this.f108309l == 0) {
            this.f108309l = m114668d(getResources().getDisplayMetrics().density * 20.0f);
        }
        if (this.f108305h == 0.0f) {
            this.f108305h = 1.8f;
        }
        int iM114668d8 = m114668d(this.f108309l * this.f108305h);
        float f13 = iM114668d + this.f108294W;
        float f14 = iM114668d8 - this.f108309l;
        RectF rectF5 = this.f108304g;
        int iM114668d9 = m114668d(f13 - ((f14 + Math.max(rectF5.left, rectF5.right)) + this.f108292V));
        float f15 = iM114668d8;
        RectF rectF6 = this.f108304g;
        int iM114668d10 = m114668d(rectF6.left + f15 + rectF6.right + Math.max(0, iM114668d9));
        this.f108311n = iM114668d10;
        if (iM114668d10 < 0) {
            this.f108309l = 0;
            this.f108311n = 0;
            return size;
        }
        int iM114668d11 = m114668d(f15 + Math.max(0.0f, this.f108304g.left) + Math.max(0.0f, this.f108304g.right) + Math.max(0, iM114668d9));
        return Math.max(iM114668d11, getPaddingLeft() + iM114668d11 + getPaddingRight());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i11;
        int i12;
        Layout layout;
        RectF rectF;
        RectF rectF2;
        float progress;
        int i13;
        Drawable drawable;
        Drawable drawable2;
        super.onDraw(canvas);
        if (!this.f108300c0) {
            m114680q();
        }
        if (this.f108300c0) {
            if (this.f108273D) {
                if (this.f108307j && this.f108318u != null && this.f108319v != null) {
                    if (isChecked()) {
                        drawable = this.f108318u;
                    } else {
                        drawable = this.f108319v;
                    }
                    if (isChecked()) {
                        drawable2 = this.f108319v;
                    } else {
                        drawable2 = this.f108318u;
                    }
                    int progress2 = (int) (getProgress() * 255.0f);
                    drawable.setAlpha(progress2);
                    drawable.draw(canvas);
                    drawable2.setAlpha(255 - progress2);
                    drawable2.draw(canvas);
                } else {
                    this.f108297b.setAlpha(255);
                    this.f108297b.draw(canvas);
                }
            } else if (this.f108307j) {
                if (isChecked()) {
                    i11 = this.f108314q;
                } else {
                    i11 = this.f108315r;
                }
                if (isChecked()) {
                    i12 = this.f108315r;
                } else {
                    i12 = this.f108314q;
                }
                int progress3 = (int) (getProgress() * 255.0f);
                this.f108270B.setARGB((Color.alpha(i11) * progress3) / 255, Color.red(i11), Color.green(i11), Color.blue(i11));
                RectF rectF3 = this.f108321x;
                float f11 = this.f108303f;
                canvas.drawRoundRect(rectF3, f11, f11, this.f108270B);
                this.f108270B.setARGB((Color.alpha(i12) * (255 - progress3)) / 255, Color.red(i12), Color.green(i12), Color.blue(i12));
                RectF rectF4 = this.f108321x;
                float f12 = this.f108303f;
                canvas.drawRoundRect(rectF4, f12, f12, this.f108270B);
                this.f108270B.setAlpha(255);
            } else {
                this.f108270B.setColor(this.f108314q);
                RectF rectF5 = this.f108321x;
                float f13 = this.f108303f;
                canvas.drawRoundRect(rectF5, f13, f13, this.f108270B);
            }
            if (getProgress() > 0.5d) {
                layout = this.f108288R;
            } else {
                layout = this.f108289S;
            }
            if (getProgress() > 0.5d) {
                rectF = this.f108323z;
            } else {
                rectF = this.f108269A;
            }
            if (layout != null && rectF != null) {
                double progress4 = getProgress();
                float progress5 = getProgress();
                if (progress4 >= 0.75d) {
                    progress = (progress5 * 4.0f) - 3.0f;
                } else if (progress5 < 0.25d) {
                    progress = 1.0f - (getProgress() * 4.0f);
                } else {
                    progress = 0.0f;
                }
                int i14 = (int) (progress * 255.0f);
                if (getProgress() > 0.5d) {
                    i13 = this.f108316s;
                } else {
                    i13 = this.f108317t;
                }
                layout.getPaint().setARGB((Color.alpha(i13) * i14) / 255, Color.red(i13), Color.green(i13), Color.blue(i13));
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                layout.draw(canvas);
                canvas.restore();
            }
            this.f108277H.set(this.f108320w);
            this.f108277H.offset(this.f108276G * this.f108322y.width(), 0.0f);
            if (this.f108271C) {
                Drawable drawable3 = this.f108295a;
                RectF rectF6 = this.f108277H;
                drawable3.setBounds((int) rectF6.left, (int) rectF6.top, m114668d(rectF6.right), m114668d(this.f108277H.bottom));
                this.f108295a.draw(canvas);
            } else {
                this.f108270B.setColor(this.f108313p);
                RectF rectF7 = this.f108277H;
                float f14 = this.f108302e;
                canvas.drawRoundRect(rectF7, f14, f14, this.f108270B);
            }
            if (this.f108274E) {
                this.f108283N.setColor(Color.parseColor("#AA0000"));
                canvas.drawRect(this.f108321x, this.f108283N);
                this.f108283N.setColor(Color.parseColor("#0000FF"));
                canvas.drawRect(this.f108277H, this.f108283N);
                this.f108283N.setColor(Color.parseColor("#000000"));
                RectF rectF8 = this.f108322y;
                float f15 = rectF8.left;
                float f16 = this.f108320w.top;
                canvas.drawLine(f15, f16, rectF8.right, f16, this.f108283N);
                this.f108283N.setColor(Color.parseColor("#00CC00"));
                if (getProgress() > 0.5d) {
                    rectF2 = this.f108323z;
                } else {
                    rectF2 = this.f108269A;
                }
                canvas.drawRect(rectF2, this.f108283N);
            }
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.onText = this.f108284O;
        savedState.offText = this.f108285P;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 == i13 && i12 == i14) {
            return;
        }
        m114680q();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !isClickable() || !isFocusable() || !this.f108300c0) {
            return false;
        }
        int action = motionEvent.getAction();
        float x11 = motionEvent.getX() - this.f108278I;
        float y11 = motionEvent.getY() - this.f108279J;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    float x12 = motionEvent.getX();
                    setProgress(getProgress() + ((x12 - this.f108280K) / this.f108322y.width()));
                    this.f108280K = x12;
                    if (!this.f108272C0 && (Math.abs(x11) > this.f108281L / 2.0f || Math.abs(y11) > this.f108281L / 2.0f)) {
                        if (y11 != 0.0f && Math.abs(x11) <= Math.abs(y11)) {
                            if (Math.abs(y11) > Math.abs(x11)) {
                                return false;
                            }
                        } else {
                            m114667c();
                        }
                    }
                }
            } else {
                this.f108272C0 = false;
                float eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
                if (Math.abs(x11) < this.f108281L && Math.abs(y11) < this.f108281L && eventTime < this.f108282M) {
                    performClick();
                } else {
                    boolean statusBasedOnPos = getStatusBasedOnPos();
                    if (statusBasedOnPos != isChecked()) {
                        playSoundEffect(0);
                        setChecked(statusBasedOnPos);
                    } else {
                        m114666b(statusBasedOnPos);
                    }
                }
                if (isPressed()) {
                    if (this.f108286P0 == null) {
                        this.f108286P0 = new RunnableC28456b(this, null);
                    }
                    if (!post(this.f108286P0)) {
                        this.f108286P0.run();
                    }
                }
            }
        } else {
            this.f108278I = motionEvent.getX();
            this.f108279J = motionEvent.getY();
            this.f108280K = this.f108278I;
            setPressed(true);
        }
        return true;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    /* renamed from: r */
    public void m114681r() {
        setCheckedImmediately(!isChecked());
    }

    public void setBackColorRes(int i11) {
        setBackColor(m114669e(getContext(), i11));
    }

    public void setBackDrawableRes(int i11) {
        setBackDrawable(m114670f(getContext(), i11));
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        if (isChecked() != z11) {
            m114666b(z11);
        }
        if (this.f108298b0) {
            setCheckedImmediatelyNoEvent(z11);
        } else {
            super.setChecked(z11);
        }
    }

    public void setCheckedImmediately(boolean z11) {
        float f11;
        super.setChecked(z11);
        ValueAnimator valueAnimator = this.f108275F;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f108275F.cancel();
        }
        if (z11) {
            f11 = 1.0f;
        } else {
            f11 = 0.0f;
        }
        setProgress(f11);
        invalidate();
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        super.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f108293V0 = onCheckedChangeListener;
    }

    public void setThumbColorRes(int i11) {
        setThumbColor(m114669e(getContext(), i11));
    }

    public void setThumbDrawableRes(int i11) {
        setThumbDrawable(m114670f(getContext(), i11));
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f108274E = false;
        this.f108298b0 = false;
        this.f108300c0 = false;
        this.f108272C0 = false;
        m114671h(attributeSet);
    }

    public SwitchButton(Context context) {
        super(context);
        this.f108274E = false;
        this.f108298b0 = false;
        this.f108300c0 = false;
        this.f108272C0 = false;
        m114671h(null);
    }
}
