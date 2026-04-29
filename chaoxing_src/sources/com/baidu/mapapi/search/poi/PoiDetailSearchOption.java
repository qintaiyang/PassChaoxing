package com.baidu.mapapi.search.poi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PoiDetailSearchOption {

    /* renamed from: a */
    private String f13534a = "";

    /* renamed from: b */
    private boolean f13535b = true;

    /* renamed from: c */
    private String f13536c = "";

    /* renamed from: d */
    private boolean f13537d = false;

    public PoiDetailSearchOption poiUid(String str) {
        this.f13537d = false;
        this.f13534a = str;
        return this;
    }

    public PoiDetailSearchOption poiUids(String str) {
        this.f13537d = true;
        this.f13536c = str;
        return this;
    }

    public PoiDetailSearchOption extendAdcode(boolean z11) {
        this.f13535b = z11;
        return this;
    }

    public String getUid() {
        return this.f13534a;
    }

    public String getUids() {
        return this.f13536c;
    }

    public boolean isExtendAdcode() {
        return this.f13535b;
    }

    public boolean isSearchByUids() {
        return this.f13537d;
    }
}
