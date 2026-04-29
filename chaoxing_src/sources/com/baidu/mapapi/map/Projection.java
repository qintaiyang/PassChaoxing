package com.baidu.mapapi.map;

import android.graphics.Point;
import android.graphics.PointF;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4985b;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Projection {

    /* renamed from: a */
    private C4985b f13087a;

    public float metersToEquatorPixels(float f11) {
        if (f11 <= 0.0f) {
            return 0.0f;
        }
        return (float) (f11 / this.f13087a.m14921C());
    }

    public LatLng fromScreenLocation(Point point) {
        C4985b c4985b;
        if (point == null || (c4985b = this.f13087a) == null) {
            return null;
        }
        return CoordUtil.mc2ll(c4985b.m14946a(point.x, point.y));
    }

    public Point geoPoint3toScreenLocation(LatLng latLng, int i11) {
        if (latLng == null || this.f13087a == null || i11 < 0) {
            return null;
        }
        return this.f13087a.m14945a(CoordUtil.ll2mc(latLng), i11);
    }

    public PointF toOpenGLLocation(LatLng latLng, MapStatus mapStatus) {
        if (latLng == null || mapStatus == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        C5002s c5002s = mapStatus.f12767c;
        return new PointF((float) (geoPointLl2mc.getLongitudeE6() - c5002s.f14119d), (float) (geoPointLl2mc.getLatitudeE6() - c5002s.f14120e));
    }

    public PointF toOpenGLNormalization(LatLng latLng, MapStatus mapStatus) {
        if (latLng == null || mapStatus == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        C5002s.a aVar = mapStatus.f12767c.f14126k;
        return new PointF((float) ((((geoPointLl2mc.getLongitudeE6() - aVar.f14135a) * 2.0d) / Math.abs(aVar.f14136b - aVar.f14135a)) - 1.0d), (float) ((((geoPointLl2mc.getLatitudeE6() - aVar.f14138d) * 2.0d) / Math.abs(aVar.f14137c - aVar.f14138d)) - 1.0d));
    }

    public Point toScreenLocation(LatLng latLng) {
        if (latLng == null || this.f13087a == null) {
            return null;
        }
        return this.f13087a.m14944a(CoordUtil.ll2mc(latLng));
    }

    public Projection(C4985b c4985b) {
        this.f13087a = c4985b;
    }
}
