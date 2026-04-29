package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MultiPointItem {

    /* renamed from: a */
    private LatLng f12934a;

    /* renamed from: b */
    private String f12935b;

    public LatLng getPoint() {
        return this.f12934a;
    }

    public String getTitle() {
        return this.f12935b;
    }

    public void setTitle(String str) {
        this.f12935b = str;
    }

    public MultiPointItem(LatLng latLng) {
        if (latLng != null) {
            this.f12934a = latLng;
            return;
        }
        throw new IllegalArgumentException("BDMapSDKException: MultiPointItem point can not be null");
    }
}
