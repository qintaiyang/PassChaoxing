package com.chaoxing.mobile.study.home.micro;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import i80.InterfaceC33878b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroAppCenterTitleView extends FrameLayout implements InterfaceC33878b {

    /* renamed from: a */
    public int f83437a;

    /* renamed from: b */
    public int f83438b;

    /* renamed from: c */
    public TextView f83439c;

    /* renamed from: e */
    private void m90343e() {
        TextView textView = new TextView(getContext());
        this.f83439c = textView;
        textView.setTextSize(1, 15.0f);
        this.f83439c.setGravity(17);
        int iM23592a = (int) C6514d.m23592a(getContext(), 8.0f);
        int iM23592a2 = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f83439c.setPadding(iM23592a, iM23592a2, iM23592a, iM23592a2);
        this.f83439c.setSingleLine();
        this.f83439c.setEllipsize(TextUtils.TruncateAt.END);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.f83439c, layoutParams);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: b */
    public void mo79948b(int index, int totalCount) {
        this.f83439c.setSelected(false);
        this.f83439c.setTextColor(this.f83438b);
        this.f83439c.setTextSize(1, 15.0f);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: c */
    public void mo79949c(int index, int totalCount) {
        this.f83439c.setSelected(true);
        this.f83439c.setTextColor(this.f83437a);
        this.f83439c.setTextSize(1, 17.0f);
    }

    public void setNormalColor(int normalColor) {
        this.f83438b = normalColor;
    }

    public void setSelectedColor(int selectedColor) {
        this.f83437a = selectedColor;
    }

    public void setTitle(String title) {
        this.f83439c.setText(title);
    }

    public MicroAppCenterTitleView(Context context) {
        super(context);
        int iM23592a = (int) C6514d.m23592a(getContext(), 5.0f);
        setPadding(iM23592a, 0, iM23592a, 0);
        m90343e();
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
