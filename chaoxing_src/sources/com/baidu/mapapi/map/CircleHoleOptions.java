package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CircleHoleOptions extends HoleOptions {

    /* renamed from: a */
    private LatLng f12582a;

    /* renamed from: b */
    private int f12583b;

    public CircleHoleOptions center(LatLng latLng) {
        if (latLng == null) {
            Log.e("baidumapsdk", "CircleHole center can not be null");
            return this;
        }
        this.f12582a = latLng;
        return this;
    }

    public LatLng getHoleCenter() {
        return this.f12582a;
    }

    public int getHoleRadius() {
        return this.f12583b;
    }

    public CircleHoleOptions radius(int i11) {
        if (i11 <= 0) {
            Log.e("baidumapsdk", "CircleHole's radius can not be less than zero");
            return this;
        }
        this.f12583b = i11;
        return this;
    }

    public CircleHoleOptions() {
        this.mHoleType = "circle";
    }
}
