package com.baidu.mapapi.map.bmsdk.p116ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Overlay;
import com.baidu.platform.comapi.bmsdk.p156ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p156ui.BmFrameLayout;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FrameLayout extends GroupUI {

    /* renamed from: c */
    private BmFrameLayout f11581c;

    @Override // com.baidu.mapapi.map.bmsdk.p116ui.GroupUI
    public void addView(BaseUI baseUI) {
        if (baseUI == null) {
            return;
        }
        this.f11581c.m12949a(baseUI.getBmBaseUI());
    }

    @Override // com.baidu.mapapi.map.bmsdk.p116ui.GroupUI, com.baidu.mapapi.map.bmsdk.p116ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f11581c;
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f11581c.m12944a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i9) {
        this.f11581c.m12942a(i9);
    }

    public void setClickable(boolean z9) {
        this.f11581c.m12945a(z9);
    }

    public void setGravity(int i9) {
        this.f11581c.m12946b(i9);
    }

    public void updateAddView(BaseUI baseUI, Overlay overlay) {
        if (baseUI == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11581c.m12949a(baseUI.getBmBaseUI());
        overlay.getBmLayer().m12865b();
    }

    public void updateBackground(BitmapDescriptor bitmapDescriptor, Overlay overlay) {
        if (bitmapDescriptor == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11581c.m12944a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        overlay.getBmLayer().m12865b();
    }

    public void updateBackgroundColor(int i9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11581c.m12942a(i9);
        overlay.getBmLayer().m12865b();
    }

    public void updateClickable(boolean z9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11581c.m12945a(z9);
        overlay.getBmLayer().m12865b();
    }

    public void updateGravity(int i9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11581c.m12946b(i9);
        overlay.getBmLayer().m12865b();
    }

    public FrameLayout() {
        BmFrameLayout bmFrameLayout = new BmFrameLayout();
        this.f11581c = bmFrameLayout;
        bmFrameLayout.m12941a(this);
    }
}
