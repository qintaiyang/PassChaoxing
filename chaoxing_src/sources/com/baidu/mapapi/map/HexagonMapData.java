package com.baidu.mapapi.map;

import android.os.Bundle;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HexagonMapData {

    /* renamed from: a */
    private double[] f12733a;

    /* renamed from: b */
    private double[] f12734b;

    /* renamed from: c */
    private double[] f12735c;

    /* renamed from: d */
    private float f12736d;

    public void toBundle(Bundle bundle) {
        bundle.putDoubleArray("x_array", this.f12733a);
        bundle.putDoubleArray("y_array", this.f12734b);
        bundle.putDoubleArray("z_array", this.f12735c);
    }

    public HexagonMapData(Collection<WeightedLatLng> collection, float f11) {
        int size = collection.size();
        this.f12733a = new double[size];
        this.f12734b = new double[size];
        this.f12735c = new double[size];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (WeightedLatLng weightedLatLng : collection) {
            this.f12733a[i11] = weightedLatLng.getPoint().x;
            this.f12734b[i12] = weightedLatLng.getPoint().y;
            this.f12735c[i13] = weightedLatLng.getIntensity();
            i13++;
            i12++;
            i11++;
        }
        this.f12736d = f11;
    }
}
