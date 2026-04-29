package com.baidu.mapapi.map;

import android.graphics.Point;
import android.util.Log;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.C4985b;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MapStatusUpdate {

    /* renamed from: a */
    private static final String f12777a = "MapStatusUpdate";

    /* renamed from: b */
    private int f12778b;

    /* renamed from: c */
    MapStatus f12779c;

    /* renamed from: d */
    LatLng f12780d;

    /* renamed from: e */
    LatLngBounds f12781e;

    /* renamed from: f */
    int f12782f;

    /* renamed from: g */
    int f12783g;

    /* renamed from: h */
    float f12784h;

    /* renamed from: i */
    int f12785i;

    /* renamed from: j */
    int f12786j;

    /* renamed from: k */
    float f12787k;

    /* renamed from: l */
    Point f12788l;

    /* renamed from: m */
    int f12789m = 0;

    /* renamed from: n */
    int f12790n = 0;

    /* renamed from: o */
    int f12791o = 0;

    /* renamed from: p */
    int f12792p = 0;

    private MapStatusUpdate() {
    }

    /* renamed from: a */
    public MapStatus m14415a(C4985b c4985b, MapStatus mapStatus) {
        if (c4985b == null || mapStatus == null) {
            return null;
        }
        switch (this.f12778b) {
            case 3:
                LatLngBounds latLngBounds = this.f12781e;
                if (latLngBounds != null) {
                    GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
                    GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f12781e.northeast);
                    double longitudeE6 = geoPointLl2mc.getLongitudeE6();
                    double latitudeE6 = geoPointLl2mc2.getLatitudeE6();
                    double longitudeE62 = geoPointLl2mc2.getLongitudeE6();
                    int latitudeE62 = (int) geoPointLl2mc.getLatitudeE6();
                    WinRound winRound = mapStatus.f12767c.f14125j;
                    float fM14943a = c4985b.m14943a((int) longitudeE6, (int) latitudeE6, (int) longitudeE62, latitudeE62, winRound.right - winRound.left, winRound.bottom - winRound.f152658top);
                    break;
                }
                break;
            case 5:
                GeoPoint geoPointM14946a = c4985b.m14946a((c4985b.m14919B() / 2) + this.f12785i, (c4985b.m15022p() / 2) + this.f12786j);
                break;
            case 7:
                Point point = this.f12788l;
                LatLng latLngMc2ll = CoordUtil.mc2ll(c4985b.m14946a(point.x, point.y));
                break;
            case 9:
                LatLngBounds latLngBounds2 = this.f12781e;
                if (latLngBounds2 != null) {
                    GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLngBounds2.southwest);
                    GeoPoint geoPointLl2mc4 = CoordUtil.ll2mc(this.f12781e.northeast);
                    float fM14943a2 = c4985b.m14943a((int) geoPointLl2mc3.getLongitudeE6(), (int) geoPointLl2mc4.getLatitudeE6(), (int) geoPointLl2mc4.getLongitudeE6(), (int) geoPointLl2mc3.getLatitudeE6(), this.f12782f, this.f12783g);
                    break;
                }
                break;
            case 10:
                if (this.f12781e != null) {
                    int iM14919B = (c4985b.m14919B() - this.f12789m) - this.f12791o;
                    if (iM14919B < 0) {
                        iM14919B = c4985b.m14919B();
                        Log.e(f12777a, "Bound paddingLeft or paddingRight too larger, please check");
                    }
                    int iM15022p = (c4985b.m15022p() - this.f12790n) - this.f12792p;
                    if (iM15022p < 0) {
                        iM15022p = c4985b.m15022p();
                        Log.e(f12777a, "Bound paddingTop or paddingBottom too larger, please check");
                    }
                    float fM14410a = m14410a(this.f12781e, c4985b, iM14919B, iM15022p);
                    LatLng latLngM14412a = m14412a(this.f12781e, c4985b, m14409a(fM14410a));
                    if (latLngM14412a != null) {
                        boolean zM14414a = m14414a(this.f12781e, c4985b);
                        boolean zM14413a = m14413a(this.f12789m, this.f12790n, this.f12791o, this.f12792p, c4985b);
                        if (!zM14414a && !zM14413a) {
                            if (c4985b.m15024q() != null) {
                                break;
                            }
                        } else {
                            MapStatus mapStatus2 = new MapStatus(mapStatus.rotate, latLngM14412a, mapStatus.overlook, fM14410a, null, null);
                            c4985b.m14954a(m14411a(mapStatus2));
                            break;
                        }
                    } else {
                        Log.e(f12777a, "Bound center error");
                        break;
                    }
                }
                break;
            case 11:
                if (this.f12781e != null) {
                    int iM14919B2 = (c4985b.m14919B() - this.f12789m) - this.f12791o;
                    if (iM14919B2 < 0) {
                        iM14919B2 = c4985b.m14919B();
                        Log.e(f12777a, "Bound paddingLeft or paddingRight too larger, please check");
                    }
                    int i11 = iM14919B2;
                    int iM15022p2 = (c4985b.m15022p() - this.f12790n) - this.f12792p;
                    if (iM15022p2 < 0) {
                        iM15022p2 = c4985b.m15022p();
                        Log.e(f12777a, "Bound paddingTop or paddingBottom too larger, please check");
                    }
                    int i12 = iM15022p2;
                    GeoPoint geoPointLl2mc5 = CoordUtil.ll2mc(this.f12781e.southwest);
                    GeoPoint geoPointLl2mc6 = CoordUtil.ll2mc(this.f12781e.northeast);
                    float fM14943a3 = c4985b.m14943a((int) geoPointLl2mc5.getLongitudeE6(), (int) geoPointLl2mc6.getLatitudeE6(), (int) geoPointLl2mc6.getLongitudeE6(), (int) geoPointLl2mc5.getLatitudeE6(), i11, i12);
                    Point point2 = new Point(this.f12789m + (i11 / 2), this.f12790n + (i12 / 2));
                    break;
                }
                break;
        }
        return null;
    }

    public MapStatusUpdate(int i11) {
        this.f12778b = i11;
    }

    /* renamed from: a */
    private float m14410a(LatLngBounds latLngBounds, C4985b c4985b, int i11, int i12) {
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.northeast);
        int longitudeE6 = (int) geoPointLl2mc.getLongitudeE6();
        int latitudeE6 = (int) geoPointLl2mc.getLatitudeE6();
        return c4985b.m14943a(longitudeE6, (int) geoPointLl2mc2.getLatitudeE6(), (int) geoPointLl2mc2.getLongitudeE6(), latitudeE6, i11, i12);
    }

    /* renamed from: a */
    private boolean m14414a(LatLngBounds latLngBounds, C4985b c4985b) {
        MapStatusUpdate mapStatusUpdateM15024q = c4985b.m15024q();
        if (mapStatusUpdateM15024q == null) {
            return true;
        }
        LatLng latLng = latLngBounds.southwest;
        double d11 = latLng.latitude;
        double d12 = latLng.longitude;
        LatLng latLng2 = latLngBounds.northeast;
        double d13 = latLng2.latitude;
        double d14 = latLng2.longitude;
        LatLngBounds latLngBounds2 = mapStatusUpdateM15024q.f12781e;
        LatLng latLng3 = latLngBounds2.southwest;
        double d15 = latLng3.latitude;
        double d16 = latLng3.longitude;
        LatLng latLng4 = latLngBounds2.northeast;
        return (d11 == d15 && d12 == d16 && d13 == latLng4.latitude && d14 == latLng4.longitude) ? false : true;
    }

    /* renamed from: a */
    private boolean m14413a(int i11, int i12, int i13, int i14, C4985b c4985b) {
        MapStatusUpdate mapStatusUpdateM15024q = c4985b.m15024q();
        return (mapStatusUpdateM15024q != null && i11 == mapStatusUpdateM15024q.f12789m && i12 == mapStatusUpdateM15024q.f12790n && i13 == mapStatusUpdateM15024q.f12791o && i14 == mapStatusUpdateM15024q.f12792p) ? false : true;
    }

    /* renamed from: a */
    private LatLng m14412a(LatLngBounds latLngBounds, C4985b c4985b, float f11) {
        double longitudeE6;
        double latitudeE6;
        double latitudeE62;
        if (latLngBounds == null || c4985b == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.getCenter());
        int i11 = this.f12789m;
        double d11 = i11 * f11;
        int i12 = this.f12791o;
        double d12 = i12 * f11;
        double d13 = this.f12790n * f11;
        double d14 = this.f12792p * f11;
        if (i11 > i12) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() - ((d11 - d12) / 2.0d);
        } else if (i11 < i12) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() + ((d12 - d11) / 2.0d);
        } else {
            longitudeE6 = geoPointLl2mc.getLongitudeE6();
        }
        int i13 = this.f12790n;
        int i14 = this.f12792p;
        if (i13 < i14) {
            latitudeE62 = geoPointLl2mc.getLatitudeE6() - ((d14 - d13) / 2.0d);
        } else if (i13 > i14) {
            latitudeE62 = geoPointLl2mc.getLatitudeE6();
            d13 -= d14;
        } else {
            latitudeE6 = geoPointLl2mc.getLatitudeE6();
            return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
        }
        latitudeE6 = latitudeE62 + (d13 / 2.0d);
        return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
    }

    /* renamed from: a */
    private MapStatusUpdate m14411a(MapStatus mapStatus) {
        MapStatusUpdate mapStatusUpdate = new MapStatusUpdate();
        synchronized (this) {
            mapStatusUpdate.f12779c = mapStatus;
            mapStatusUpdate.f12781e = this.f12781e;
            mapStatusUpdate.f12789m = this.f12789m;
            mapStatusUpdate.f12790n = this.f12790n;
            mapStatusUpdate.f12791o = this.f12791o;
            mapStatusUpdate.f12792p = this.f12792p;
        }
        return mapStatusUpdate;
    }

    /* renamed from: a */
    private float m14409a(float f11) {
        return (float) (Math.pow(2.0d, 18.0f - f11) / (SysOSUtil.getDensityDpi() / 310.0f));
    }
}
