package com.baidu.mapapi.search.share;

import com.baidu.mapapi.search.route.PlanNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RouteShareURLOption {
    public RouteShareMode mMode;
    public PlanNode mFrom = null;
    public PlanNode mTo = null;
    public int mPn = 0;
    public int mCityCode = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RouteShareMode {
        CAR_ROUTE_SHARE_MODE(0),
        FOOT_ROUTE_SHARE_MODE(1),
        CYCLE_ROUTE_SHARE_MODE(2),
        BUS_ROUTE_SHARE_MODE(3);


        /* renamed from: b */
        private int f13692b;

        public int getRouteShareMode() {
            return this.f13692b;
        }

        RouteShareMode(int i11) {
            this.f13692b = i11;
        }
    }

    public RouteShareURLOption cityCode(int i11) {
        this.mCityCode = i11;
        return this;
    }

    public RouteShareURLOption from(PlanNode planNode) {
        this.mFrom = planNode;
        return this;
    }

    public RouteShareMode getmMode() {
        return this.mMode;
    }

    /* renamed from: pn */
    public RouteShareURLOption m14695pn(int i11) {
        this.mPn = i11;
        return this;
    }

    public RouteShareURLOption routMode(RouteShareMode routeShareMode) {
        this.mMode = routeShareMode;
        return this;
    }

    /* renamed from: to */
    public RouteShareURLOption m14696to(PlanNode planNode) {
        this.mTo = planNode;
        return this;
    }
}
