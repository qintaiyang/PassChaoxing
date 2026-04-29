package com.chaoxing.mobile.note.widget;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TabWidget;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BadgeView extends TextView {

    /* renamed from: a */
    public boolean f68247a;

    /* renamed from: b */
    public boolean f68248b;

    public BadgeView(Context context, boolean mIsInMain) {
        this(context, (AttributeSet) null);
        this.f68248b = mIsInMain;
    }

    /* renamed from: a */
    public void m74022a(int decrement) {
        m74024c(-decrement);
    }

    /* renamed from: g */
    public void m74028g(int dipRadius, int badgeColor) {
        float fM74023b = m74023b(dipRadius);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fM74023b, fM74023b, fM74023b, fM74023b, fM74023b, fM74023b, fM74023b, fM74023b}, null, null));
        shapeDrawable.getPaint().setColor(badgeColor);
        setBackgroundDrawable(shapeDrawable);
    }

    /* renamed from: e */
    public boolean m74026e() {
        return this.f68247a;
    }

    public void setHideOnNull(boolean hideOnNull) {
        this.f68247a = hideOnNull;
        setText(getText());
    }

    public void setmIsInMain(boolean mIsInMain) {
        this.f68248b = mIsInMain;
    }

    public BadgeView(Context context, AttributeSet attrs) {
        this(context, attrs, R.attr.textViewStyle);
    }

    /* renamed from: b */
    public final int m74023b(float dip) {
        return (int) ((dip * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: c */
    public void m74024c(int increment) {
        Integer badgeCount = getBadgeCount();
        if (badgeCount == null) {
            setBadgeCount(increment);
        } else {
            setBadgeCount(increment + badgeCount.intValue());
        }
    }

    /* renamed from: d */
    public final void m74025d() {
        FrameLayout.LayoutParams layoutParams;
        if (!(getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            if (m74027f()) {
                if (this.f68248b) {
                    layoutParams = new FrameLayout.LayoutParams(m74023b(12.0f), m74023b(12.0f), 49);
                } else {
                    layoutParams = new FrameLayout.LayoutParams(m74023b(12.0f), m74023b(12.0f), 53);
                }
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2, 53);
            }
            setLayoutParams(layoutParams);
        }
        setTextColor(-1);
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(2, 11.0f);
        m74028g(12, Color.parseColor("#ff0000"));
        setGravity(17);
    }

    /* renamed from: f */
    public final boolean m74027f() {
        if (!m74026e()) {
            if (TextUtils.isEmpty(getText()) || getText().toString().equalsIgnoreCase("0")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Integer getBadgeCount() {
        if (getText() == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(getText().toString()));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public int getBadgeGravity() {
        return ((FrameLayout.LayoutParams) getLayoutParams()).gravity;
    }

    public int[] getBadgeMargin() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        return new int[]{layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin};
    }

    /* renamed from: h */
    public void m74029h(int leftDipMargin, int topDipMargin, int rightDipMargin, int bottomDipMargin) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = m74023b(leftDipMargin);
        layoutParams.topMargin = m74023b(topDipMargin);
        layoutParams.rightMargin = m74023b(rightDipMargin);
        layoutParams.bottomMargin = m74023b(bottomDipMargin);
        setLayoutParams(layoutParams);
    }

    /* renamed from: i */
    public void m74030i(TabWidget target, int tabIndex) {
        setTargetView(target.getChildTabViewAt(tabIndex));
    }

    public void setBadgeCount(int count) {
        setText(String.valueOf(count));
    }

    public void setBadgeGravity(int gravity) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.gravity = gravity;
        setLayoutParams(layoutParams);
    }

    public void setBadgeMargin(int dipMargin) {
        m74029h(dipMargin, dipMargin, dipMargin, dipMargin);
    }

    public void setTargetView(View target) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (target != null) {
            if (target.getParent() instanceof FrameLayout) {
                ((FrameLayout) target.getParent()).addView(this);
                return;
            }
            if (target.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) target.getParent();
                int iIndexOfChild = viewGroup.indexOfChild(target);
                viewGroup.removeView(target);
                FrameLayout frameLayout = new FrameLayout(getContext());
                ViewGroup.LayoutParams layoutParams = target.getLayoutParams();
                frameLayout.setLayoutParams(layoutParams);
                target.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                viewGroup.addView(frameLayout, iIndexOfChild, layoutParams);
                frameLayout.addView(target);
                frameLayout.addView(this);
                return;
            }
            if (target.getParent() == null) {
                C6335d.m22919d().mo22907e(getClass().getSimpleName(), "ParentView is needed");
            }
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        if ((TextUtils.isEmpty(text) || text.toString().equalsIgnoreCase("0")) && m74026e()) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        super.setText(text, type);
    }

    public BadgeView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f68247a = false;
        this.f68248b = false;
        m74025d();
    }
}
