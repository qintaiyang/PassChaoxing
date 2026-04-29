package com.baidu.mapapi.search.route;

import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class IndoorPlanNode {

    /* renamed from: a */
    private LatLng f13612a;

    /* renamed from: b */
    private String f13613b;

    public String getFloor() {
        return this.f13613b;
    }

    public LatLng getLocation() {
        return this.f13612a;
    }

    public IndoorPlanNode(LatLng latLng, String str) {
        this.f13612a = latLng;
        this.f13613b = str;
    }
}
