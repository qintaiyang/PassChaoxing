package com.baidu.platform.core.route;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.route.IndoorRoutePlanOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4768f extends AbstractC4613c {
    /* renamed from: a */
    private void m13418a(IndoorRoutePlanOption indoorRoutePlanOption) {
        this.f12857c.m13495a("qt", "indoornavi");
        this.f12857c.m13495a("rp_format", "json");
        this.f12857c.m13495a("version", "1");
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(indoorRoutePlanOption.mFrom.getLocation());
        if (geoPointLl2mc != null) {
            this.f12857c.m13495a("sn", (String.format("%f,%f", Double.valueOf(geoPointLl2mc.getLongitudeE6()), Double.valueOf(geoPointLl2mc.getLatitudeE6())) + "|" + indoorRoutePlanOption.mFrom.getFloor()).replaceAll(" ", ""));
        }
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(indoorRoutePlanOption.mTo.getLocation());
        if (geoPointLl2mc2 != null) {
            this.f12857c.m13495a("en", (String.format("%f,%f", Double.valueOf(geoPointLl2mc2.getLongitudeE6()), Double.valueOf(geoPointLl2mc2.getLatitudeE6())) + "|" + indoorRoutePlanOption.mTo.getFloor()).replaceAll(" ", ""));
        }
    }

    public C4768f(IndoorRoutePlanOption indoorRoutePlanOption) {
        m13418a(indoorRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13487q();
    }
}
