package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.chaoxing.android.util.C6514d;
import i80.InterfaceC33878b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainChannelTitleView extends FrameLayout implements InterfaceC33878b {

    /* renamed from: a */
    public int f83336a;

    /* renamed from: b */
    public int f83337b;

    /* renamed from: c */
    public TextView f83338c;

    /* renamed from: e */
    private void m90275e() {
        TextView textView = new TextView(getContext());
        this.f83338c = textView;
        textView.setTextSize(1, 13.0f);
        this.f83338c.setGravity(17);
        int iM23592a = (int) C6514d.m23592a(getContext(), 8.0f);
        int iM23592a2 = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f83338c.setPadding(iM23592a, iM23592a2, iM23592a, iM23592a2);
        this.f83338c.setSingleLine();
        this.f83338c.setEllipsize(TextUtils.TruncateAt.END);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.f83338c, layoutParams);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: b */
    public void mo79948b(int index, int totalCount) {
        this.f83338c.setSelected(false);
        this.f83338c.setTextColor(this.f83337b);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: c */
    public void mo79949c(int index, int totalCount) {
        this.f83338c.setSelected(true);
        this.f83338c.setTextColor(this.f83336a);
    }

    public void setNormalColor(int normalColor) {
        this.f83337b = normalColor;
    }

    public void setSelectedColor(int selectedColor) {
        this.f83336a = selectedColor;
    }

    public void setTitle(String title) {
        this.f83338c.setText(title);
    }

    public void setTitleBackground(@DrawableRes int resId) {
        this.f83338c.setBackgroundResource(resId);
    }

    public MainChannelTitleView(Context context) {
        super(context);
        int iM23592a = (int) C6514d.m23592a(getContext(), 5.0f);
        setPadding(iM23592a, 0, iM23592a, 0);
        m90275e();
    }

    @Override // i80.InterfaceC33878b
    public int getContentBottom() {
        return getBottom();
    }

    @Override // i80.InterfaceC33878b
    public int getContentLeft() {
        return getLeft();
    }

    @Override // i80.InterfaceC33878b
    public int getContentRight() {
        return getRight();
    }

    @Override // i80.InterfaceC33878b
    public int getContentTop() {
        return getTop();
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: a */
    public void mo27499a(int index, int totalCount, float enterPercent, boolean leftToRight) {
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: d */
    public void mo27500d(int index, int totalCount, float leavePercent, boolean leftToRight) {
    }
}
