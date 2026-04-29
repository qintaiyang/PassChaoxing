package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PolygonHoleOptions extends HoleOptions {

    /* renamed from: a */
    private List<LatLng> f12996a;

    public PolygonHoleOptions addPoints(List<LatLng> list) {
        if (list == null || list.size() < 3) {
            Log.e("baidumapsdk", "PolygonHole's points can not be null or points's size can not be less than three");
            return this;
        }
        this.f12996a = list;
        return this;
    }

    public List<LatLng> getHolePoints() {
        return this.f12996a;
    }

    public PolygonHoleOptions() {
        this.mHoleType = "polygon";
    }
}
