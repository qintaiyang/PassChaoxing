package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.android.util.C6514d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WordWrapView2 extends ViewGroup {

    /* renamed from: g */
    public static final int f86493g = 0;

    /* renamed from: h */
    public static final int f86494h = 1;

    /* renamed from: a */
    public int f86495a;

    /* renamed from: b */
    public int f86496b;

    /* renamed from: c */
    public int f86497c;

    /* renamed from: d */
    public int f86498d;

    /* renamed from: e */
    public int f86499e;

    /* renamed from: f */
    public List<Integer> f86500f;

    public WordWrapView2(Context context) {
        this(context, null);
    }

    public WordWrapView2(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86495a = 10;
        this.f86496b = 5;
        this.f86497c = 15;
        this.f86498d = 10;
        this.f86499e = 0;
        this.f86500f = new ArrayList();
        this.f86495a = (int) C6514d.m23592a(context, 10.0f);
        this.f86496b = (int) C6514d.m23592a(context, 5.0f);
        this.f86497c = (int) C6514d.m23592a(context, 10.0f);
        this.f86498d = (int) C6514d.m23592a(context, 10.0f);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.f86500f.clear();
        int i11 = this.f86497c;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int childCount = getChildCount();
        int iIntValue = 0;
        if (this.f86499e == 0) {
            int i12 = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                int i14 = this.f86495a;
                int i15 = this.f86496b;
                childAt.setPadding(i14, i15, i14, i15);
                childAt.measure(0, 0);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                i11 += this.f86498d + measuredWidth;
                if (i11 > size) {
                    int i16 = measuredWidth + this.f86497c;
                    this.f86500f.add(Integer.valueOf(i12));
                    i11 = i16;
                    i12 = 0;
                }
                if (measuredHeight > i12) {
                    i12 = measuredHeight;
                }
            }
            this.f86500f.add(Integer.valueOf(i12));
        }
        Iterator<Integer> it = this.f86500f.iterator();
        while (it.hasNext()) {
            iIntValue = iIntValue + it.next().intValue() + this.f86498d;
        }
        setMeasuredDimension(size, iIntValue - this.f86498d);
    }

    public void setPaddingHor(int paddingHor) {
        this.f86495a = paddingHor;
    }

    public void setPaddingVertical(int paddingVertical) {
        this.f86496b = paddingVertical;
    }

    public void setTextMargin(int textMargin) {
        this.f86498d = textMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int childCount = getChildCount();
        int i11 = r11 - l11;
        if (this.f86499e == 0) {
            int i12 = this.f86497c;
            int i13 = 1;
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (i14 == 0) {
                    i12 += measuredWidth;
                } else {
                    i12 += this.f86498d + measuredWidth;
                }
                if (i12 > i11) {
                    i12 = this.f86497c + measuredWidth;
                    i13++;
                }
                int iIntValue = 0;
                for (int i15 = 0; i15 < i13; i15++) {
                    iIntValue += this.f86500f.get(i15).intValue();
                    if (i15 < i13 - 1) {
                        iIntValue += this.f86498d;
                    }
                }
                int iIntValue2 = (this.f86500f.get(i13 - 1).intValue() - measuredHeight) / 2;
                childAt.layout(i12 - measuredWidth, (iIntValue - measuredHeight) - iIntValue2, i12, iIntValue - iIntValue2);
            }
        }
    }
}
