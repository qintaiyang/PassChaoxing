package com.baidu.mapapi.util;

import android.text.TextUtils;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.util.C5239g;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EncryptSpatialRelationUtil {
    /* renamed from: a */
    private static boolean m14718a(LatLng latLng, String str, EncodePointType encodePointType) {
        ArrayList<LatLng> arrayList;
        if (encodePointType == null) {
            return false;
        }
        ArrayList<LatLng> arrayListM16570a = C5239g.m16567a().m16570a(str, encodePointType.ordinal());
        if (arrayListM16570a == null || arrayListM16570a.size() == 0 || latLng == null) {
            return false;
        }
        for (int i11 = 0; i11 < arrayListM16570a.size(); i11++) {
            if (latLng.longitude == arrayListM16570a.get(i11).longitude && latLng.latitude == arrayListM16570a.get(i11).latitude) {
                return true;
            }
        }
        int size = arrayListM16570a.size();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            LatLng latLng2 = arrayListM16570a.get(i12);
            i12++;
            LatLng latLng3 = arrayListM16570a.get(i12 % size);
            double d11 = latLng2.latitude;
            double d12 = latLng3.latitude;
            if (d11 != d12 && latLng.latitude >= Math.min(d11, d12) && latLng.latitude < Math.max(latLng2.latitude, latLng3.latitude)) {
                double d13 = latLng.latitude;
                double d14 = latLng2.latitude;
                double d15 = latLng3.longitude;
                arrayList = arrayListM16570a;
                double d16 = latLng2.longitude;
                double d17 = (((d13 - d14) * (d15 - d16)) / (latLng3.latitude - d14)) + d16;
                double d18 = latLng.longitude;
                if (d17 == d18) {
                    return true;
                }
                if (d17 < d18) {
                    i13++;
                }
            } else {
                arrayList = arrayListM16570a;
            }
            arrayListM16570a = arrayList;
        }
        return i13 % 2 == 1;
    }

    public static boolean isEncodedGeoPointsContainsPoint(LatLng latLng, String str, EncodePointType encodePointType) {
        if (latLng == null || TextUtils.isEmpty(str) || encodePointType == null) {
            return false;
        }
        return m14718a(latLng, str, encodePointType);
    }
}
