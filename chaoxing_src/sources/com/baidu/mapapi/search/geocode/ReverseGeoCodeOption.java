package com.baidu.mapapi.search.geocode;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ReverseGeoCodeOption {

    /* renamed from: a */
    private int f13516a = 10;

    /* renamed from: b */
    private int f13517b = 0;

    /* renamed from: c */
    private LatLng f13518c = null;

    /* renamed from: d */
    private int f13519d = 1;

    /* renamed from: e */
    private int f13520e = 1000;

    /* renamed from: f */
    private String f13521f = null;

    /* renamed from: g */
    private boolean f13522g = false;

    /* renamed from: h */
    private LanguageType f13523h = LanguageType.LanguageTypeChinese;

    public ReverseGeoCodeOption extensionsRoad(boolean z11) {
        this.f13522g = z11;
        return this;
    }

    public boolean getExtensionsRoad() {
        return this.f13522g;
    }

    public LanguageType getLanguage() {
        return this.f13523h;
    }

    public int getLatestAdmin() {
        return this.f13519d;
    }

    public LatLng getLocation() {
        return this.f13518c;
    }

    public int getPageNum() {
        return this.f13517b;
    }

    public int getPageSize() {
        return this.f13516a;
    }

    public String getPoiType() {
        return this.f13521f;
    }

    public int getRadius() {
        return this.f13520e;
    }

    public ReverseGeoCodeOption language(LanguageType languageType) {
        this.f13523h = languageType;
        return this;
    }

    public ReverseGeoCodeOption location(LatLng latLng) {
        this.f13518c = latLng;
        return this;
    }

    public ReverseGeoCodeOption newVersion(int i11) {
        this.f13519d = i11;
        return this;
    }

    public ReverseGeoCodeOption pageNum(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        this.f13517b = i11;
        return this;
    }

    public ReverseGeoCodeOption pageSize(int i11) {
        if (i11 <= 0) {
            this.f13516a = 10;
            return this;
        }
        if (i11 > 100) {
            this.f13516a = 100;
            return this;
        }
        this.f13516a = i11;
        return this;
    }

    public ReverseGeoCodeOption poiType(String str) {
        this.f13521f = str;
        return this;
    }

    public ReverseGeoCodeOption radius(int i11) {
        if (i11 < 0) {
            this.f13520e = 0;
            return this;
        }
        if (i11 > 1000) {
            this.f13520e = 1000;
            return this;
        }
        this.f13520e = i11;
        return this;
    }
}
