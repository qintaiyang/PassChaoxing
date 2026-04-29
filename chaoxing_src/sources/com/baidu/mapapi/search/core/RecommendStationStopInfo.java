package com.baidu.mapapi.search.core;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RecommendStationStopInfo {

    /* renamed from: a */
    private String f13463a;

    /* renamed from: b */
    private List<RecommendStopInfo> f13464b;

    public List<RecommendStopInfo> getRecommendStopInfoList() {
        return this.f13464b;
    }

    public String getStationName() {
        return this.f13463a;
    }

    public void setRecommendStopInfoList(List<RecommendStopInfo> list) {
        this.f13464b = list;
    }

    public void setStationName(String str) {
        this.f13463a = str;
    }
}
