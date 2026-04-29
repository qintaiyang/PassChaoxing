package com.chaoxing.fanya.aphone.view.tablayout;

import android.content.Context;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScaleTransitionPagerTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: c */
    public float f23563c;

    public float getMinScale() {
        return this.f23563c;
    }

    public void setMinScale(float minScale) {
        this.f23563c = minScale;
    }

    public ScaleTransitionPagerTitleView(Context context) {
        super(context);
        this.f23563c = 0.94f;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, i80.InterfaceC33880d
    /* renamed from: a */
    public void mo27499a(int index, int totalCount, float enterPercent, boolean leftToRight) {
        super.mo27499a(index, totalCount, enterPercent, leftToRight);
        float f11 = this.f23563c;
        setScaleX(f11 + ((1.0f - f11) * enterPercent));
        float f12 = this.f23563c;
        setScaleY(f12 + ((1.0f - f12) * enterPercent));
        getPaint().setFakeBoldText(true);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, i80.InterfaceC33880d
    /* renamed from: d */
    public void mo27500d(int index, int totalCount, float leavePercent, boolean leftToRight) {
        super.mo27500d(index, totalCount, leavePercent, leftToRight);
        setScaleX(((this.f23563c - 1.0f) * leavePercent) + 1.0f);
        setScaleY(((this.f23563c - 1.0f) * leavePercent) + 1.0f);
        getPaint().setFakeBoldText(false);
    }
}
