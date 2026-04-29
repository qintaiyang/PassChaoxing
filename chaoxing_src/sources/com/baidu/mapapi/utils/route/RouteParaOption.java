package com.baidu.mapapi.utils.route;

import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RouteParaOption {

    /* renamed from: a */
    LatLng f13820a;

    /* renamed from: b */
    LatLng f13821b;

    /* renamed from: c */
    String f13822c;

    /* renamed from: d */
    String f13823d;

    /* renamed from: e */
    String f13824e;

    /* renamed from: f */
    String f13825f;

    /* renamed from: g */
    String f13826g;

    /* renamed from: h */
    EBusStrategyType f13827h = EBusStrategyType.bus_recommend_way;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EBusStrategyType {
        bus_time_first,
        bus_transfer_little,
        bus_walk_little,
        bus_no_subway,
        bus_recommend_way
    }

    public RouteParaOption busStrategyType(EBusStrategyType eBusStrategyType) {
        this.f13827h = eBusStrategyType;
        return this;
    }

    public RouteParaOption cityName(String str) {
        this.f13824e = str;
        return this;
    }

    public RouteParaOption endName(String str) {
        this.f13823d = str;
        return this;
    }

    public RouteParaOption endPoiId(String str) {
        this.f13826g = str;
        return this;
    }

    public RouteParaOption endPoint(LatLng latLng) {
        this.f13821b = latLng;
        return this;
    }

    public EBusStrategyType getBusStrategyType() {
        return this.f13827h;
    }

    public String getCityName() {
        return this.f13824e;
    }

    public String getEndName() {
        return this.f13823d;
    }

    public String getEndPoiId() {
        return this.f13826g;
    }

    public LatLng getEndPoint() {
        return this.f13821b;
    }

    public String getStartName() {
        return this.f13822c;
    }

    public String getStartPoiId() {
        return this.f13825f;
    }

    public LatLng getStartPoint() {
        return this.f13820a;
    }

    public RouteParaOption startName(String str) {
        this.f13822c = str;
        return this;
    }

    public RouteParaOption startPoiId(String str) {
        this.f13825f = str;
        return this;
    }

    public RouteParaOption startPoint(LatLng latLng) {
        this.f13820a = latLng;
        return this;
    }
}
