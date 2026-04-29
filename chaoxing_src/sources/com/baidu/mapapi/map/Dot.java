package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Dot extends Overlay {

    /* renamed from: g */
    LatLng f12601g;

    /* renamed from: h */
    int f12602h;

    /* renamed from: i */
    int f12603i;

    public LatLng getCenter() {
        return this.f12601g;
    }

    public int getColor() {
        return this.f12602h;
    }

    public int getRadius() {
        return this.f12603i;
    }

    public void setCenter(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: dot center can not be null");
        }
        this.f12601g = latLng;
        this.listener.mo14302c(this);
    }

    public void setColor(int i11) {
        this.f12602h = i11;
        this.listener.mo14302c(this);
    }

    public void setRadius(int i11) {
        if (i11 > 0) {
            this.f12603i = i11;
            this.listener.mo14302c(this);
        }
    }

    public Dot() {
        this.type = EnumC4987d.dot;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12601g);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("radius", this.f12603i);
        Overlay.m14458d(this.f12602h, bundle);
        return bundle;
    }
}
