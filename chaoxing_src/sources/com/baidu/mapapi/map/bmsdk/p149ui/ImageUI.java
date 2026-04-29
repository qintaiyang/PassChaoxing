package com.baidu.mapapi.map.bmsdk.p149ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Overlay;
import com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p189ui.BmImageUI;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ImageUI extends BaseUI {

    /* renamed from: c */
    private BmImageUI f13310c;

    @Override // com.baidu.mapapi.map.bmsdk.p149ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f13310c;
    }

    public void setClickable(boolean z11) {
        this.f13310c.m16226a(z11);
    }

    public void setColor(int i11) {
        this.f13310c.m16233e(i11);
    }

    public void setDrawableResource(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f13310c.m16232b(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void updateClickable(boolean z11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13310c.m16226a(z11);
        overlay.getBmLayer().m16146b();
    }

    public void updateColor(int i11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13310c.m16233e(i11);
        overlay.getBmLayer().m16146b();
    }

    public void updateDrawableResource(BitmapDescriptor bitmapDescriptor, Overlay overlay) {
        if (bitmapDescriptor == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13310c.m16232b(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        overlay.getBmLayer().m16146b();
    }

    public ImageUI() {
        BmImageUI bmImageUI = new BmImageUI();
        this.f13310c = bmImageUI;
        bmImageUI.m16222a(this);
    }
}
