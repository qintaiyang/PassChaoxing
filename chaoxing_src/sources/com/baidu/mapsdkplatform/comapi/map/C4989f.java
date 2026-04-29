package com.baidu.mapsdkplatform.comapi.map;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4989f {
    /* renamed from: a */
    private static double m15070a(double d11) {
        return (d11 / 3.141592653589793d) * 180.0d;
    }

    /* renamed from: b */
    private static double m15073b(double d11) {
        return (d11 * 3.141592653589793d) / 180.0d;
    }

    /* renamed from: a */
    private static double m15071a(LatLng latLng, LatLng latLng2) {
        double dM15073b = m15073b(latLng.latitude);
        double dM15073b2 = m15073b(latLng2.latitude);
        double dM15073b3 = m15073b(latLng.longitude);
        return Math.acos((Math.sin(dM15073b) * Math.sin(dM15073b2)) + (Math.cos(dM15073b) * Math.cos(dM15073b2) * Math.cos(Math.abs(m15073b(latLng2.longitude) - dM15073b3))));
    }

    /* renamed from: b */
    public static List<LatLng> m15074b(LatLng latLng, LatLng latLng2) {
        double dM15075c = m15075c(latLng, latLng2);
        ArrayList arrayList = new ArrayList();
        if (150000.0d > dM15075c || dM15075c < 250000.0d) {
            arrayList.add(latLng);
            arrayList.add(latLng2);
            return arrayList;
        }
        double dRound = Math.round(dM15075c / 150000.0d);
        double dM15071a = m15071a(latLng, latLng2);
        arrayList.add(latLng);
        double d11 = 0.0d;
        while (d11 < dRound) {
            LatLng latLng3 = latLng;
            LatLng latLng4 = latLng2;
            arrayList.add(m15072a(latLng3, latLng4, d11 / dRound, dM15071a));
            d11 += 1.0d;
            latLng = latLng3;
            latLng2 = latLng4;
        }
        arrayList.add(latLng2);
        return arrayList;
    }

    /* renamed from: c */
    public static double m15075c(LatLng latLng, LatLng latLng2) {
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
    private static LatLng m15072a(LatLng latLng, LatLng latLng2, double d11, double d12) {
        double d13 = latLng.latitude;
        double d14 = latLng2.latitude;
        double d15 = latLng.longitude;
        double d16 = latLng2.longitude;
        double dSin = Math.sin((1.0d - d11) * d12) / Math.sin(d12);
        double dSin2 = Math.sin(d11 * d12) / Math.sin(d12);
        double dM15073b = m15073b(d13);
        double dM15073b2 = m15073b(d14);
        double dM15073b3 = m15073b(d15);
        double dM15073b4 = m15073b(d16);
        double dCos = (Math.cos(dM15073b) * dSin * Math.cos(dM15073b3)) + (Math.cos(dM15073b2) * dSin2 * Math.cos(dM15073b4));
        double dCos2 = (Math.cos(dM15073b) * dSin * Math.sin(dM15073b3)) + (Math.cos(dM15073b2) * dSin2 * Math.sin(dM15073b4));
        return new LatLng(m15070a(Math.atan2((dSin * Math.sin(dM15073b)) + (dSin2 * Math.sin(dM15073b2)), Math.sqrt(Math.pow(dCos, 2.0d) + Math.pow(dCos2, 2.0d)))), m15070a(Math.atan2(dCos2, dCos)));
    }
}
