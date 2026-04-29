package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4766d extends AbstractC4613c {
    /* renamed from: a */
    private void m13415a(DrivingRoutePlanOption drivingRoutePlanOption) {
        this.f12857c.m13495a("qt", "cars");
        this.f12857c.m13495a("sy", drivingRoutePlanOption.mPolicy.getInt() + "");
        this.f12857c.m13495a("ie", "utf-8");
        this.f12857c.m13495a("lrn", "20");
        this.f12857c.m13495a("version", AiChannelData.channel_writing);
        this.f12857c.m13495a("extinfo", "32");
        this.f12857c.m13495a("mrs", "1");
        this.f12857c.m13495a("rp_format", "json");
        this.f12857c.m13495a("rp_filter", "mobile");
        this.f12857c.m13495a("route_traffic", drivingRoutePlanOption.mtrafficPolicy.getInt() + "");
        this.f12857c.m13495a("sn", m12745a(drivingRoutePlanOption.mFrom));
        this.f12857c.m13495a("en", m12745a(drivingRoutePlanOption.mTo));
        String str = drivingRoutePlanOption.mCityName;
        if (str != null) {
            this.f12857c.m13495a("c", str);
        }
        PlanNode planNode = drivingRoutePlanOption.mFrom;
        if (planNode != null) {
            this.f12857c.m13495a("sc", planNode.getCity());
        }
        PlanNode planNode2 = drivingRoutePlanOption.mTo;
        if (planNode2 != null) {
            this.f12857c.m13495a("ec", planNode2.getCity());
        }
        List<PlanNode> list = drivingRoutePlanOption.mWayPoints;
        String str2 = new String();
        String str3 = new String();
        if (list != null) {
            for (int i9 = 0; i9 < list.size(); i9++) {
                PlanNode planNode3 = list.get(i9);
                if (planNode3 != null) {
                    str2 = str2 + m12745a(planNode3);
                    str3 = str3 + planNode3.getCity();
                    if (i9 != list.size() - 1) {
                        str3 = str3 + "|";
                        str2 = str2 + "|";
                    }
                }
            }
            this.f12857c.m13495a("wp", str2);
            this.f12857c.m13495a("wpc", str3);
        }
    }

    public C4766d(DrivingRoutePlanOption drivingRoutePlanOption) {
        m13415a(drivingRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13471a();
    }
}
