package com.baidu.mapapi.navi;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.navi.NaviParaOption;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TruckNaviOption extends NaviParaOption {

    /* renamed from: i */
    int f13385i;

    /* renamed from: j */
    double f13386j;

    /* renamed from: k */
    double f13387k;

    /* renamed from: l */
    double f13388l;

    /* renamed from: m */
    double f13389m;

    /* renamed from: n */
    double f13390n;

    /* renamed from: o */
    int f13391o;

    /* renamed from: p */
    boolean f13392p;

    /* renamed from: q */
    String f13393q;

    /* renamed from: r */
    int f13394r;

    /* renamed from: s */
    int f13395s;

    /* renamed from: t */
    int f13396t;

    /* renamed from: u */
    int f13397u;

    /* renamed from: v */
    int f13398v;

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption endName(String str) {
        return (TruckNaviOption) super.endName(str);
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption endPoint(LatLng latLng) {
        return (TruckNaviOption) super.endPoint(latLng);
    }

    public int getAxleCount() {
        return this.f13391o;
    }

    public double getAxleWeight() {
        return this.f13390n;
    }

    public int getDisplacement() {
        return this.f13395s;
    }

    public int getEmissionLimit() {
        return this.f13397u;
    }

    public double getHeight() {
        return this.f13386j;
    }

    public boolean getIsTrailer() {
        return this.f13392p;
    }

    public double getLength() {
        return this.f13389m;
    }

    public int getLoadWeight() {
        return this.f13398v;
    }

    public int getPlateColor() {
        return this.f13394r;
    }

    public String getPlateNumber() {
        return this.f13393q;
    }

    public int getPowerType() {
        return this.f13396t;
    }

    public int getTruckType() {
        return this.f13385i;
    }

    public double getWeight() {
        return this.f13388l;
    }

    public double getWidth() {
        return this.f13387k;
    }

    public TruckNaviOption setAxleCount(int i11) {
        this.f13391o = i11;
        return this;
    }

    public TruckNaviOption setAxleWeight(double d11) {
        this.f13390n = d11;
        return this;
    }

    public TruckNaviOption setDisplacement(int i11) {
        this.f13395s = i11;
        return this;
    }

    public TruckNaviOption setEmissionLimit(int i11) {
        this.f13397u = i11;
        return this;
    }

    public TruckNaviOption setHeight(double d11) {
        this.f13386j = d11;
        return this;
    }

    public TruckNaviOption setIsTrailer(boolean z11) {
        this.f13392p = z11;
        return this;
    }

    public TruckNaviOption setLength(double d11) {
        this.f13389m = d11;
        return this;
    }

    public TruckNaviOption setLoadWeight(int i11) {
        this.f13398v = i11;
        return this;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption setNaviRoutePolicy(NaviParaOption.NaviRoutePolicy naviRoutePolicy) {
        return (TruckNaviOption) super.setNaviRoutePolicy(naviRoutePolicy);
    }

    public TruckNaviOption setPlateColor(int i11) {
        this.f13394r = i11;
        return this;
    }

    public TruckNaviOption setPlateNumber(String str) {
        this.f13393q = str;
        return this;
    }

    public TruckNaviOption setPowerType(int i11) {
        this.f13396t = i11;
        return this;
    }

    public TruckNaviOption setTruckType(int i11) {
        this.f13385i = i11;
        return this;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption setWayPoint(WayPoint wayPoint) {
        return (TruckNaviOption) super.setWayPoint(wayPoint);
    }

    public TruckNaviOption setWeight(double d11) {
        this.f13388l = d11;
        return this;
    }

    public TruckNaviOption setWidth(double d11) {
        this.f13387k = d11;
        return this;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public String getEndName() {
        return super.getEndName();
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public LatLng getEndPoint() {
        return super.getEndPoint();
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public String getNaviRoutePolicy() {
        return super.getNaviRoutePolicy();
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public JSONArray getWayPoint() {
        return super.getWayPoint();
    }
}
