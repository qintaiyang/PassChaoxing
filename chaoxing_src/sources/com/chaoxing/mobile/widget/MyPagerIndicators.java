package com.chaoxing.mobile.widget;

import android.content.Context;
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
public class MyPagerIndicators extends LinearLayout {

    /* renamed from: a */
    public int f86359a;

    /* renamed from: b */
    public int f86360b;

    /* renamed from: c */
    public int f86361c;

    /* renamed from: d */
    public int f86362d;

    /* renamed from: e */
    public int f86363e;

    /* renamed from: f */
    public int f86364f;

    /* renamed from: g */
    public int f86365g;

    /* renamed from: h */
    public int f86366h;

    /* renamed from: i */
    public int f86367i;

    /* renamed from: j */
    public int f86368j;

    /* renamed from: k */
    public boolean f86369k;

    /* renamed from: l */
    public Stack<View> f86370l;

    /* renamed from: m */
    public InterfaceC23389a f86371m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.MyPagerIndicators$a */
    public interface InterfaceC23389a {
        /* renamed from: a */
        void mo51907a(int page);

        /* renamed from: b */
        void mo51908b(int page);

        /* renamed from: c */
        int mo51909c();
    }

    public MyPagerIndicators(Context context) {
        super(context);
        this.f86359a = 3;
        this.f86363e = 8;
        this.f86364f = 0;
        this.f86367i = 0;
        this.f86368j = 0;
        this.f86369k = false;
        m93783f();
    }

    private int getPagesPerIndicator() {
        int iMo51909c = this.f86371m.mo51909c();
        if (getChildCount() == 0 || iMo51909c == 0) {
            return 0;
        }
        int childCount = iMo51909c / getChildCount();
        if (childCount == 0) {
            return 1;
        }
        return childCount;
    }

    /* renamed from: a */
    public final void m93778a(int pageNo) {
        Button button = this.f86370l.empty() ? new Button(getContext()) : (Button) this.f86370l.pop();
        button.setVisibility(0);
        button.setTextColor(getResources().getColor(C8207R.color.white));
        button.setGravity(17);
        button.setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i11 = this.f86362d;
        layoutParams.leftMargin = i11;
        layoutParams.rightMargin = i11;
        button.setText("");
        layoutParams.width = this.f86360b;
        layoutParams.height = this.f86361c;
        if (pageNo == this.f86364f) {
            button.setBackgroundColor(this.f86365g);
            this.f86367i = this.f86364f;
        } else {
            button.setBackgroundColor(this.f86366h);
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
    public void m93779b(int page) {
        int iMo51909c = this.f86371m.mo51909c();
        if (this.f86364f >= iMo51909c) {
            this.f86364f = iMo51909c - 1;
        }
        if (page < this.f86363e) {
            m93778a(page);
        } else {
            setSelectedIndicator(this.f86364f);
        }
    }

    /* renamed from: f */
    public final void m93783f() {
        this.f86360b = 12;
        this.f86361c = 12;
        this.f86362d = (int) C6514d.m23592a(getContext(), this.f86359a);
        this.f86365g = getResources().getColor(C8207R.color.normal_blue);
        this.f86366h = getResources().getColor(C8207R.color.normal_gray);
        this.f86370l = new Stack<>();
    }

    public int getMaxIndicatorNum() {
        return this.f86363e;
    }

    public int getNormalColor() {
        return this.f86366h;
    }

    public int getNowPage() {
        return this.f86364f;
    }

    public InterfaceC23389a getPagerIndicatorsListener() {
        return this.f86371m;
    }

    public int getSelectedColor() {
        return this.f86365g;
    }

    public void setMaxIndicatorNum(int maxIndicatorNum) {
        this.f86363e = maxIndicatorNum;
    }

    public void setNormalColor(int normalColor) {
        this.f86366h = normalColor;
    }

    public void setNowPage(int nowPage) {
        this.f86364f = nowPage;
    }

    public void setPagerIndicatorsListener(InterfaceC23389a pagerIndicatorsListener) {
        this.f86371m = pagerIndicatorsListener;
    }

    public void setSelectedColor(int selectedColor) {
        this.f86365g = selectedColor;
    }

    /* renamed from: c */
    public final int m93780c(int page) {
        int pagesPerIndicator = getPagesPerIndicator();
        if (pagesPerIndicator == 0) {
            return -1;
        }
        return page / pagesPerIndicator;
    }

    /* renamed from: d */
    public void m93781d() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            this.f86370l.push(getChildAt(i11));
        }
        removeAllViews();
    }

    /* renamed from: e */
    public final int m93782e(float x11) {
        int pagesPerIndicator = getPagesPerIndicator();
        if (pagesPerIndicator == 0) {
            return 0;
        }
        int i11 = this.f86360b;
        int i12 = (this.f86362d << 1) + i11;
        int i13 = this.f86367i;
        if (x11 < i13 * i12) {
            i13 = (int) (x11 / i12);
        } else if (x11 > (i13 * i12) + i11) {
            i13 += (int) (((x11 - (i13 * i12)) - i11) / i12);
        }
        return i13 * pagesPerIndicator;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        float y11;
        InterfaceC23389a interfaceC23389a;
        InterfaceC23389a interfaceC23389a2;
        if (getOrientation() == 0) {
            y11 = event.getX();
        } else {
            y11 = event.getY();
        }
        int iM93782e = m93782e(y11);
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (interfaceC23389a2 = this.f86371m) != null && iM93782e >= 0 && iM93782e < interfaceC23389a2.mo51909c() && this.f86369k && iM93782e != this.f86368j) {
                    this.f86368j = iM93782e;
                    this.f86371m.mo51907a(iM93782e);
                }
            } else if (this.f86369k && (interfaceC23389a = this.f86371m) != null) {
                interfaceC23389a.mo51908b(this.f86368j);
                this.f86369k = false;
            }
        } else if (this.f86367i == m93780c(iM93782e)) {
            this.f86369k = true;
            this.f86368j = iM93782e;
        }
        return true;
    }

    public void setSelectedIndicator(int page) {
        int iM93780c = m93780c(page);
        if (iM93780c >= 0) {
            this.f86364f = page;
            this.f86367i = iM93780c;
            if (iM93780c > getChildCount() - 1) {
                this.f86367i = getChildCount() - 1;
            }
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i11).getLayoutParams();
                layoutParams.width = this.f86360b;
                layoutParams.height = this.f86361c;
                ((Button) getChildAt(i11)).setText("");
                if (i11 == this.f86367i) {
                    getChildAt(i11).setLayoutParams(layoutParams);
                    getChildAt(i11).setBackgroundColor(this.f86365g);
                } else {
                    getChildAt(i11).setLayoutParams(layoutParams);
                    getChildAt(i11).setBackgroundColor(this.f86366h);
                }
            }
        }
    }

    public MyPagerIndicators(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86359a = 3;
        this.f86363e = 8;
        this.f86364f = 0;
        this.f86367i = 0;
        this.f86368j = 0;
        this.f86369k = false;
        m93783f();
    }
}
