package com.viewpagerindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.viewpagerindicator.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31611b extends LinearLayout {

    /* renamed from: f */
    public static final int[] f121299f = {R.attr.divider, R.attr.showDividers, R.attr.dividerPadding};

    /* renamed from: g */
    public static final int f121300g = 0;

    /* renamed from: h */
    public static final int f121301h = 1;

    /* renamed from: i */
    public static final int f121302i = 2;

    /* renamed from: a */
    public Drawable f121303a;

    /* renamed from: b */
    public int f121304b;

    /* renamed from: c */
    public int f121305c;

    /* renamed from: d */
    public int f121306d;

    /* renamed from: e */
    public int f121307e;

    /* renamed from: e */
    public final boolean m127662e(int childIndex) {
        if (childIndex != 0 && childIndex != getChildCount() && (this.f121306d & 2) != 0) {
            for (int i11 = childIndex - 1; i11 >= 0; i11--) {
                if (getChildAt(i11).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m127660c(Canvas canvas, int top2) {
        this.f121303a.setBounds(getPaddingLeft() + this.f121307e, top2, (getWidth() - getPaddingRight()) - this.f121307e, this.f121305c + top2);
        this.f121303a.draw(canvas);
    }

    /* renamed from: d */
    public final void m127661d(Canvas canvas, int left) {
        this.f121303a.setBounds(left, getPaddingTop() + this.f121307e, this.f121304b + left, (getHeight() - getPaddingBottom()) - this.f121307e);
        this.f121303a.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f121303a != null) {
            if (getOrientation() == 1) {
                m127659b(canvas);
            } else {
                m127658a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout
    public void setDividerDrawable(Drawable divider) {
        if (divider == this.f121303a) {
            return;
        }
        this.f121303a = divider;
        if (divider != null) {
            this.f121304b = divider.getIntrinsicWidth();
            this.f121305c = divider.getIntrinsicHeight();
        } else {
            this.f121304b = 0;
            this.f121305c = 0;
        }
        setWillNotDraw(divider == null);
        requestLayout();
    }

    public C31611b(Context context, int themeAttr) {
        super(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, f121299f, themeAttr, 0);
        setDividerDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
        this.f121307e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f121306d = typedArrayObtainStyledAttributes.getInteger(1, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final void m127658a(Canvas canvas) {
        int right;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8 && m127662e(i11)) {
                m127661d(canvas, childAt.getLeft() - ((LinearLayout.LayoutParams) childAt.getLayoutParams()).leftMargin);
            }
        }
        if (m127662e(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            if (childAt2 == null) {
                right = (getWidth() - getPaddingRight()) - this.f121304b;
            } else {
                right = childAt2.getRight();
            }
            m127661d(canvas, right);
        }
    }

    /* renamed from: b */
    public final void m127659b(Canvas canvas) {
        int bottom;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8 && m127662e(i11)) {
                m127660c(canvas, childAt.getTop() - ((LinearLayout.LayoutParams) childAt.getLayoutParams()).topMargin);
            }
        }
        if (m127662e(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            if (childAt2 == null) {
                bottom = (getHeight() - getPaddingBottom()) - this.f121305c;
            } else {
                bottom = childAt2.getBottom();
            }
            m127660c(canvas, bottom);
        }
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View child, int parentWidthMeasureSpec, int widthUsed, int parentHeightMeasureSpec, int heightUsed) {
        int iIndexOfChild = indexOfChild(child);
        int orientation = getOrientation();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) child.getLayoutParams();
        if (m127662e(iIndexOfChild)) {
            if (orientation == 1) {
                layoutParams.topMargin = this.f121305c;
            } else {
                layoutParams.leftMargin = this.f121304b;
            }
        }
        int childCount = getChildCount();
        if (iIndexOfChild == childCount - 1 && m127662e(childCount)) {
            if (orientation == 1) {
                layoutParams.bottomMargin = this.f121305c;
            } else {
                layoutParams.rightMargin = this.f121304b;
            }
        }
        super.measureChildWithMargins(child, parentWidthMeasureSpec, widthUsed, parentHeightMeasureSpec, heightUsed);
    }
}
