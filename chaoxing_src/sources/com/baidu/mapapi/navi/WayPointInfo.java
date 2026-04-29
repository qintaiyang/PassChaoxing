package com.baidu.mapapi.navi;

import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WayPointInfo {

    /* renamed from: a */
    private String f13400a;

    /* renamed from: b */
    private LatLng f13401b;

    public LatLng getLatLng() {
        return this.f13401b;
    }

    public String getWayPointName() {
        return this.f13400a;
    }

    public WayPointInfo setLatLng(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalStateException("BDMapSDKException: The latitude and longitude of the waypoint cannot be null");
        }
        this.f13401b = latLng;
        return this;
    }

    public WayPointInfo setWayPointName(String str) {
        this.f13400a = str;
        return this;
    }
}
