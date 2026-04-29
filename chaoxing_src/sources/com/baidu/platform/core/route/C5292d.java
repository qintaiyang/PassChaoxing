package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.fanzhou.document.SpeechInfo;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5292d extends AbstractC5139c {
    /* renamed from: a */
    private void m16696a(DrivingRoutePlanOption drivingRoutePlanOption) {
        this.f14584c.m16776a("qt", "cars");
        this.f14584c.m16776a("sy", drivingRoutePlanOption.mPolicy.getInt() + "");
        this.f14584c.m16776a("ie", "utf-8");
        this.f14584c.m16776a("lrn", "20");
        this.f14584c.m16776a("version", "6");
        this.f14584c.m16776a("extinfo", "32");
        this.f14584c.m16776a("mrs", "1");
        this.f14584c.m16776a("rp_format", "json");
        this.f14584c.m16776a("rp_filter", "mobile");
        this.f14584c.m16776a("route_traffic", drivingRoutePlanOption.mtrafficPolicy.getInt() + "");
        this.f14584c.m16776a("sn", m16026a(drivingRoutePlanOption.mFrom));
        this.f14584c.m16776a(SocializeProtocolConstants.PROTOCOL_KEY_EN, m16026a(drivingRoutePlanOption.mTo));
        String str = drivingRoutePlanOption.mCityName;
        if (str != null) {
            this.f14584c.m16776a("c", str);
        }
        PlanNode planNode = drivingRoutePlanOption.mFrom;
        if (planNode != null) {
            this.f14584c.m16776a(SpeechInfo.SCORE, planNode.getCity());
        }
        PlanNode planNode2 = drivingRoutePlanOption.mTo;
        if (planNode2 != null) {
            this.f14584c.m16776a("ec", planNode2.getCity());
        }
        List<PlanNode> list = drivingRoutePlanOption.mWayPoints;
        String str2 = new String();
        String str3 = new String();
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                PlanNode planNode3 = list.get(i11);
                if (planNode3 != null) {
                    str2 = str2 + m16026a(planNode3);
                    str3 = str3 + planNode3.getCity();
                    if (i11 != list.size() - 1) {
                        str3 = str3 + "|";
                        str2 = str2 + "|";
                    }
                }
            }
            this.f14584c.m16776a("wp", str2);
            this.f14584c.m16776a("wpc", str3);
        }
    }

    public C5292d(DrivingRoutePlanOption drivingRoutePlanOption) {
        m16696a(drivingRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16752a();
    }
}
