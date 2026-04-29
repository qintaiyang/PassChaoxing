package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WordWrapView extends ViewGroup {

    /* renamed from: f */
    public static final int f86485f = 0;

    /* renamed from: g */
    public static final int f86486g = 1;

    /* renamed from: h */
    public static final int f86487h = 2;

    /* renamed from: a */
    public int f86488a;

    /* renamed from: b */
    public int f86489b;

    /* renamed from: c */
    public int f86490c;

    /* renamed from: d */
    public int f86491d;

    /* renamed from: e */
    public int f86492e;

    public WordWrapView(Context context) {
        this(context, null);
    }

    public WordWrapView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86488a = 10;
        this.f86489b = 5;
        this.f86490c = 15;
        this.f86491d = 10;
        this.f86492e = 0;
        this.f86488a = (int) C6514d.m23592a(context, 12.0f);
        this.f86489b = (int) C6514d.m23592a(context, 5.5f);
        this.f86490c = (int) C6514d.m23592a(context, 10.0f);
        this.f86491d = (int) C6514d.m23592a(context, 10.0f);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i11;
        int i12 = this.f86490c;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int childCount = getChildCount();
        int i13 = 0;
        if (this.f86492e == 0) {
            int i14 = 1;
            i11 = 0;
            int i15 = 0;
            while (i11 < childCount) {
                View childAt = getChildAt(i11);
                if (childAt != null) {
                    int i16 = this.f86488a;
                    int i17 = this.f86489b;
                    childAt.setPadding(i16, i17, i16, i17);
                    childAt.measure(0, 0);
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    int i18 = this.f86491d;
                    i12 += measuredWidth + i18;
                    if (i12 > size) {
                        i12 = this.f86490c + measuredWidth;
                        i14++;
                    }
                    if (i14 > 2) {
                        i13 = i15;
                        break;
                    }
                    i15 = i14 * (measuredHeight + i18);
                }
                i11++;
            }
            i13 = i15;
            i11 = -1;
        } else {
            i11 = -1;
        }
        if (i11 != -1) {
            removeViews(i11, getChildCount() - i11);
            requestLayout();
        }
        setMeasuredDimension(size, i13);
    }

    public void setPaddingHor(int paddingHor) {
        this.f86488a = paddingHor;
    }

    public void setPaddingVertical(int paddingVertical) {
        this.f86489b = paddingVertical;
    }

    public void setTextMargin(int textMargin) {
        this.f86491d = textMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int childCount = getChildCount();
        int i11 = r11 - l11;
        if (this.f86492e == 0) {
            int i12 = this.f86490c;
            int i13 = 1;
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (i14 == 0) {
                    i12 += measuredWidth;
                } else {
                    i12 += this.f86491d + measuredWidth;
                }
                if (i12 > i11) {
                    i12 = this.f86490c + measuredWidth;
                    i13++;
                }
                int i15 = (this.f86491d + measuredHeight) * i13;
                childAt.layout(i12 - measuredWidth, i15 - measuredHeight, i12, i15);
            }
        }
    }
}
