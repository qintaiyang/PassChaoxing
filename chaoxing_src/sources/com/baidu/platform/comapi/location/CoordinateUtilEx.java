package com.baidu.platform.comapi.location;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CoordinateUtilEx {
    public static Point Coordinate_encryptEx(float f11, float f12, String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("")) {
            str = "bd09ll";
        }
        switch (str) {
        }
        return null;
    }

    public static double getDistanceByMc(Point point, Point point2) {
        return CoordinateUtil.getDistanceByMc(point.getDoubleX(), point.getDoubleY(), point2.getDoubleX(), point2.getDoubleY());
    }

    public static ArrayList<Point> Coordinate_encryptExArray(ArrayList<Point> arrayList, String str) {
        int i11;
        Point pointBd09llTobd09mc;
        String str2 = str;
        Point point = null;
        if (str2 == null) {
            return null;
        }
        if (str2.equals("")) {
            str2 = "bd09ll";
        }
        if (!str2.equals("bd09ll") && !str2.equals("bd09mc") && !str2.equals("gcj02") && !str2.equals("wgs84")) {
            return null;
        }
        int size = arrayList.size();
        float[] fArr = new float[size];
        float[] fArr2 = new float[arrayList.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            fArr[i12] = arrayList.get(i12).getIntX() / 100000.0f;
            fArr2[i12] = arrayList.get(i12).getIntY() / 100000.0f;
        }
        ArrayList<Point> arrayList2 = new ArrayList<>();
        int i13 = 0;
        while (i13 < size) {
            switch (str2) {
                case "bd09ll":
                    i11 = size;
                    pointBd09llTobd09mc = CoordinateUtil.bd09llTobd09mc(fArr[i13], fArr2[i13]);
                    break;
                case "bd09mc":
                    i11 = size;
                    pointBd09llTobd09mc = new Point(fArr[i13], fArr2[i13]);
                    break;
                case "gcj02":
                    pointBd09llTobd09mc = CoordinateUtil.gcj02Tobd09mc(fArr[i13], fArr2[i13]);
                    i11 = size;
                    break;
                case "wgs84":
                    pointBd09llTobd09mc = CoordinateUtil.wgs84Tobd09mc(fArr[i13], fArr2[i13]);
                    i11 = size;
                    break;
                default:
                    pointBd09llTobd09mc = point;
                    i11 = size;
                    break;
            }
            if (pointBd09llTobd09mc != null) {
                arrayList2.add(pointBd09llTobd09mc);
            }
            i13++;
            size = i11;
            point = null;
        }
        return arrayList2;
    }

    @Deprecated
    public static ComplexPt getGeoComplexPointFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToComplexPt(str);
    }

    @Deprecated
    public static ComplexPt getGeoComplexPtBoundFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToComplexPtBound(str);
    }

    public static Point getGeoPointFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToPoint(str);
    }

    public static String getStringFromGeoPoint(Point point) {
        return CoordinateUtil.pointToGeoString(point);
    }

    public static double getDistanceByMc(GeoPoint geoPoint, GeoPoint geoPoint2) {
        return CoordinateUtil.getDistanceByMc(geoPoint.getLongitude(), geoPoint.getLatitude(), geoPoint2.getLongitude(), geoPoint2.getLatitude());
    }
}
