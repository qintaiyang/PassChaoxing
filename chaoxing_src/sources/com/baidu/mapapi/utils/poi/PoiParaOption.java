package com.baidu.mapapi.utils.poi;

import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PoiParaOption {

    /* renamed from: a */
    String f13815a;

    /* renamed from: b */
    String f13816b;

    /* renamed from: c */
    LatLng f13817c;

    /* renamed from: d */
    int f13818d;

    public PoiParaOption center(LatLng latLng) {
        this.f13817c = latLng;
        return this;
    }

    public LatLng getCenter() {
        return this.f13817c;
    }

    public String getKey() {
        return this.f13816b;
    }

    public int getRadius() {
        return this.f13818d;
    }

    public String getUid() {
        return this.f13815a;
    }

    public PoiParaOption key(String str) {
        this.f13816b = str;
        return this;
    }

    public PoiParaOption radius(int i11) {
        this.f13818d = i11;
        return this;
    }

    public PoiParaOption uid(String str) {
        this.f13815a = str;
        return this;
    }
}
