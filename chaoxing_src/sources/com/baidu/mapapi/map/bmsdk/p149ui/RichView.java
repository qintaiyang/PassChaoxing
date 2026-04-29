package com.baidu.mapapi.map.bmsdk.p149ui;

import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p189ui.BmRichView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RichView {

    /* renamed from: a */
    private BmRichView f13314a = new BmRichView();

    /* renamed from: b */
    private BmBaseUI f13315b;

    public BmRichView getBmRichView() {
        return this.f13314a;
    }

    public BmBaseUI getView() {
        return this.f13315b;
    }

    public void setAnimation(BmAnimation bmAnimation) {
        this.f13314a.m16241a(bmAnimation);
    }

    public void setCollisionBehavior(int i11) {
        this.f13314a.m16239a(i11);
    }

    public void setCollisionPriority(short s11) {
        this.f13314a.m16243a(s11);
    }

    public void setLocated(int i11) {
        this.f13314a.m16245b(i11);
    }

    public void setScale(float f11) {
        this.f13314a.m16238a(f11);
    }

    public void setScaleX(float f11) {
        this.f13314a.m16244b(f11);
    }

    public void setScaleY(float f11) {
        this.f13314a.m16246c(f11);
    }

    public void setShowLevel(int i11, int i12) {
        this.f13314a.m16240a(i11, i12);
    }

    public void setView(BaseUI baseUI) {
        this.f13314a.m16242a(baseUI.getBmBaseUI());
    }

    public void setVisibility(int i11) {
        this.f13314a.m16247c(i11);
    }
}
