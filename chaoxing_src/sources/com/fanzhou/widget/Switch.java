package com.fanzhou.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CompoundButton;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Switch extends CompoundButton {

    /* renamed from: F */
    public static final int f100675F = 0;

    /* renamed from: G */
    public static final int f100676G = 1;

    /* renamed from: H */
    public static final int f100677H = 2;

    /* renamed from: I */
    public static final int f100678I = 1;

    /* renamed from: J */
    public static final int f100679J = 2;

    /* renamed from: K */
    public static final int f100680K = 3;

    /* renamed from: L */
    public static final int[] f100681L = {16842912};

    /* renamed from: A */
    public ColorStateList f100682A;

    /* renamed from: B */
    public Layout f100683B;

    /* renamed from: C */
    public Layout f100684C;

    /* renamed from: D */
    public Context f100685D;

    /* renamed from: E */
    public final Rect f100686E;

    /* renamed from: a */
    public Drawable f100687a;

    /* renamed from: b */
    public Drawable f100688b;

    /* renamed from: c */
    public int f100689c;

    /* renamed from: d */
    public int f100690d;

    /* renamed from: e */
    public int f100691e;

    /* renamed from: f */
    public int f100692f;

    /* renamed from: g */
    public int f100693g;

    /* renamed from: h */
    public int f100694h;

    /* renamed from: i */
    public int f100695i;

    /* renamed from: j */
    public CharSequence f100696j;

    /* renamed from: k */
    public CharSequence f100697k;

    /* renamed from: l */
    public int f100698l;

    /* renamed from: m */
    public int f100699m;

    /* renamed from: n */
    public float f100700n;

    /* renamed from: o */
    public float f100701o;

    /* renamed from: p */
    public VelocityTracker f100702p;

    /* renamed from: q */
    public int f100703q;

    /* renamed from: r */
    public float f100704r;

    /* renamed from: s */
    public int f100705s;

    /* renamed from: t */
    public int f100706t;

    /* renamed from: u */
    public int f100707u;

    /* renamed from: v */
    public int f100708v;

    /* renamed from: w */
    public int f100709w;

    /* renamed from: x */
    public int f100710x;

    /* renamed from: y */
    public int f100711y;

    /* renamed from: z */
    public TextPaint f100712z;

    public Switch(Context context) {
        this(context, null);
        this.f100685D = context;
    }

    /* renamed from: g */
    public void m107240g(Typeface tf2, int style) {
        if (style <= 0) {
            this.f100712z.setFakeBoldText(false);
            this.f100712z.setTextSkewX(0.0f);
            setSwitchTypeface(tf2);
        } else {
            Typeface typefaceDefaultFromStyle = tf2 == null ? Typeface.defaultFromStyle(style) : Typeface.create(tf2, style);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & style;
            this.f100712z.setFakeBoldText((i11 & 1) != 0);
            this.f100712z.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    /* renamed from: h */
    public final void m107241h(int typefaceIndex, int styleIndex) {
        m107240g(typefaceIndex != 1 ? typefaceIndex != 2 ? typefaceIndex != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, styleIndex);
    }

    /* renamed from: i */
    public final void m107242i(MotionEvent ev2) {
        boolean targetCheckedState = false;
        this.f100698l = 0;
        boolean z11 = ev2.getAction() == 1 && isEnabled();
        m107235b(ev2);
        if (!z11) {
            m107234a(isChecked());
            return;
        }
        this.f100702p.computeCurrentVelocity(1000);
        float xVelocity = this.f100702p.getXVelocity();
        if (Math.abs(xVelocity) <= this.f100703q) {
            targetCheckedState = getTargetCheckedState();
        } else if (xVelocity > 0.0f) {
            targetCheckedState = true;
        }
        m107234a(targetCheckedState);
    }

    private boolean getTargetCheckedState() {
        return this.f100704r >= ((float) (getThumbScrollRange() / 2));
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f100688b;
        if (drawable == null) {
            return 0;
        }
        drawable.getPadding(this.f100686E);
        int i11 = this.f100705s - this.f100707u;
        Rect rect = this.f100686E;
        return (i11 - rect.left) - rect.right;
    }

    /* renamed from: c */
    public final boolean m107236c(float x11, float y11) {
        this.f100687a.getPadding(this.f100686E);
        int i11 = this.f100709w;
        int i12 = this.f100699m;
        int i13 = i11 - i12;
        int i14 = (this.f100708v + ((int) (this.f100704r + 0.5f))) - i12;
        int i15 = this.f100707u + i14;
        Rect rect = this.f100686E;
        return x11 > ((float) i14) && x11 < ((float) (((i15 + rect.left) + rect.right) + i12)) && y11 > ((float) i13) && y11 < ((float) (this.f100711y + i12));
    }

    /* renamed from: d */
    public final Layout m107237d(CharSequence text) {
        if (text == null) {
            text = "";
        }
        return new StaticLayout(text, this.f100712z, (int) Math.ceil(Layout.getDesiredWidth(r1, r2)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: f */
    public void m107239f(Context context, int resid) throws Resources.NotFoundException {
        this.f100685D = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resid, C25727R.styleable.TextAppearance);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(C25727R.styleable.TextAppearance_textColorFZ);
        if (colorStateList != null) {
            this.f100682A = colorStateList;
        } else {
            this.f100682A = getTextColors();
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.TextAppearance_textSizeFZ, 0);
        if (dimensionPixelSize != 0) {
            float f11 = dimensionPixelSize;
            if (f11 != this.f100712z.getTextSize()) {
                this.f100712z.setTextSize(f11);
                requestLayout();
            }
        }
        m107241h(typedArrayObtainStyledAttributes.getInt(C25727R.styleable.TextAppearance_typeface, -1), typedArrayObtainStyledAttributes.getInt(C25727R.styleable.TextAppearance_textStyle, -1));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CharSequence getTextOff() {
        return this.f100697k;
    }

    public CharSequence getTextOn() {
        return this.f100696j;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int extraSpace) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f100681L);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent ev2) {
        this.f100702p.addMovement(ev2);
        int actionMasked = ev2.getActionMasked();
        C6335d.m22919d().mo22905d("SvenDebug", "MotionEvent : " + actionMasked);
        if (actionMasked == 0) {
            C6335d.m22919d().mo22905d("SvenDebug", "MotionEvent.ACTION_DOWN");
            float x11 = ev2.getX();
            float y11 = ev2.getY();
            if (isEnabled() && m107236c(x11, y11)) {
                C6335d.m22919d().mo22905d("SvenDebug", "Enable in widget rect");
                this.f100698l = 1;
                this.f100700n = x11;
                this.f100701o = y11;
            }
        } else if (actionMasked == 1) {
            C6335d.m22919d().mo22905d("SvenDebug", "MotionEvent.ACTION_UP|ACTION_CANCEL");
            if (this.f100698l == 2) {
                m107242i(ev2);
                return true;
            }
            this.f100698l = 0;
            this.f100702p.clear();
        } else if (actionMasked == 2) {
            C6335d.m22919d().mo22905d("SvenDebug", "MotionEvent.ACTION_MOVE");
            int i11 = this.f100698l;
            if (i11 == 1) {
                C6335d.m22919d().mo22905d("SvenDebug", "TOUCH_MODE_DOWN:mTouchSlop = " + this.f100699m);
                float x12 = ev2.getX();
                float y12 = ev2.getY();
                if (Math.abs(x12 - this.f100700n) > this.f100699m || Math.abs(y12 - this.f100701o) > this.f100699m) {
                    this.f100698l = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f100700n = x12;
                    this.f100701o = y12;
                    return true;
                }
            } else if (i11 == 2) {
                C6335d.m22919d().mo22905d("SvenDebug", "TOUCH_MODE_DRAGGING");
                float x13 = ev2.getX();
                float fMax = Math.max(0.0f, Math.min(this.f100704r + (x13 - this.f100700n), getThumbScrollRange()));
                if (fMax != this.f100704r) {
                    this.f100704r = fMax;
                    this.f100700n = x13;
                    invalidate();
                }
                return true;
            }
        } else if (actionMasked == 3) {
        }
        return super.onTouchEvent(ev2);
    }

    public void setSwitchTypeface(Typeface tf2) {
        if (this.f100712z.getTypeface() != tf2) {
            this.f100712z.setTypeface(tf2);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence textOff) {
        this.f100697k = textOff;
        requestLayout();
    }

    public void setTextOn(CharSequence textOn) {
        this.f100696j = textOn;
        requestLayout();
    }

    public Switch(Context context, AttributeSet attrs) {
        this(context, attrs, C25727R.attr.cxSwitchStyle);
        this.f100685D = context;
    }

    /* renamed from: a */
    public final void m107234a(boolean newCheckedState) {
        setChecked(newCheckedState);
    }

    /* renamed from: b */
    public final void m107235b(MotionEvent ev2) {
        MotionEvent motionEventObtain = MotionEvent.obtain(ev2);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
        C6335d.m22919d().mo22905d("SvenDebug", "dispatchPopulateAccessibilityEvent");
        m107238e(event);
        return false;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f100687a;
        if (drawable != null) {
            drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f100688b;
        if (drawable2 != null) {
            drawable2.setState(drawableState);
        }
        invalidate();
    }

    /* renamed from: e */
    public void m107238e(AccessibilityEvent event) {
        if (isChecked()) {
            CharSequence text = this.f100683B.getText();
            if (TextUtils.isEmpty(text)) {
                text = this.f100685D.getString(C25727R.string.switch_on);
            }
            event.getText().add(text);
            return;
        }
        CharSequence text2 = this.f100684C.getText();
        if (TextUtils.isEmpty(text2)) {
            text2 = this.f100685D.getString(C25727R.string.switch_off);
        }
        event.getText().add(text2);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f100705s;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.f100695i;
        }
        return compoundPaddingRight;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Layout layout;
        super.onDraw(canvas);
        int i11 = this.f100708v;
        int i12 = this.f100709w;
        int i13 = this.f100710x;
        int i14 = this.f100711y;
        this.f100688b.setBounds(i11, i12, i13, i14);
        this.f100688b.draw(canvas);
        canvas.save();
        this.f100688b.getPadding(this.f100686E);
        Rect rect = this.f100686E;
        int i15 = i11 + rect.left;
        int i16 = rect.top + i12;
        int i17 = i13 - rect.right;
        int i18 = i14 - rect.bottom;
        canvas.clipRect(i15, i12, i17, i14);
        this.f100687a.getPadding(this.f100686E);
        int i19 = (int) (this.f100704r + 0.5f);
        Rect rect2 = this.f100686E;
        this.f100687a.setBounds((i15 - rect2.left) + i19, i16, i15 + i19 + this.f100707u + rect2.right, i18);
        this.f100687a.draw(canvas);
        ColorStateList colorStateList = this.f100682A;
        if (colorStateList != null) {
            this.f100712z.setColor(colorStateList.getColorForState(getDrawableState(), this.f100682A.getDefaultColor()));
        }
        this.f100712z.drawableState = getDrawableState();
        if (getTargetCheckedState()) {
            layout = this.f100683B;
        } else {
            layout = this.f100684C;
        }
        canvas.translate(((r3 + r0) / 2) - (layout.getWidth() / 2), ((i16 + i18) / 2) - (layout.getHeight() / 2));
        layout.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        float thumbScrollRange;
        int i11;
        int paddingTop;
        int height;
        super.onLayout(changed, left, top2, right, bottom);
        if (isChecked()) {
            thumbScrollRange = getThumbScrollRange();
        } else {
            thumbScrollRange = 0.0f;
        }
        this.f100704r = thumbScrollRange;
        int width = getWidth() - getPaddingRight();
        int i12 = width - this.f100705s;
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i11 = this.f100706t;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f100706t;
                this.f100708v = i12;
                this.f100709w = paddingTop;
                this.f100711y = height;
                this.f100710x = width;
            }
        } else {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i11 = this.f100706t;
            paddingTop = paddingTop2 - (i11 / 2);
        }
        height = i11 + paddingTop;
        this.f100708v = i12;
        this.f100709w = paddingTop;
        this.f100711y = height;
        this.f100710x = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (this.f100683B == null) {
            this.f100683B = m107237d(this.f100696j);
        }
        if (this.f100684C == null) {
            this.f100684C = m107237d(this.f100697k);
        }
        this.f100688b.getPadding(this.f100686E);
        int iMax = Math.max(this.f100683B.getWidth(), this.f100684C.getWidth());
        int i11 = this.f100694h;
        int i12 = (iMax * 2) + (this.f100692f * 2) + (this.f100693g * 2);
        Rect rect = this.f100686E;
        int iMax2 = Math.max(i11, i12 + rect.left + rect.right);
        int height = this.f100684C.getHeight() + this.f100690d + this.f100691e;
        this.f100707u = iMax + this.f100692f + this.f100693g;
        if (mode == Integer.MIN_VALUE) {
            Math.min(size, iMax2);
        }
        if (mode2 == Integer.MIN_VALUE) {
            Math.min(size2, height);
        }
        this.f100705s = iMax2;
        this.f100706t = height;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getMeasuredHeight() < height) {
            setMeasuredDimension(getMeasuredWidth(), height);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        float thumbScrollRange;
        super.setChecked(checked);
        if (checked) {
            thumbScrollRange = getThumbScrollRange();
        } else {
            thumbScrollRange = 0.0f;
        }
        this.f100704r = thumbScrollRange;
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable who) {
        if (!super.verifyDrawable(who) && who != this.f100687a && who != this.f100688b) {
            return false;
        }
        return true;
    }

    public Switch(Context context, AttributeSet attrs, int defStyle) throws Resources.NotFoundException {
        super(context, attrs, defStyle);
        this.f100702p = VelocityTracker.obtain();
        this.f100686E = new Rect();
        this.f100685D = context;
        this.f100712z = new TextPaint(1);
        this.f100712z.density = getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.CXSwitch, defStyle, 0);
        this.f100687a = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.CXSwitch_cxSwitchThumb);
        this.f100688b = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.CXSwitch_cxSwitchTrack);
        this.f100696j = typedArrayObtainStyledAttributes.getText(C25727R.styleable.CXSwitch_cxSwitchTextOn);
        this.f100697k = typedArrayObtainStyledAttributes.getText(C25727R.styleable.CXSwitch_cxSwitchTextOff);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CXSwitch_cxSwitchThumbTextPadding, 0);
        this.f100689c = dimensionPixelSize;
        this.f100690d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CXSwitch_cxSwitchThumbTextPaddingTop, dimensionPixelSize);
        this.f100691e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CXSwitch_cxSwitchThumbTextPaddingBottom, this.f100689c);
        this.f100692f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CXSwitch_cxSwitchThumbTextPaddingLeft, this.f100689c);
        this.f100693g = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CXSwitch_cxSwitchThumbTextPaddingRight, this.f100689c);
        this.f100694h = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CXSwitch_cxSwitchSwitchMinWidth, 0);
        this.f100695i = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CXSwitch_cxSwitchSwitchPadding, 0);
        C6335d.m22919d().mo22905d("SvenDebug", "mTextOn:" + ((Object) this.f100696j));
        C6335d.m22919d().mo22905d("SvenDebug", "mTextOff:" + ((Object) this.f100697k));
        C6335d.m22919d().mo22905d("SvenDebug", "mThumbTextPadding:" + this.f100689c);
        C6335d.m22919d().mo22905d("SvenDebug", "mSwitchMinWidth:" + this.f100694h);
        C6335d.m22919d().mo22905d("SvenDebug", "mSwitchPadding:" + this.f100695i);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.CXSwitch_cxSwitchSwitchTextAppearance, 0);
        if (resourceId != 0) {
            m107239f(context, resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f100699m = viewConfiguration.getScaledTouchSlop();
        this.f100703q = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }
}
