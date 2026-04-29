package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScalePagerTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: c */
    public float f82275c;

    public float getMinScale() {
        return this.f82275c;
    }

    public void setMinScale(float minScale) {
        this.f82275c = minScale;
    }

    public ScalePagerTitleView(Context context) {
        super(context);
        this.f82275c = 0.875f;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, i80.InterfaceC33880d
    /* renamed from: a */
    public void mo27499a(int index, int totalCount, float enterPercent, boolean leftToRight) {
        super.mo27499a(index, totalCount, enterPercent, leftToRight);
        float f11 = this.f82275c;
        setScaleX(f11 + ((1.0f - f11) * enterPercent));
        float f12 = this.f82275c;
        setScaleY(f12 + ((1.0f - f12) * enterPercent));
        getPaint().setFakeBoldText(true);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, i80.InterfaceC33880d
    /* renamed from: d */
    public void mo27500d(int index, int totalCount, float leavePercent, boolean leftToRight) {
        super.mo27500d(index, totalCount, leavePercent, leftToRight);
        setScaleX(((this.f82275c - 1.0f) * leavePercent) + 1.0f);
        setScaleY(((this.f82275c - 1.0f) * leavePercent) + 1.0f);
        getPaint().setFakeBoldText(false);
    }
}
