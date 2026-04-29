package com.zhy.view.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: f */
    public static final String f124544f = "FlowLayout";

    /* renamed from: g */
    public static final int f124545g = -1;

    /* renamed from: h */
    public static final int f124546h = 0;

    /* renamed from: i */
    public static final int f124547i = 1;

    /* renamed from: a */
    public List<List<View>> f124548a;

    /* renamed from: b */
    public List<Integer> f124549b;

    /* renamed from: c */
    public List<Integer> f124550c;

    /* renamed from: d */
    public int f124551d;

    /* renamed from: e */
    public List<View> f124552e;

    public FlowLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f124548a = new ArrayList();
        this.f124549b = new ArrayList();
        this.f124550c = new ArrayList();
        this.f124552e = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C32281R.styleable.TagFlowLayout);
        this.f124551d = typedArrayObtainStyledAttributes.getInt(C32281R.styleable.TagFlowLayout_tag_gravity, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        int paddingLeft;
        this.f124548a.clear();
        this.f124549b.clear();
        this.f124550c.clear();
        this.f124552e.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int iMax = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredWidth + i16 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin > (width - getPaddingLeft()) - getPaddingRight()) {
                    this.f124549b.add(Integer.valueOf(iMax));
                    this.f124548a.add(this.f124552e);
                    this.f124550c.add(Integer.valueOf(i16));
                    iMax = marginLayoutParams.topMargin + measuredHeight + marginLayoutParams.bottomMargin;
                    this.f124552e = new ArrayList();
                    i16 = 0;
                }
                i16 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                iMax = Math.max(iMax, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                this.f124552e.add(childAt);
            }
        }
        this.f124549b.add(Integer.valueOf(iMax));
        this.f124550c.add(Integer.valueOf(i16));
        this.f124548a.add(this.f124552e);
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = this.f124548a.size();
        for (int i18 = 0; i18 < size; i18++) {
            this.f124552e = this.f124548a.get(i18);
            int iIntValue = this.f124549b.get(i18).intValue();
            int iIntValue2 = this.f124550c.get(i18).intValue();
            int i19 = this.f124551d;
            if (i19 != -1) {
                if (i19 == 0) {
                    i15 = (width - iIntValue2) / 2;
                    paddingLeft = getPaddingLeft();
                } else if (i19 == 1) {
                    i15 = width - iIntValue2;
                    paddingLeft = getPaddingLeft();
                }
                paddingLeft2 = i15 + paddingLeft;
            } else {
                paddingLeft2 = getPaddingLeft();
            }
            for (int i21 = 0; i21 < this.f124552e.size(); i21++) {
                View view = this.f124552e.get(i21);
                if (view.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i22 = marginLayoutParams2.leftMargin + paddingLeft2;
                    int i23 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i22, i23, view.getMeasuredWidth() + i22, view.getMeasuredHeight() + i23);
                    paddingLeft2 += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
            }
            paddingTop += iIntValue;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int paddingRight;
        int i13;
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i12);
        int childCount = getChildCount();
        int i14 = 0;
        int iMax = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                if (i14 == childCount - 1) {
                    iMax = Math.max(i15, iMax);
                    i17 += i16;
                }
                i13 = size;
            } else {
                measureChild(childAt, i11, i12);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                i13 = size;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i18 = i15 + measuredWidth;
                if (i18 > (i13 - getPaddingLeft()) - getPaddingRight()) {
                    iMax = Math.max(iMax, i15);
                    i17 += i16;
                } else {
                    measuredHeight = Math.max(i16, measuredHeight);
                    measuredWidth = i18;
                }
                if (i14 == childCount - 1) {
                    iMax = Math.max(measuredWidth, iMax);
                    i17 += measuredHeight;
                }
                i16 = measuredHeight;
                i15 = measuredWidth;
            }
            i14++;
            size = i13;
        }
        int i19 = size;
        if (mode == 1073741824) {
            paddingRight = i19;
        } else {
            paddingRight = getPaddingRight() + iMax + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = i17 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(paddingRight, size2);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context) {
        this(context, null);
    }
}
