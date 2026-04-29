package com.chaoxing.mobile.group.widget;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BadgeView extends TextView {

    /* renamed from: a */
    public boolean f56940a;

    public BadgeView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m61793a(int decrement) {
        m61795c(-decrement);
    }

    /* renamed from: g */
    public void m61799g(int dipRadius, int badgeColor) {
        float fM61794b = m61794b(dipRadius);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fM61794b, fM61794b, fM61794b, fM61794b, fM61794b, fM61794b, fM61794b, fM61794b}, null, null));
        shapeDrawable.getPaint().setColor(badgeColor);
        setBackgroundDrawable(shapeDrawable);
    }

    public BadgeView(Context context, AttributeSet attrs) {
        this(context, attrs, R.attr.textViewStyle);
    }

    /* renamed from: e */
    public boolean m61797e() {
        return this.f56940a;
    }

    public void setHideOnNull(boolean hideOnNull) {
        this.f56940a = hideOnNull;
        setText(getText());
    }

    public BadgeView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f56940a = false;
        m61796d();
    }

    /* renamed from: b */
    public final int m61794b(float dip) {
        return (int) ((dip * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: c */
    public void m61795c(int increment) {
        Integer badgeCount = getBadgeCount();
        if (badgeCount == null) {
            setBadgeCount(increment);
        } else {
            setBadgeCount(increment + badgeCount.intValue());
        }
    }

    /* renamed from: d */
    public final void m61796d() {
        FrameLayout.LayoutParams layoutParams;
        if (!(getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            if (m61798f()) {
                layoutParams = new FrameLayout.LayoutParams(m61794b(12.0f), m61794b(12.0f), 53);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2, 53);
            }
            setLayoutParams(layoutParams);
        }
        setTextColor(-1);
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(2, 11.0f);
        m61799g(12, Color.parseColor("#ff7e00"));
        setGravity(17);
    }

    /* renamed from: f */
    public final boolean m61798f() {
        if (!m61797e()) {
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
    public void m61800h(int leftDipMargin, int topDipMargin, int rightDipMargin, int bottomDipMargin) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = m61794b(leftDipMargin);
        layoutParams.topMargin = m61794b(topDipMargin);
        layoutParams.rightMargin = m61794b(rightDipMargin);
        layoutParams.bottomMargin = m61794b(bottomDipMargin);
        setLayoutParams(layoutParams);
    }

    /* renamed from: i */
    public void m61801i(TabWidget target, int tabIndex) {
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
        m61800h(dipMargin, dipMargin, dipMargin, dipMargin);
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
        if ((TextUtils.isEmpty(text) || text.toString().equalsIgnoreCase("0")) && m61797e()) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        super.setText(text, type);
    }
}
