package com.chaoxing.mobile.study.home.mainpage.view.banner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BannerIndicators extends LinearLayout {

    /* renamed from: a */
    public String f82287a;

    /* renamed from: b */
    public String f82288b;

    /* renamed from: c */
    public float f82289c;

    /* renamed from: d */
    public float f82290d;

    /* renamed from: e */
    public float f82291e;

    /* renamed from: f */
    public float f82292f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.BannerIndicators$a */
    public class C22320a extends View {

        /* renamed from: a */
        public Paint f82293a;

        /* renamed from: b */
        public RectF f82294b;

        public C22320a(Context context) {
            super(context);
            Paint paint = new Paint();
            this.f82293a = paint;
            paint.setAntiAlias(true);
            this.f82293a.setStyle(Paint.Style.FILL);
            this.f82294b = new RectF();
        }

        /* renamed from: a */
        public final int m88896a() {
            if (isSelected()) {
                return Color.parseColor(BannerIndicators.this.f82288b);
            }
            return Color.parseColor(BannerIndicators.this.f82287a);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            this.f82293a.setColor(m88896a());
            canvas.save();
            this.f82294b.set(0.0f, 0.0f, getMeasuredWidth(), BannerIndicators.this.getMeasuredHeight());
            canvas.drawRoundRect(this.f82294b, (getMeasuredHeight() * 1.0f) / 2.0f, (getMeasuredHeight() * 1.0f) / 2.0f, this.f82293a);
            canvas.restore();
        }
    }

    public BannerIndicators(Context context) {
        this(context, null);
    }

    public void setIndicatorCount(int count) {
        if (count <= 1) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        removeAllViews();
        int i11 = 0;
        while (i11 < count) {
            View c22320a = new C22320a(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.width = (int) C6514d.m23592a(getContext(), i11 == 0 ? this.f82289c : this.f82290d);
            layoutParams.height = (int) C6514d.m23592a(getContext(), this.f82291e);
            layoutParams.leftMargin = (int) C6514d.m23592a(getContext(), this.f82292f);
            c22320a.setLayoutParams(layoutParams);
            c22320a.setSelected(i11 == 0);
            addView(c22320a);
            i11++;
        }
    }

    public void setSelectIndicator(int index) {
        int i11 = 0;
        while (i11 < getChildCount()) {
            View childAt = getChildAt(i11);
            if (childAt.isSelected() && index != i11) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.width = (int) C6514d.m23592a(getContext(), this.f82290d);
                childAt.setLayoutParams(layoutParams);
            }
            if (!childAt.isSelected() && index == i11) {
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                layoutParams2.width = (int) C6514d.m23592a(getContext(), this.f82289c);
                childAt.setLayoutParams(layoutParams2);
            }
            getChildAt(i11).setSelected(index == i11);
            i11++;
        }
        requestLayout();
    }

    public BannerIndicators(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setIndicatorHeight(float height) {
        this.f82291e = height;
    }

    public void setIndicatorMargin(float margin) {
        this.f82292f = margin;
    }

    public void setIndicatorSelectedWidth(float width) {
        this.f82289c = width;
    }

    public void setIndicatorWidth(float width) {
        this.f82290d = width;
    }

    public void setNormalColor(String color) {
        this.f82287a = color;
    }

    public void setSelectedColor(String color) {
        this.f82288b = color;
    }

    public BannerIndicators(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82287a = "#FFFFFF";
        this.f82288b = "#3D97D6";
        this.f82289c = 8.0f;
        this.f82290d = 5.0f;
        this.f82291e = 5.0f;
        this.f82292f = 10.0f;
        setOrientation(0);
    }

    /* renamed from: c */
    public boolean m88895c() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }
}
