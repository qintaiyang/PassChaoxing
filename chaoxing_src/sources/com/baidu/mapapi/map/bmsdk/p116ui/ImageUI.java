package com.baidu.mapapi.map.bmsdk.p116ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Overlay;
import com.baidu.platform.comapi.bmsdk.p156ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p156ui.BmImageUI;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ImageUI extends BaseUI {

    /* renamed from: c */
    private BmImageUI f11583c;

    @Override // com.baidu.mapapi.map.bmsdk.p116ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f11583c;
    }

    public void setClickable(boolean z9) {
        this.f11583c.m12945a(z9);
    }

    public void setColor(int i9) {
        this.f11583c.m12952e(i9);
    }

    public void setDrawableResource(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f11583c.m12951b(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void updateClickable(boolean z9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11583c.m12945a(z9);
        overlay.getBmLayer().m12865b();
    }

    public void updateColor(int i9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11583c.m12952e(i9);
        overlay.getBmLayer().m12865b();
    }

    public void updateDrawableResource(BitmapDescriptor bitmapDescriptor, Overlay overlay) {
        if (bitmapDescriptor == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11583c.m12951b(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        overlay.getBmLayer().m12865b();
    }

    public ImageUI() {
        BmImageUI bmImageUI = new BmImageUI();
        this.f11583c = bmImageUI;
        bmImageUI.m12941a(this);
    }
}
