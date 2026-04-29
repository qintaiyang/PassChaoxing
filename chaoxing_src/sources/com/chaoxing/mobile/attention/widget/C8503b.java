package com.chaoxing.mobile.attention.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.attention.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8503b extends LinearLayout {

    /* renamed from: f */
    public static final int[] f27815f = {R.attr.divider, R.attr.showDividers, R.attr.dividerPadding};

    /* renamed from: g */
    public static final int f27816g = 0;

    /* renamed from: h */
    public static final int f27817h = 1;

    /* renamed from: i */
    public static final int f27818i = 2;

    /* renamed from: a */
    public Drawable f27819a;

    /* renamed from: b */
    public int f27820b;

    /* renamed from: c */
    public int f27821c;

    /* renamed from: d */
    public int f27822d;

    /* renamed from: e */
    public int f27823e;

    /* renamed from: e */
    public final boolean m32214e(int childIndex) {
        if (childIndex != 0 && childIndex != getChildCount() && (this.f27822d & 2) != 0) {
            for (int i11 = childIndex - 1; i11 >= 0; i11--) {
                if (getChildAt(i11).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m32212c(Canvas canvas, int top2) {
        this.f27819a.setBounds(getPaddingLeft() + this.f27823e, top2, (getWidth() - getPaddingRight()) - this.f27823e, this.f27821c + top2);
        this.f27819a.draw(canvas);
    }

    /* renamed from: d */
    public final void m32213d(Canvas canvas, int left) {
        this.f27819a.setBounds(left, getPaddingTop() + this.f27823e, this.f27820b + left, (getHeight() - getPaddingBottom()) - this.f27823e);
        this.f27819a.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f27819a != null) {
            if (getOrientation() == 1) {
                m32211b(canvas);
            } else {
                m32210a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout
    public void setDividerDrawable(Drawable divider) {
        if (divider == this.f27819a) {
            return;
        }
        this.f27819a = divider;
        if (divider != null) {
            this.f27820b = divider.getIntrinsicWidth();
            this.f27821c = divider.getIntrinsicHeight();
        } else {
            this.f27820b = 0;
            this.f27821c = 0;
        }
        setWillNotDraw(divider == null);
        requestLayout();
    }

    public C8503b(Context context, int themeAttr) {
        super(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, f27815f, themeAttr, 0);
        setDividerDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
        this.f27823e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f27822d = typedArrayObtainStyledAttributes.getInteger(1, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final void m32210a(Canvas canvas) {
        int right;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8 && m32214e(i11)) {
                m32213d(canvas, childAt.getLeft() - ((LinearLayout.LayoutParams) childAt.getLayoutParams()).leftMargin);
            }
        }
        if (m32214e(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            if (childAt2 == null) {
                right = (getWidth() - getPaddingRight()) - this.f27820b;
            } else {
                right = childAt2.getRight();
            }
            m32213d(canvas, right);
        }
    }

    /* renamed from: b */
    public final void m32211b(Canvas canvas) {
        int bottom;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8 && m32214e(i11)) {
                m32212c(canvas, childAt.getTop() - ((LinearLayout.LayoutParams) childAt.getLayoutParams()).topMargin);
            }
        }
        if (m32214e(childCount)) {
            View childAt2 = getChildAt(childCount - 1);
            if (childAt2 == null) {
                bottom = (getHeight() - getPaddingBottom()) - this.f27821c;
            } else {
                bottom = childAt2.getBottom();
            }
            m32212c(canvas, bottom);
        }
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View child, int parentWidthMeasureSpec, int widthUsed, int parentHeightMeasureSpec, int heightUsed) {
        int iIndexOfChild = indexOfChild(child);
        int orientation = getOrientation();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) child.getLayoutParams();
        if (m32214e(iIndexOfChild)) {
            if (orientation == 1) {
                layoutParams.topMargin = this.f27821c;
            } else {
                layoutParams.leftMargin = this.f27820b;
            }
        }
        int childCount = getChildCount();
        if (iIndexOfChild == childCount - 1 && m32214e(childCount)) {
            if (orientation == 1) {
                layoutParams.bottomMargin = this.f27821c;
            } else {
                layoutParams.rightMargin = this.f27820b;
            }
        }
        super.measureChildWithMargins(child, parentWidthMeasureSpec, widthUsed, parentHeightMeasureSpec, heightUsed);
    }
}
