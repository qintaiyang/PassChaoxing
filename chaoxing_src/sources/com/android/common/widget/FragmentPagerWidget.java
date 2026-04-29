package com.android.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FragmentPagerWidget extends LinearLayout implements View.OnFocusChangeListener {
    private FragmentPagerHost host;
    protected int mSelectedPager;
    private OnPagerSelectionChanged mSelectionChangedListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnPagerSelectionChanged {
        void onPagerSelectionChanged(int tabIndex, boolean clicked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class PagerClickListener implements View.OnClickListener {
        private final int mPagerIndex;

        private PagerClickListener(int tabIndex) {
            this.mPagerIndex = tabIndex;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FragmentPagerWidget.this.mSelectionChangedListener.onPagerSelectionChanged(this.mPagerIndex, true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public FragmentPagerWidget(Context context) {
        this(context, null);
    }

    public void initPagerWidget() {
        setOrientation(0);
        setFocusable(true);
        setOnFocusChangeListener(this);
    }

    public FragmentPagerWidget(Context context, AttributeSet attrs) {
        this(context, attrs, -1);
    }

    public void focusCurrentPager(int index) {
        int i11 = this.mSelectedPager;
        setCurrentPager(index);
        if (i11 != index) {
            getChildPagerViewAt(index).requestFocus();
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int childCount, int i11) {
        return i11 == childCount + (-1) ? this.mSelectedPager : i11 >= this.mSelectedPager ? i11 + 1 : i11;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View v11, boolean hasFocus) {
        if (v11 == this && hasFocus && getPagerCount() > 0) {
            getChildPagerViewAt(this.mSelectedPager).requestFocus();
            return;
        }
        if (hasFocus) {
            int pagerCount = getPagerCount();
            for (int i11 = 0; i11 < pagerCount; i11++) {
                if (getChildPagerViewAt(i11) == v11) {
                    setCurrentPager(i11);
                    this.mSelectionChangedListener.onPagerSelectionChanged(i11, false);
                    return;
                }
            }
        }
    }

    public void setCurrentPager(int index) {
        if (index < 0 || index >= getPagerCount()) {
            return;
        }
        getChildPagerViewAt(this.mSelectedPager).setSelected(false);
        this.mSelectedPager = index;
        getChildPagerViewAt(index).setSelected(true);
    }

    public void setHost(FragmentPagerHost fragmentPagerHost) {
        this.host = fragmentPagerHost;
    }

    public void setPagerSelectionListener(OnPagerSelectionChanged listener) {
        this.mSelectionChangedListener = listener;
    }

    public FragmentPagerWidget(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs);
        this.mSelectedPager = 0;
        initPagerWidget();
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        if (child.getLayoutParams() == null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
            layoutParams.setMargins(0, 0, 0, 0);
            child.setLayoutParams(layoutParams);
        }
        child.setFocusable(true);
        child.setClickable(true);
        super.addView(child);
        child.setOnClickListener(new PagerClickListener(getPagerCount() - 1));
        child.setOnFocusChangeListener(this);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void childDrawableStateChanged(View child) {
        if (getPagerCount() > 0 && child == getChildPagerViewAt(this.mSelectedPager)) {
            invalidate();
        }
        super.childDrawableStateChanged(child);
    }

    public View getChildPagerViewAt(int index) {
        return getChildAt(index);
    }

    public int getPagerCount() {
        return getChildCount();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        FragmentPagerHost fragmentPagerHost;
        super.onLayout(changed, l11, t11, r11, b11);
        if (changed && (fragmentPagerHost = this.host) != null) {
            fragmentPagerHost.initCursorOffset();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        this.mSelectedPager = 0;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        int pagerCount = getPagerCount();
        for (int i11 = 0; i11 < pagerCount; i11++) {
            getChildPagerViewAt(i11).setEnabled(enabled);
        }
    }
}
