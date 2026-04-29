package com.baidu.mapapi.search.route;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BikingRoutePlanOption {
    public PlanNode mFrom = null;
    public PlanNode mTo = null;

    /* renamed from: a */
    private List<PlanNode> f13583a = null;
    public int mRidingType = 0;

    public BikingRoutePlanOption from(PlanNode planNode) {
        this.mFrom = planNode;
        return this;
    }

    public List<PlanNode> getWayPoints() {
        return this.f13583a;
    }

    public BikingRoutePlanOption passBy(List<PlanNode> list) {
        this.f13583a = list;
        return this;
    }

    public BikingRoutePlanOption ridingType(int i11) {
        this.mRidingType = i11;
        return this;
    }

    /* renamed from: to */
    public BikingRoutePlanOption m14651to(PlanNode planNode) {
        this.mTo = planNode;
        return this;
    }
}
