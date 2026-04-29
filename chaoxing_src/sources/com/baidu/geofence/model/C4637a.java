package com.baidu.geofence.model;

import android.location.Location;
import com.baidu.location.BDLocation;
import com.baidu.location.indoor.C4816j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.baidu.geofence.model.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4637a {
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m12674a(DPoint dPoint, List<DPoint> list) {
        int size = list.size();
        DPoint dPoint2 = list.get(0);
        int i11 = 1;
        int i12 = 0;
        while (i11 <= size) {
            if (!dPoint.equals(dPoint2)) {
                DPoint dPoint3 = list.get(i11 % size);
                if (dPoint.getLatitude() >= Math.min(dPoint2.getLatitude(), dPoint3.getLatitude()) && dPoint.getLatitude() <= Math.max(dPoint2.getLatitude(), dPoint3.getLatitude())) {
                    if (dPoint.getLatitude() <= Math.min(dPoint2.getLatitude(), dPoint3.getLatitude()) || dPoint.getLatitude() >= Math.max(dPoint2.getLatitude(), dPoint3.getLatitude())) {
                        if (dPoint.getLatitude() == dPoint3.getLatitude() && dPoint.getLongitude() <= dPoint3.getLongitude()) {
                            DPoint dPoint4 = list.get((i11 + 1) % size);
                            i12 = (dPoint.getLatitude() < Math.min(dPoint2.getLatitude(), dPoint4.getLatitude()) || dPoint.getLatitude() > Math.max(dPoint2.getLatitude(), dPoint4.getLatitude())) ? i12 + 2 : i12 + 1;
                        }
                    } else if (dPoint.getLongitude() > Math.max(dPoint2.getLongitude(), dPoint3.getLongitude())) {
                        continue;
                    } else if (dPoint2.getLatitude() != dPoint3.getLatitude() || dPoint.getLongitude() < Math.min(dPoint2.getLongitude(), dPoint3.getLongitude())) {
                        if (dPoint2.getLongitude() == dPoint3.getLongitude()) {
                            if (dPoint2.getLongitude() == dPoint.getLongitude()) {
                            }
                        } else {
                            double latitude = (((dPoint.getLatitude() - dPoint2.getLatitude()) * (dPoint3.getLongitude() - dPoint2.getLongitude())) / (dPoint3.getLatitude() - dPoint2.getLatitude())) + dPoint2.getLongitude();
                            if (Math.abs(dPoint.getLongitude() - latitude) >= 2.0E-10d) {
                                if (dPoint.getLongitude() < latitude) {
                                }
                            }
                        }
                    }
                }
                i11++;
                dPoint2 = dPoint3;
            }
            return true;
        }
        return i12 % 2 != 0;
    }

    /* renamed from: a */
    public static boolean m12675a(BDLocation bDLocation, ArrayList<DPoint> arrayList) {
        double d11 = 0.0d;
        double latitude = 0.0d;
        double longitude = 0.0d;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            latitude += arrayList.get(i11).getLatitude();
            longitude += arrayList.get(i11).getLongitude();
        }
        DPoint dPoint = new DPoint(latitude / arrayList.size(), longitude / arrayList.size());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            double dM14118a = C4816j.m14118a(arrayList.get(i12).getLatitude(), arrayList.get(i12).getLongitude(), dPoint.getLatitude(), dPoint.getLongitude());
            if (dM14118a > d11) {
                d11 = dM14118a;
            }
        }
        float[] fArr = new float[2];
        Location.distanceBetween(bDLocation.getLatitude(), bDLocation.getLongitude(), dPoint.getLatitude(), dPoint.getLongitude(), fArr);
        return ((double) fArr[0]) < d11 + 500.0d;
    }
}
