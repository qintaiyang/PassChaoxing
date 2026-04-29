package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5300l extends AbstractC5139c {
    /* renamed from: a */
    private void m16722a(TransitRoutePlanOption transitRoutePlanOption) {
        this.f14584c.m16776a("qt", "bus");
        this.f14584c.m16776a("sy", transitRoutePlanOption.mPolicy.getInt() + "");
        this.f14584c.m16776a("ie", "utf-8");
        this.f14584c.m16776a("lrn", "20");
        this.f14584c.m16776a("version", "3");
        this.f14584c.m16776a("rp_format", "json");
        this.f14584c.m16776a("rp_filter", "mobile");
        this.f14584c.m16776a("ic_info", "2");
        this.f14584c.m16776a("exptype", "depall");
        this.f14584c.m16776a("sn", m16026a(transitRoutePlanOption.mFrom));
        this.f14584c.m16776a(SocializeProtocolConstants.PROTOCOL_KEY_EN, m16026a(transitRoutePlanOption.mTo));
        String str = transitRoutePlanOption.mCityName;
        if (str != null) {
            this.f14584c.m16776a("c", str);
        }
        if (TransitRoutePlanOption.TransitPolicy.EBUS_NO_SUBWAY == transitRoutePlanOption.mPolicy) {
            this.f14584c.m16776a(C39598f.f143720f, "[0,2,4,7,5,8,9,10,11]");
        }
    }

    public C5300l(TransitRoutePlanOption transitRoutePlanOption) {
        m16722a(transitRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16774w();
    }
}
