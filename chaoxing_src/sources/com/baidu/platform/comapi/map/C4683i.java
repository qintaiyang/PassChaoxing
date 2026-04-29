package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4683i implements Projection {

    /* renamed from: a */
    private MapController f13428a;

    @Override // com.baidu.platform.comapi.map.Projection
    public float metersToEquatorPixels(float f10) {
        return (float) (f10 / this.f13428a.getZoomUnitsInMeter());
    }

    @Override // com.baidu.platform.comapi.map.Projection
    public Point toPixels(GeoPoint geoPoint, Point point) {
        String strGeoPtToScrPoint;
        if (point == null) {
            point = new Point(0, 0);
        }
        AppBaseMap baseMap = this.f13428a.getBaseMap();
        if (baseMap != null && (strGeoPtToScrPoint = baseMap.GeoPtToScrPoint((int) geoPoint.getLongitude(), (int) geoPoint.getLatitude())) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strGeoPtToScrPoint);
                point.setIntX(jSONObject.getInt("scrx"));
                point.setIntY(jSONObject.getInt("scry"));
            } catch (JSONException unused) {
            }
        }
        return point;
    }

    @Override // com.baidu.platform.comapi.map.Projection
    public GeoPoint fromPixels(int i9, int i10) {
        AppBaseMap baseMap = this.f13428a.getBaseMap();
        if (baseMap == null) {
            return null;
        }
        String strScrPtToGeoPoint = baseMap.ScrPtToGeoPoint(i9, i10);
        GeoPoint geoPoint = new GeoPoint(0, 0);
        if (strScrPtToGeoPoint != null) {
            try {
                JSONObject jSONObject = new JSONObject(strScrPtToGeoPoint);
                geoPoint.setLongitude(jSONObject.getDouble("geox"));
                geoPoint.setLatitude(jSONObject.getDouble("geoy"));
                return geoPoint;
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.Projection
    public Point world2Screen(float f10, float f11, float f12) {
        Point point = new Point(0, 0);
        AppBaseMap baseMap = this.f13428a.getBaseMap();
        if (baseMap == null) {
            return point;
        }
        String strWorldPointToScreenPoint = baseMap.worldPointToScreenPoint(f10, f11, f12);
        if (strWorldPointToScreenPoint == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strWorldPointToScreenPoint);
            point.setDoubleX(jSONObject.optDouble("scrx"));
            point.setDoubleY(jSONObject.optDouble("scry"));
            return point;
        } catch (JSONException unused) {
            return null;
        }
    }

    public C4683i(MapController mapController) {
        this.f13428a = mapController;
    }

    @Override // com.baidu.platform.comapi.map.Projection
    public Point toPixels(GeoPoint geoPoint, int i9, Point point) {
        String strGeoPt3ToScrPoint;
        if (point == null) {
            point = new Point(0, 0);
        }
        AppBaseMap baseMap = this.f13428a.getBaseMap();
        if (baseMap != null && (strGeoPt3ToScrPoint = baseMap.geoPt3ToScrPoint((int) geoPoint.getLongitude(), (int) geoPoint.getLatitude(), i9)) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strGeoPt3ToScrPoint);
                point.setIntX(jSONObject.getInt("scrx"));
                point.setIntY(jSONObject.getInt("scry"));
            } catch (JSONException unused) {
            }
        }
        return point;
    }
}
