package com.chaoxing.mobile.attachment.view.widget;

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
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttBadgeView extends AppCompatTextView {

    /* renamed from: a */
    public boolean f27638a;

    public AttBadgeView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public void m32091e(int i11) {
        m32093g(-i11);
    }

    /* renamed from: k */
    public void m32096k(int i11, int i12) {
        float fM32092f = m32092f(i11);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fM32092f, fM32092f, fM32092f, fM32092f, fM32092f, fM32092f, fM32092f, fM32092f}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        setBackgroundDrawable(shapeDrawable);
    }

    public AttBadgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* renamed from: i */
    public boolean m32094i() {
        return this.f27638a;
    }

    public void setHideOnNull(boolean z11) {
        this.f27638a = z11;
        setText(getText());
    }

    public AttBadgeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27638a = false;
        m32090h();
    }

    /* renamed from: h */
    private void m32090h() {
        FrameLayout.LayoutParams layoutParams;
        if (!(getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            if (m32095j()) {
                layoutParams = new FrameLayout.LayoutParams(m32092f(12.0f), m32092f(12.0f), 53);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2, 53);
            }
            setLayoutParams(layoutParams);
        }
        setTextColor(-1);
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(2, 11.0f);
        m32096k(12, Color.parseColor("#ff7e00"));
        setGravity(17);
    }

    /* renamed from: f */
    public final int m32092f(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public void m32093g(int i11) {
        Integer badgeCount = getBadgeCount();
        if (badgeCount == null) {
            setBadgeCount(i11);
        } else {
            setBadgeCount(i11 + badgeCount.intValue());
        }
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

    /* renamed from: j */
    public final boolean m32095j() {
        if (!m32094i()) {
            if (TextUtils.isEmpty(getText()) || getText().toString().equalsIgnoreCase("0")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: l */
    public void m32097l(int i11, int i12, int i13, int i14) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = m32092f(i11);
        layoutParams.topMargin = m32092f(i12);
        layoutParams.rightMargin = m32092f(i13);
        layoutParams.bottomMargin = m32092f(i14);
        setLayoutParams(layoutParams);
    }

    /* renamed from: m */
    public void m32098m(TabWidget tabWidget, int i11) {
        setTargetView(tabWidget.getChildTabViewAt(i11));
    }

    public void setBadgeCount(int i11) {
        setText(String.valueOf(i11));
    }

    public void setBadgeGravity(int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.gravity = i11;
        setLayoutParams(layoutParams);
    }

    public void setBadgeMargin(int i11) {
        m32097l(i11, i11, i11, i11);
    }

    public void setTargetView(View view) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (view != null) {
            if (view.getParent() instanceof FrameLayout) {
                ((FrameLayout) view.getParent()).addView(this);
                return;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                FrameLayout frameLayout = new FrameLayout(getContext());
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                frameLayout.setLayoutParams(layoutParams);
                view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                viewGroup.addView(frameLayout, iIndexOfChild, layoutParams);
                frameLayout.addView(view);
                frameLayout.addView(this);
                return;
            }
            if (view.getParent() == null) {
                C6335d.m22919d().mo22907e(getClass().getSimpleName(), "ParentView is needed");
            }
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if ((TextUtils.isEmpty(charSequence) || charSequence.toString().equalsIgnoreCase("0")) && m32094i()) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        super.setText(charSequence, bufferType);
    }
}
