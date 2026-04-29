package com.baidu.mapapi.map.bmsdk.p149ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Overlay;
import com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p189ui.BmHorizontalLayout;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HorizontalLayout extends GroupUI {

    /* renamed from: c */
    private BmHorizontalLayout f13309c = new BmHorizontalLayout();

    @Override // com.baidu.mapapi.map.bmsdk.p149ui.GroupUI
    public void addView(BaseUI baseUI) {
        if (baseUI == null) {
            return;
        }
        this.f13309c.m16230a(baseUI.getBmBaseUI());
    }

    @Override // com.baidu.mapapi.map.bmsdk.p149ui.GroupUI, com.baidu.mapapi.map.bmsdk.p149ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f13309c;
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f13309c.m16225a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i11) {
        this.f13309c.m16223a(i11);
    }

    public void setClickable(boolean z11) {
        this.f13309c.m16226a(z11);
    }

    public void setGravity(int i11) {
        this.f13309c.m16227b(i11);
    }

    public void updateAddView(BaseUI baseUI, Overlay overlay) {
        if (baseUI == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13309c.m16230a(baseUI.getBmBaseUI());
        overlay.getBmLayer().m16146b();
    }

    public void updateBackground(BitmapDescriptor bitmapDescriptor, Overlay overlay) {
        if (bitmapDescriptor == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13309c.m16225a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        overlay.getBmLayer().m16146b();
    }

    public void updateBackgroundColor(int i11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13309c.m16223a(i11);
        overlay.getBmLayer().m16146b();
    }

    public void updateClickable(boolean z11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13309c.m16226a(z11);
        overlay.getBmLayer().m16146b();
    }

    public void updateGravity(int i11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13309c.m16227b(i11);
        overlay.getBmLayer().m16146b();
    }
}
