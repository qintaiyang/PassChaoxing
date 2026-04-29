package com.baidu.mapapi.map.bmsdk.p116ui;

import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.p156ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p156ui.BmRichView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RichView {

    /* renamed from: a */
    private BmRichView f11587a = new BmRichView();

    /* renamed from: b */
    private BmBaseUI f11588b;

    public BmRichView getBmRichView() {
        return this.f11587a;
    }

    public BmBaseUI getView() {
        return this.f11588b;
    }

    public void setAnimation(BmAnimation bmAnimation) {
        this.f11587a.m12960a(bmAnimation);
    }

    public void setCollisionBehavior(int i9) {
        this.f11587a.m12958a(i9);
    }

    public void setCollisionPriority(short s9) {
        this.f11587a.m12962a(s9);
    }

    public void setLocated(int i9) {
        this.f11587a.m12964b(i9);
    }

    public void setScale(float f10) {
        this.f11587a.m12957a(f10);
    }

    public void setScaleX(float f10) {
        this.f11587a.m12963b(f10);
    }

    public void setScaleY(float f10) {
        this.f11587a.m12965c(f10);
    }

    public void setShowLevel(int i9, int i10) {
        this.f11587a.m12959a(i9, i10);
    }

    public void setView(BaseUI baseUI) {
        this.f11587a.m12961a(baseUI.getBmBaseUI());
    }

    public void setVisibility(int i9) {
        this.f11587a.m12966c(i9);
    }
}
