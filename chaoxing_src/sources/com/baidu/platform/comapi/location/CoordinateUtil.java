package com.baidu.platform.comapi.location;

import android.os.Bundle;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comjni.tools.ParcelItem;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CoordinateUtil {
    public static native Point bd09llTobd09mc(double d11, double d12);

    public static native Point bd09llTogcj02ll(double d11, double d12);

    public static native Point bd09mcTobd09ll(double d11, double d12);

    public static native Point gcj02Tobd09ll(double d11, double d12);

    public static ComplexPt geoStringToComplexPt(String str) {
        if (str != null && !str.equals("")) {
            Bundle bundle = new Bundle();
            if (nativeGeoStringToComplexPt(str, bundle)) {
                ComplexPt complexPt = new ComplexPt();
                Bundle bundle2 = bundle.getBundle("map_bound");
                if (bundle2 != null) {
                    Bundle bundle3 = bundle2.getBundle("ll");
                    if (bundle3 != null) {
                        complexPt.mLL = new Point((int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                    }
                    Bundle bundle4 = bundle2.getBundle("ru");
                    if (bundle4 != null) {
                        complexPt.mRu = new Point((int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                    }
                }
                for (ParcelItem parcelItem : (ParcelItem[]) bundle.getParcelableArray("poly_line")) {
                    if (complexPt.mGeoPt == null) {
                        complexPt.mGeoPt = new ArrayList<>();
                    }
                    Bundle bundle5 = parcelItem.getBundle();
                    if (bundle5 != null) {
                        ParcelItem[] parcelItemArr = (ParcelItem[]) bundle5.getParcelableArray("point_array");
                        ArrayList<Point> arrayList = new ArrayList<>();
                        for (ParcelItem parcelItem2 : parcelItemArr) {
                            Bundle bundle6 = parcelItem2.getBundle();
                            if (bundle6 != null) {
                                arrayList.add(new Point((int) bundle6.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle6.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY)));
                            }
                        }
                        arrayList.trimToSize();
                        complexPt.mGeoPt.add(arrayList);
                    }
                }
                complexPt.mGeoPt.trimToSize();
                complexPt.eType = (int) bundle.getDouble("type");
                return complexPt;
            }
        }
        return null;
    }

    public static ComplexPt geoStringToComplexPtBound(String str) {
        if (str != null && !str.equals("")) {
            Bundle bundle = new Bundle();
            if (nativeGeoStringToComplexPtBound(str, bundle)) {
                ComplexPt complexPt = new ComplexPt();
                Bundle bundle2 = bundle.getBundle("map_bound");
                if (bundle2 != null) {
                    Bundle bundle3 = bundle2.getBundle("ll");
                    if (bundle3 != null) {
                        complexPt.mLL = new Point((int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                    }
                    Bundle bundle4 = bundle2.getBundle("ru");
                    if (bundle4 != null) {
                        complexPt.mRu = new Point((int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                    }
                }
                complexPt.eType = (int) bundle.getDouble("type");
                return complexPt;
            }
        }
        return null;
    }

    public static native double getDistanceByMc(double d11, double d12, double d13, double d14);

    private static native Point nativeComplexPtToPoint(String str);

    private static native boolean nativeGeoStringToComplexPt(String str, Bundle bundle);

    private static native boolean nativeGeoStringToComplexPtBound(String str, Bundle bundle);

    private static native Point nativeGeoStringToPoint(String str);

    private static native String nativePointToGeoString(double d11, double d12);

    public static native Point wgs84Togcj02(double d11, double d12);

    public static Point complexPtToPoint(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return nativeComplexPtToPoint(str);
    }

    public static Point geoStringToPoint(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return nativeGeoStringToPoint(str);
    }

    public static String pointToGeoString(Point point) {
        return point == null ? "" : nativePointToGeoString(point.getDoubleX(), point.getDoubleY());
    }

    public static Point bd09mcTogcj02ll(double d11, double d12) {
        Point pointBd09mcTobd09ll = bd09mcTobd09ll(d11, d12);
        if (pointBd09mcTobd09ll != null) {
            return bd09llTogcj02ll(pointBd09mcTobd09ll.getDoubleX(), pointBd09mcTobd09ll.getDoubleY());
        }
        return null;
    }

    public static Point gcj02Tobd09mc(double d11, double d12) {
        Point pointGcj02Tobd09ll = gcj02Tobd09ll(d11, d12);
        if (pointGcj02Tobd09ll != null) {
            return bd09llTobd09mc(pointGcj02Tobd09ll.getDoubleX(), pointGcj02Tobd09ll.getDoubleY());
        }
        return null;
    }

    public static Point wgs84Tobd09ll(double d11, double d12) {
        Point pointWgs84Togcj02 = wgs84Togcj02(d11, d12);
        if (pointWgs84Togcj02 != null) {
            return gcj02Tobd09ll(pointWgs84Togcj02.getDoubleX(), pointWgs84Togcj02.getDoubleY());
        }
        return null;
    }

    public static Point wgs84Tobd09mc(double d11, double d12) {
        Point pointGcj02Tobd09ll;
        Point pointWgs84Togcj02 = wgs84Togcj02(d11, d12);
        if (pointWgs84Togcj02 != null && (pointGcj02Tobd09ll = gcj02Tobd09ll(pointWgs84Togcj02.getDoubleX(), pointWgs84Togcj02.getDoubleY())) != null) {
            return bd09llTobd09mc(pointGcj02Tobd09ll.getDoubleX(), pointGcj02Tobd09ll.getDoubleY());
        }
        return null;
    }
}
