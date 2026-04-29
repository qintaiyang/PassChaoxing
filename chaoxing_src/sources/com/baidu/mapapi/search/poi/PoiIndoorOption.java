package com.baidu.mapapi.search.poi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PoiIndoorOption {
    public String bid;
    public String floor;

    /* renamed from: wd */
    public String f13555wd;
    public int currentPage = 0;
    public int pageSize = 10;

    public PoiIndoorOption poiCurrentPage(int i11) {
        this.currentPage = i11;
        return this;
    }

    public PoiIndoorOption poiFloor(String str) {
        this.floor = str;
        return this;
    }

    public PoiIndoorOption poiIndoorBid(String str) {
        this.bid = str;
        return this;
    }

    public PoiIndoorOption poiIndoorWd(String str) {
        this.f13555wd = str;
        return this;
    }

    public PoiIndoorOption poiPageSize(int i11) {
        this.pageSize = i11;
        return this;
    }
}
