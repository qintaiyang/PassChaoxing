package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4774l extends AbstractC4613c {
    /* renamed from: a */
    private void m13441a(TransitRoutePlanOption transitRoutePlanOption) {
        this.f12857c.m13495a("qt", "bus");
        this.f12857c.m13495a("sy", transitRoutePlanOption.mPolicy.getInt() + "");
        this.f12857c.m13495a("ie", "utf-8");
        this.f12857c.m13495a("lrn", "20");
        this.f12857c.m13495a("version", "3");
        this.f12857c.m13495a("rp_format", "json");
        this.f12857c.m13495a("rp_filter", "mobile");
        this.f12857c.m13495a("ic_info", "2");
        this.f12857c.m13495a("exptype", "depall");
        this.f12857c.m13495a("sn", m12745a(transitRoutePlanOption.mFrom));
        this.f12857c.m13495a("en", m12745a(transitRoutePlanOption.mTo));
        String str = transitRoutePlanOption.mCityName;
        if (str != null) {
            this.f12857c.m13495a("c", str);
        }
        if (TransitRoutePlanOption.TransitPolicy.EBUS_NO_SUBWAY == transitRoutePlanOption.mPolicy) {
            this.f12857c.m13495a("f", "[0,2,4,7,5,8,9,10,11]");
        }
    }

    public C4774l(TransitRoutePlanOption transitRoutePlanOption) {
        m13441a(transitRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13493w();
    }
}
