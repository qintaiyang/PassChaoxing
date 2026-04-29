package com.baidu.mapapi.map;

import android.graphics.drawable.Drawable;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ItemizedOverlay extends Overlay {

    /* renamed from: g */
    MapView f12749g;

    public void addItem(OverlayOptions overlayOptions) {
        if (overlayOptions != null) {
            this.f12749g.getMap().addOverlay(overlayOptions);
        }
    }

    public void removeAll() {
        this.f12749g.getMap().clear();
    }

    public ItemizedOverlay(Drawable drawable, MapView mapView) {
        this.type = EnumC4987d.marker;
        this.f12749g = mapView;
    }

    public void reAddAll() {
    }
}
