package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.location.CoordinateUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4687m {
    /* renamed from: a */
    public static GeoPoint m13217a(GeoPoint geoPoint) {
        Point pointBd09llTobd09mc = CoordinateUtil.bd09llTobd09mc(geoPoint.getLongitude(), geoPoint.getLatitude());
        if (pointBd09llTobd09mc != null) {
            return new GeoPoint(pointBd09llTobd09mc.getDoubleY(), pointBd09llTobd09mc.getDoubleX());
        }
        return null;
    }
}
