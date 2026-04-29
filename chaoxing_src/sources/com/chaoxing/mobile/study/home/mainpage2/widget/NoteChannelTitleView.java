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
public class NoteChannelTitleView extends FrameLayout implements InterfaceC33878b {

    /* renamed from: a */
    public int f83388a;

    /* renamed from: b */
    public int f83389b;

    /* renamed from: c */
    public TextView f83390c;

    /* renamed from: e */
    private void m90307e() {
        TextView textView = new TextView(getContext());
        this.f83390c = textView;
        textView.setTextSize(1, 13.0f);
        this.f83390c.setGravity(17);
        int iM23592a = (int) C6514d.m23592a(getContext(), 8.0f);
        int iM23592a2 = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f83390c.setPadding(iM23592a, iM23592a2, iM23592a, iM23592a2);
        this.f83390c.setSingleLine();
        this.f83390c.setEllipsize(TextUtils.TruncateAt.END);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.f83390c, layoutParams);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: b */
    public void mo79948b(int index, int totalCount) {
        this.f83390c.setSelected(false);
        this.f83390c.setTextColor(this.f83389b);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: c */
    public void mo79949c(int index, int totalCount) {
        this.f83390c.setSelected(true);
        this.f83390c.setTextColor(this.f83388a);
    }

    public void setNormalColor(int normalColor) {
        this.f83389b = normalColor;
    }

    public void setSelectedColor(int selectedColor) {
        this.f83388a = selectedColor;
    }

    public void setTitle(String title) {
        this.f83390c.setText(title);
    }

    public void setTitleBackground(@DrawableRes int resId) {
        this.f83390c.setBackgroundResource(resId);
    }

    public void setTitleColor(@DrawableRes int resId) {
        this.f83390c.setTextColor(resId);
    }

    public NoteChannelTitleView(Context context) {
        super(context);
        int iM23592a = (int) C6514d.m23592a(getContext(), 5.0f);
        setPadding(iM23592a, 0, iM23592a, 0);
        m90307e();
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
