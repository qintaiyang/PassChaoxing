package com.chaoxing.mobile.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PagerIndicators extends LinearLayout {

    /* renamed from: a */
    public int f86378a;

    /* renamed from: b */
    public int f86379b;

    /* renamed from: c */
    public int f86380c;

    /* renamed from: d */
    public int f86381d;

    /* renamed from: e */
    public int f86382e;

    /* renamed from: f */
    public int f86383f;

    /* renamed from: g */
    public int f86384g;

    /* renamed from: h */
    public int f86385h;

    /* renamed from: i */
    public int f86386i;

    /* renamed from: j */
    public int f86387j;

    /* renamed from: k */
    public int f86388k;

    /* renamed from: l */
    public int f86389l;

    /* renamed from: m */
    public int f86390m;

    /* renamed from: n */
    public int f86391n;

    /* renamed from: o */
    public int f86392o;

    /* renamed from: p */
    public int f86393p;

    /* renamed from: q */
    public boolean f86394q;

    /* renamed from: r */
    public Stack<View> f86395r;

    /* renamed from: s */
    public Context f86396s;

    /* renamed from: t */
    public InterfaceC23390a f86397t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.PagerIndicators$a */
    public interface InterfaceC23390a {
        /* renamed from: a */
        void m93795a(int page);

        /* renamed from: b */
        void m93796b(int page);

        /* renamed from: c */
        int m93797c();
    }

    public PagerIndicators(Context context) {
        super(context);
        this.f86378a = 20;
        this.f86379b = 20;
        this.f86380c = 4;
        this.f86381d = 10;
        this.f86382e = 3;
        this.f86388k = 8;
        this.f86389l = 0;
        this.f86392o = 0;
        this.f86393p = 0;
        this.f86394q = false;
        this.f86396s = context;
        m93794f();
    }

    private Drawable getDrawable() {
        float fM23592a = C6514d.m23592a(this.f86396s, this.f86378a / 2);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fM23592a, fM23592a, fM23592a, fM23592a, fM23592a, fM23592a, fM23592a, fM23592a}, null, null));
        shapeDrawable.getPaint().setAntiAlias(true);
        shapeDrawable.getPaint().setColor(this.f86390m);
        int i11 = this.f86378a;
        shapeDrawable.setBounds(10, 10, i11 + 10, i11 + 10);
        return shapeDrawable;
    }

    private int getPagesPerIndicator() {
        int iM93797c = this.f86397t.m93797c();
        if (getChildCount() == 0 || iM93797c == 0) {
            return 0;
        }
        int childCount = iM93797c / getChildCount();
        if (childCount == 0) {
            return 1;
        }
        return childCount;
    }

    /* renamed from: a */
    public final void m93789a(int pageNo) {
        Button button = this.f86395r.empty() ? new Button(getContext()) : (Button) this.f86395r.pop();
        button.setTextSize(12.0f);
        button.setVisibility(0);
        button.setTextColor(getResources().getColor(R.color.white));
        button.setGravity(17);
        button.setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i11 = this.f86387j;
        layoutParams.leftMargin = i11;
        layoutParams.rightMargin = i11;
        if (pageNo == this.f86389l) {
            layoutParams.width = this.f86383f;
            layoutParams.height = this.f86384g;
            button.setText(String.valueOf(pageNo + 1));
            button.setBackgroundDrawable(getDrawable());
            this.f86392o = this.f86389l;
        } else {
            layoutParams.width = this.f86385h;
            layoutParams.height = this.f86386i;
            button.setText("");
            button.setBackgroundColor(this.f86391n);
        }
        button.setClickable(false);
        button.setFocusable(false);
        addView(button, layoutParams);
        if (getChildCount() > 0) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m93790b(int page) {
        int iM93797c = this.f86397t.m93797c();
        if (this.f86389l >= iM93797c) {
            this.f86389l = iM93797c - 1;
        }
        if (page < this.f86388k) {
            m93789a(page);
        } else {
            setSelectedIndicator(this.f86389l);
        }
    }

    public int getMaxIndicatorNum() {
        return this.f86388k;
    }

    public int getNormalColor() {
        return this.f86391n;
    }

    public int getNormalIndicatorHeightInDp() {
        return this.f86381d;
    }

    public int getNormalIndicatorWidthInDp() {
        return this.f86380c;
    }

    public int getNowPage() {
        return this.f86389l;
    }

    public InterfaceC23390a getPagerIndicatorsListener() {
        return this.f86397t;
    }

    public int getSelectedColor() {
        return this.f86390m;
    }

    public int getSelectedIndicatorHeightInDp() {
        return this.f86379b;
    }

    public int getSelectedIndicatorWidthInDp() {
        return this.f86378a;
    }

    public void setMaxIndicatorNum(int maxIndicatorNum) {
        this.f86388k = maxIndicatorNum;
    }

    public void setNormalColor(int normalColor) {
        this.f86391n = normalColor;
    }

    public void setNormalIndicatorHeightInDp(int normalIndicatorHeightInDp) {
        this.f86381d = normalIndicatorHeightInDp;
    }

    public void setNormalIndicatorWidthInDp(int normalIndicatorWidthInDp) {
        this.f86380c = normalIndicatorWidthInDp;
    }

    public void setNowPage(int nowPage) {
        this.f86389l = nowPage;
    }

    public void setPagerIndicatorsListener(InterfaceC23390a pagerIndicatorsListener) {
        this.f86397t = pagerIndicatorsListener;
    }

    public void setSelectedColor(int selectedColor) {
        this.f86390m = selectedColor;
    }

    public void setSelectedIndicatorHeightInDp(int selectedIndicatorHeightInDp) {
        this.f86379b = selectedIndicatorHeightInDp;
    }

    public void setSelectedIndicatorWidthInDp(int selectedIndicatorWidthInDp) {
        this.f86378a = selectedIndicatorWidthInDp;
    }

    /* renamed from: c */
    public final int m93791c(int page) {
        int pagesPerIndicator = getPagesPerIndicator();
        if (pagesPerIndicator == 0) {
            return -1;
        }
        return page / pagesPerIndicator;
    }

    /* renamed from: d */
    public void m93792d() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            this.f86395r.push(getChildAt(i11));
        }
        removeAllViews();
    }

    /* renamed from: e */
    public final int m93793e(float x11) {
        int pagesPerIndicator = getPagesPerIndicator();
        if (pagesPerIndicator == 0) {
            return 0;
        }
        int i11 = this.f86385h + (this.f86387j << 1);
        int i12 = this.f86392o;
        if (x11 < i12 * i11) {
            i12 = (int) (x11 / i11);
        } else {
            int i13 = this.f86383f;
            if (x11 > (i12 * i11) + i13) {
                i12 += (int) (((x11 - (i12 * i11)) - i13) / i11);
            }
        }
        return i12 * pagesPerIndicator;
    }

    /* renamed from: f */
    public final void m93794f() {
        this.f86383f = (int) C6514d.m23592a(getContext(), this.f86378a);
        this.f86384g = (int) C6514d.m23592a(getContext(), this.f86379b);
        this.f86385h = (int) C6514d.m23592a(getContext(), this.f86380c);
        this.f86386i = (int) C6514d.m23592a(getContext(), this.f86381d);
        this.f86387j = (int) C6514d.m23592a(getContext(), this.f86382e);
        this.f86390m = getResources().getColor(C8207R.color.light_blue);
        this.f86391n = getResources().getColor(C8207R.color.light_gray);
        this.f86395r = new Stack<>();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        float y11;
        InterfaceC23390a interfaceC23390a;
        InterfaceC23390a interfaceC23390a2;
        if (getOrientation() == 0) {
            y11 = event.getX();
        } else {
            y11 = event.getY();
        }
        int iM93793e = m93793e(y11);
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (interfaceC23390a2 = this.f86397t) != null && iM93793e >= 0 && iM93793e < interfaceC23390a2.m93797c() && this.f86394q && iM93793e != this.f86393p) {
                    this.f86393p = iM93793e;
                    this.f86397t.m93795a(iM93793e);
                }
            } else if (this.f86394q && (interfaceC23390a = this.f86397t) != null) {
                interfaceC23390a.m93796b(this.f86393p);
                this.f86394q = false;
            }
        } else if (this.f86392o == m93791c(iM93793e)) {
            this.f86394q = true;
            this.f86393p = iM93793e;
        }
        return true;
    }

    public void setSelectedIndicator(int page) {
        int iM93791c = m93791c(page);
        if (iM93791c >= 0) {
            this.f86389l = page;
            this.f86392o = iM93791c;
            if (iM93791c > getChildCount() - 1) {
                this.f86392o = getChildCount() - 1;
            }
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i11).getLayoutParams();
                if (i11 == this.f86392o) {
                    layoutParams.width = this.f86383f;
                    layoutParams.height = this.f86384g;
                    getChildAt(i11).setLayoutParams(layoutParams);
                    getChildAt(i11).setBackgroundDrawable(getDrawable());
                    ((Button) getChildAt(i11)).setText(String.valueOf(page + 1));
                } else {
                    layoutParams.width = this.f86385h;
                    layoutParams.height = this.f86386i;
                    getChildAt(i11).setLayoutParams(layoutParams);
                    ((Button) getChildAt(i11)).setText("");
                    getChildAt(i11).setBackgroundColor(this.f86391n);
                }
            }
        }
    }

    public PagerIndicators(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86378a = 20;
        this.f86379b = 20;
        this.f86380c = 4;
        this.f86381d = 10;
        this.f86382e = 3;
        this.f86388k = 8;
        this.f86389l = 0;
        this.f86392o = 0;
        this.f86393p = 0;
        this.f86394q = false;
        this.f86396s = context;
        m93794f();
    }
}
