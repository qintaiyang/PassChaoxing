package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface Projection {
    GeoPoint fromPixels(int i11, int i12);

    float metersToEquatorPixels(float f11);

    Point toPixels(GeoPoint geoPoint, int i11, Point point);

    Point toPixels(GeoPoint geoPoint, Point point);

    Point world2Screen(float f11, float f12, float f13);
}
