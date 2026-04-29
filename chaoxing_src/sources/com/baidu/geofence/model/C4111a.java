package com.baidu.geofence.model;

import android.location.Location;
import com.baidu.location.BDLocation;
import com.baidu.location.indoor.C4290j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.baidu.geofence.model.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4111a {
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m9393a(DPoint dPoint, List<DPoint> list) {
        int size = list.size();
        DPoint dPoint2 = list.get(0);
        int i9 = 1;
        int i10 = 0;
        while (i9 <= size) {
            if (!dPoint.equals(dPoint2)) {
                DPoint dPoint3 = list.get(i9 % size);
                if (dPoint.getLatitude() >= Math.min(dPoint2.getLatitude(), dPoint3.getLatitude()) && dPoint.getLatitude() <= Math.max(dPoint2.getLatitude(), dPoint3.getLatitude())) {
                    if (dPoint.getLatitude() <= Math.min(dPoint2.getLatitude(), dPoint3.getLatitude()) || dPoint.getLatitude() >= Math.max(dPoint2.getLatitude(), dPoint3.getLatitude())) {
                        if (dPoint.getLatitude() == dPoint3.getLatitude() && dPoint.getLongitude() <= dPoint3.getLongitude()) {
                            DPoint dPoint4 = list.get((i9 + 1) % size);
                            i10 = (dPoint.getLatitude() < Math.min(dPoint2.getLatitude(), dPoint4.getLatitude()) || dPoint.getLatitude() > Math.max(dPoint2.getLatitude(), dPoint4.getLatitude())) ? i10 + 2 : i10 + 1;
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
                i9++;
                dPoint2 = dPoint3;
            }
            return true;
        }
        return i10 % 2 != 0;
    }

    /* renamed from: a */
    public static boolean m9394a(BDLocation bDLocation, ArrayList<DPoint> arrayList) {
        double d10 = 0.0d;
        double latitude = 0.0d;
        double longitude = 0.0d;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            latitude += arrayList.get(i9).getLatitude();
            longitude += arrayList.get(i9).getLongitude();
        }
        DPoint dPoint = new DPoint(latitude / arrayList.size(), longitude / arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            double dM10837a = C4290j.m10837a(arrayList.get(i10).getLatitude(), arrayList.get(i10).getLongitude(), dPoint.getLatitude(), dPoint.getLongitude());
            if (dM10837a > d10) {
                d10 = dM10837a;
            }
        }
        float[] fArr = new float[2];
        Location.distanceBetween(bDLocation.getLatitude(), bDLocation.getLongitude(), dPoint.getLatitude(), dPoint.getLongitude(), fArr);
        return ((double) fArr[0]) < d10 + 500.0d;
    }
}
