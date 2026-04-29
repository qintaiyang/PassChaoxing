package com.baidu.mapsdkplatform.comapi.map;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4463f {
    /* renamed from: a */
    private static double m11789a(double d10) {
        return (d10 / 3.141592653589793d) * 180.0d;
    }

    /* renamed from: b */
    private static double m11792b(double d10) {
        return (d10 * 3.141592653589793d) / 180.0d;
    }

    /* renamed from: a */
    private static double m11790a(LatLng latLng, LatLng latLng2) {
        double dM11792b = m11792b(latLng.latitude);
        double dM11792b2 = m11792b(latLng2.latitude);
        double dM11792b3 = m11792b(latLng.longitude);
        return Math.acos((Math.sin(dM11792b) * Math.sin(dM11792b2)) + (Math.cos(dM11792b) * Math.cos(dM11792b2) * Math.cos(Math.abs(m11792b(latLng2.longitude) - dM11792b3))));
    }

    /* renamed from: b */
    public static List<LatLng> m11793b(LatLng latLng, LatLng latLng2) {
        double dM11794c = m11794c(latLng, latLng2);
        ArrayList arrayList = new ArrayList();
        if (150000.0d > dM11794c || dM11794c < 250000.0d) {
            arrayList.add(latLng);
            arrayList.add(latLng2);
            return arrayList;
        }
        double dRound = Math.round(dM11794c / 150000.0d);
        double dM11790a = m11790a(latLng, latLng2);
        arrayList.add(latLng);
        double d10 = 0.0d;
        while (d10 < dRound) {
            LatLng latLng3 = latLng;
            LatLng latLng4 = latLng2;
            arrayList.add(m11791a(latLng3, latLng4, d10 / dRound, dM11790a));
            d10 += 1.0d;
            latLng = latLng3;
            latLng2 = latLng4;
        }
        arrayList.add(latLng2);
        return arrayList;
    }

    /* renamed from: c */
    public static double m11794c(LatLng latLng, LatLng latLng2) {
        if (latLng != null && latLng2 != null) {
            Point pointLl2point = CoordUtil.ll2point(latLng);
            Point pointLl2point2 = CoordUtil.ll2point(latLng2);
            if (pointLl2point != null && pointLl2point2 != null) {
                return CoordUtil.getDistance(pointLl2point, pointLl2point2);
            }
        }
        return -1.0d;
    }

    /* renamed from: a */
    private static LatLng m11791a(LatLng latLng, LatLng latLng2, double d10, double d11) {
        double d12 = latLng.latitude;
        double d13 = latLng2.latitude;
        double d14 = latLng.longitude;
        double d15 = latLng2.longitude;
        double dSin = Math.sin((1.0d - d10) * d11) / Math.sin(d11);
        double dSin2 = Math.sin(d10 * d11) / Math.sin(d11);
        double dM11792b = m11792b(d12);
        double dM11792b2 = m11792b(d13);
        double dM11792b3 = m11792b(d14);
        double dM11792b4 = m11792b(d15);
        double dCos = (Math.cos(dM11792b) * dSin * Math.cos(dM11792b3)) + (Math.cos(dM11792b2) * dSin2 * Math.cos(dM11792b4));
        double dCos2 = (Math.cos(dM11792b) * dSin * Math.sin(dM11792b3)) + (Math.cos(dM11792b2) * dSin2 * Math.sin(dM11792b4));
        return new LatLng(m11789a(Math.atan2((dSin * Math.sin(dM11792b)) + (dSin2 * Math.sin(dM11792b2)), Math.sqrt(Math.pow(dCos, 2.0d) + Math.pow(dCos2, 2.0d)))), m11789a(Math.atan2(dCos2, dCos)));
    }
}
