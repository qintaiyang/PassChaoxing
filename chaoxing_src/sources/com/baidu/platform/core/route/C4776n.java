package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4776n extends AbstractC4613c {
    /* renamed from: a */
    private void m13448a(WalkingRoutePlanOption walkingRoutePlanOption) {
        this.f12857c.m13495a("qt", "walk2");
        this.f12857c.m13495a("sn", m12745a(walkingRoutePlanOption.mFrom));
        this.f12857c.m13495a("en", m12745a(walkingRoutePlanOption.mTo));
        PlanNode planNode = walkingRoutePlanOption.mFrom;
        if (planNode != null) {
            this.f12857c.m13495a("sc", planNode.getCity());
        }
        PlanNode planNode2 = walkingRoutePlanOption.mTo;
        if (planNode2 != null) {
            this.f12857c.m13495a("ec", planNode2.getCity());
        }
        this.f12857c.m13495a("ie", "utf-8");
        this.f12857c.m13495a("lrn", "20");
        this.f12857c.m13495a("version", "3");
        this.f12857c.m13495a("rp_format", "json");
        this.f12857c.m13495a("rp_filter", "mobile");
    }

    public C4776n(WalkingRoutePlanOption walkingRoutePlanOption) {
        m13448a(walkingRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13479i();
    }
}
