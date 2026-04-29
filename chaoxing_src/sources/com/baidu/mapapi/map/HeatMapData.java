package com.baidu.mapapi.map;

import android.os.Bundle;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HeatMapData {

    /* renamed from: a */
    private double[] f12703a;

    /* renamed from: b */
    private double[] f12704b;

    /* renamed from: c */
    private double[] f12705c;

    /* renamed from: d */
    private float f12706d;

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putDoubleArray("x_array", this.f12703a);
        bundle.putDoubleArray("y_array", this.f12704b);
        bundle.putDoubleArray("z_array", this.f12705c);
        bundle.putFloat("max_intentity", this.f12706d);
        return bundle;
    }

    public HeatMapData(Collection<WeightedLatLng> collection, float f11) {
        int size = collection.size();
        this.f12703a = new double[size];
        this.f12704b = new double[size];
        this.f12705c = new double[size];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (WeightedLatLng weightedLatLng : collection) {
            this.f12703a[i11] = weightedLatLng.getPoint().x;
            this.f12704b[i12] = weightedLatLng.getPoint().y;
            this.f12705c[i13] = weightedLatLng.getIntensity();
            i13++;
            i12++;
            i11++;
        }
        this.f12706d = f11;
    }
}
