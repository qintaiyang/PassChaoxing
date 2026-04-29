package com.baidu.mapapi.favorite;

import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FavoritePoiInfo {

    /* renamed from: a */
    String f12344a;

    /* renamed from: b */
    String f12345b;

    /* renamed from: c */
    LatLng f12346c;

    /* renamed from: d */
    String f12347d;

    /* renamed from: e */
    String f12348e;

    /* renamed from: f */
    String f12349f;

    /* renamed from: g */
    long f12350g;

    public FavoritePoiInfo addr(String str) {
        this.f12347d = str;
        return this;
    }

    public FavoritePoiInfo cityName(String str) {
        this.f12348e = str;
        return this;
    }

    public String getAddr() {
        return this.f12347d;
    }

    public String getCityName() {
        return this.f12348e;
    }

    public String getID() {
        return this.f12344a;
    }

    public String getPoiName() {
        return this.f12345b;
    }

    public LatLng getPt() {
        return this.f12346c;
    }

    public long getTimeStamp() {
        return this.f12350g;
    }

    public String getUid() {
        return this.f12349f;
    }

    public FavoritePoiInfo poiName(String str) {
        this.f12345b = str;
        return this;
    }

    /* renamed from: pt */
    public FavoritePoiInfo m14216pt(LatLng latLng) {
        this.f12346c = latLng;
        return this;
    }

    public FavoritePoiInfo uid(String str) {
        this.f12349f = str;
        return this;
    }
}
