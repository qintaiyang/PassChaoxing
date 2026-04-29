package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.fanzhou.document.SpeechInfo;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5302n extends AbstractC5139c {
    /* renamed from: a */
    private void m16729a(WalkingRoutePlanOption walkingRoutePlanOption) {
        this.f14584c.m16776a("qt", "walk2");
        this.f14584c.m16776a("sn", m16026a(walkingRoutePlanOption.mFrom));
        this.f14584c.m16776a(SocializeProtocolConstants.PROTOCOL_KEY_EN, m16026a(walkingRoutePlanOption.mTo));
        PlanNode planNode = walkingRoutePlanOption.mFrom;
        if (planNode != null) {
            this.f14584c.m16776a(SpeechInfo.SCORE, planNode.getCity());
        }
        PlanNode planNode2 = walkingRoutePlanOption.mTo;
        if (planNode2 != null) {
            this.f14584c.m16776a("ec", planNode2.getCity());
        }
        this.f14584c.m16776a("ie", "utf-8");
        this.f14584c.m16776a("lrn", "20");
        this.f14584c.m16776a("version", "3");
        this.f14584c.m16776a("rp_format", "json");
        this.f14584c.m16776a("rp_filter", "mobile");
    }

    public C5302n(WalkingRoutePlanOption walkingRoutePlanOption) {
        m16729a(walkingRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16760i();
    }
}
