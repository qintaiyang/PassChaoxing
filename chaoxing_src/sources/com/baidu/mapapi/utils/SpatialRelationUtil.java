package com.baidu.mapapi.utils;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SpatialRelationUtil {
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        return r22;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Point m14726a(List<Point> list, Point point) {
        Point point2 = null;
        if (list != null && point != null && list.size() != 0) {
            if (list.size() >= 2) {
                Point point3 = list.get(0);
                int size = list.size();
                int i11 = 1;
                while (true) {
                    int i12 = size - 1;
                    if (i11 > i12) {
                        break;
                    }
                    Point point4 = list.get(i11);
                    if ((i11 == i12 && point4.equals(point)) || point3.equals(point)) {
                        break;
                    }
                    Point pointM14725a = m14725a(point.doubleX, point.doubleY, point3.doubleX, point3.doubleY, point4.doubleX, point4.doubleY);
                    i11++;
                    point3 = point4;
                    point2 = pointM14725a;
                    size = size;
                }
            } else {
                return null;
            }
        }
        return point2;
    }

    public static LatLng getNearestDistancePointFromLine(List<LatLng> list, LatLng latLng) {
        if (list != null && list.size() != 0 && latLng != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<LatLng> it = list.iterator();
            while (it != null && it.hasNext()) {
                LatLng next = it.next();
                arrayList.add(new Point(next.longitude, next.latitude));
                if (next.equals(latLng)) {
                    return next;
                }
            }
            Point pointM14726a = m14726a(arrayList, new Point(latLng.longitude, latLng.latitude));
            if (pointM14726a != null) {
                return new LatLng(pointM14726a.doubleY, pointM14726a.doubleX);
            }
        }
        return null;
    }

    public static LatLng getNearestPointFromLine(List<LatLng> list, LatLng latLng) {
        LatLng latLng2 = null;
        if (list != null && list.size() != 0 && latLng != null) {
            int i11 = 0;
            while (i11 < list.size() - 1) {
                int i12 = i11 + 1;
                LatLng latLngM14724a = m14724a(list.get(i11), list.get(i12), latLng);
                if ((latLngM14724a.latitude - list.get(i11).latitude) * (latLngM14724a.latitude - list.get(i12).latitude) > 0.0d || (latLngM14724a.longitude - list.get(i11).longitude) * (latLngM14724a.longitude - list.get(i12).longitude) > 0.0d) {
                    latLngM14724a = DistanceUtil.getDistance(latLng, list.get(i11)) < DistanceUtil.getDistance(latLng, list.get(i12)) ? list.get(i11) : list.get(i12);
                }
                if (latLng2 == null || DistanceUtil.getDistance(latLng, latLngM14724a) < DistanceUtil.getDistance(latLng, latLng2)) {
                    latLng2 = latLngM14724a;
                }
                i11 = i12;
            }
        }
        return latLng2;
    }

    public static boolean isCircleContainsPoint(LatLng latLng, int i11, LatLng latLng2) {
        return (latLng == null || i11 == 0 || latLng2 == null || DistanceUtil.getDistance(latLng, latLng2) > ((double) i11)) ? false : true;
    }

    public static boolean isPolygonContainsPoint(List<LatLng> list, LatLng latLng) {
        int i11;
        if (list == null || list.size() == 0 || latLng == null) {
            return false;
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (latLng.longitude == list.get(i12).longitude && latLng.latitude == list.get(i12).latitude) {
                return true;
            }
        }
        int size = list.size();
        int i13 = 0;
        int i14 = 0;
        while (i13 < size) {
            LatLng latLng2 = list.get(i13);
            i13++;
            LatLng latLng3 = list.get(i13 % size);
            double d11 = latLng2.latitude;
            double d12 = latLng3.latitude;
            if (d11 != d12 && latLng.latitude >= Math.min(d11, d12) && latLng.latitude < Math.max(latLng2.latitude, latLng3.latitude)) {
                double d13 = latLng.latitude;
                double d14 = latLng2.latitude;
                double d15 = latLng3.longitude;
                i11 = size;
                double d16 = latLng2.longitude;
                double d17 = (((d13 - d14) * (d15 - d16)) / (latLng3.latitude - d14)) + d16;
                double d18 = latLng.longitude;
                if (d17 == d18) {
                    return true;
                }
                if (d17 < d18) {
                    i14++;
                }
            } else {
                i11 = size;
            }
            size = i11;
        }
        return i14 % 2 == 1;
    }

    /* renamed from: a */
    private static Point m14725a(double d11, double d12, double d13, double d14, double d15, double d16) {
        double d17 = d15 - d13;
        double d18 = d16 - d14;
        double d19 = ((d11 - d13) * d17) + ((d12 - d14) * d18);
        if (d19 <= 0.0d) {
            return new Point(d13, d14);
        }
        double d21 = (d17 * d17) + (d18 * d18);
        if (d19 >= d21) {
            return new Point(d15, d16);
        }
        double d22 = d19 / d21;
        return new Point(d13 + (d17 * d22), d14 + (d18 * d22));
    }

    /* renamed from: a */
    private static LatLng m14724a(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLng2);
        GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLng3);
        double dSqrt = Math.sqrt(((geoPointLl2mc2.getLongitudeE6() - geoPointLl2mc.getLongitudeE6()) * (geoPointLl2mc2.getLongitudeE6() - geoPointLl2mc.getLongitudeE6())) + ((geoPointLl2mc2.getLatitudeE6() - geoPointLl2mc.getLatitudeE6()) * (geoPointLl2mc2.getLatitudeE6() - geoPointLl2mc.getLatitudeE6())));
        double longitudeE6 = (((geoPointLl2mc2.getLongitudeE6() - geoPointLl2mc.getLongitudeE6()) * (geoPointLl2mc3.getLongitudeE6() - geoPointLl2mc.getLongitudeE6())) + ((geoPointLl2mc2.getLatitudeE6() - geoPointLl2mc.getLatitudeE6()) * (geoPointLl2mc3.getLatitudeE6() - geoPointLl2mc.getLatitudeE6()))) / (dSqrt * dSqrt);
        return CoordUtil.mc2ll(new GeoPoint(geoPointLl2mc.getLatitudeE6() + ((geoPointLl2mc2.getLatitudeE6() - geoPointLl2mc.getLatitudeE6()) * longitudeE6), geoPointLl2mc.getLongitudeE6() + ((geoPointLl2mc2.getLongitudeE6() - geoPointLl2mc.getLongitudeE6()) * longitudeE6)));
    }
}
