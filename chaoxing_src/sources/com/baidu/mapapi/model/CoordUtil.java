package com.baidu.mapapi.model;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapsdkplatform.comapi.util.C5017b;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.mapsdkplatform.comjni.tools.C5022a;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CoordUtil {
    public static LatLng Coordinate_encryptEx(float f11, float f12, String str) {
        return C5017b.m15172a(f11, f12, str);
    }

    public static LatLng decodeLocation(String str) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return CoordTrans.baiduToGcj(C5017b.m15174a(str));
        }
        return C5017b.m15174a(str);
    }

    public static List<LatLng> decodeLocationList(String str) {
        return C5017b.m15178b(str);
    }

    public static List<List<LatLng>> decodeLocationList2D(String str) {
        return C5017b.m15179c(str);
    }

    public static LatLng decodeNodeLocation(String str) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return CoordTrans.baiduToGcj(C5017b.m15180d(str));
        }
        return C5017b.m15180d(str);
    }

    public static double getDistance(Point point, Point point2) {
        return C5022a.m15234a(point, point2);
    }

    public static int getMCDistanceByOneLatLngAndRadius(LatLng latLng, int i11) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return C5017b.m15171a(CoordTrans.gcjToBaidu(latLng), i11);
        }
        return C5017b.m15171a(latLng, i11);
    }

    public static GeoPoint ll2mc(LatLng latLng) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return C5017b.m15176a(CoordTrans.gcjToBaidu(latLng));
        }
        return C5017b.m15176a(latLng);
    }

    public static GeoPoint ll2mcDirect(LatLng latLng) {
        return C5017b.m15176a(latLng);
    }

    public static Point ll2point(LatLng latLng) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return C5017b.m15177b(CoordTrans.gcjToBaidu(latLng));
        }
        return C5017b.m15177b(latLng);
    }

    public static LatLng mc2ll(GeoPoint geoPoint) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return CoordTrans.baiduToGcj(C5017b.m15173a(geoPoint));
        }
        return C5017b.m15173a(geoPoint);
    }

    public static LatLng mc2llDirect(GeoPoint geoPoint) {
        return C5017b.m15173a(geoPoint);
    }
}
