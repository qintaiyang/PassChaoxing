package com.baidu.platform.core.route;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.route.IndoorRoutePlanOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.domain.InterfaceC5317c;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5294f extends AbstractC5139c {
    /* renamed from: a */
    private void m16699a(IndoorRoutePlanOption indoorRoutePlanOption) {
        this.f14584c.m16776a("qt", "indoornavi");
        this.f14584c.m16776a("rp_format", "json");
        this.f14584c.m16776a("version", "1");
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(indoorRoutePlanOption.mFrom.getLocation());
        if (geoPointLl2mc != null) {
            this.f14584c.m16776a("sn", (String.format("%f,%f", Double.valueOf(geoPointLl2mc.getLongitudeE6()), Double.valueOf(geoPointLl2mc.getLatitudeE6())) + "|" + indoorRoutePlanOption.mFrom.getFloor()).replaceAll(" ", ""));
        }
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(indoorRoutePlanOption.mTo.getLocation());
        if (geoPointLl2mc2 != null) {
            this.f14584c.m16776a(SocializeProtocolConstants.PROTOCOL_KEY_EN, (String.format("%f,%f", Double.valueOf(geoPointLl2mc2.getLongitudeE6()), Double.valueOf(geoPointLl2mc2.getLatitudeE6())) + "|" + indoorRoutePlanOption.mTo.getFloor()).replaceAll(" ", ""));
        }
    }

    public C5294f(IndoorRoutePlanOption indoorRoutePlanOption) {
        m16699a(indoorRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16768q();
    }
}
