package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.IndoorRoutePlanOption;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4771i extends AbstractC4611a implements IRoutePlanSearch {

    /* renamed from: g */
    private OnGetRoutePlanResultListener f13617g = null;

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean bikingSearch(BikingRoutePlanOption bikingRoutePlanOption) {
        C4763a c4763a = new C4763a();
        c4763a.m12740a(SearchType.BIKE_ROUTE);
        return m12736a(new C4764b(bikingRoutePlanOption), this.f13617g, c4763a);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13617g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean drivingSearch(DrivingRoutePlanOption drivingRoutePlanOption) {
        C4765c c4765c = new C4765c();
        c4765c.m12740a(SearchType.DRIVE_ROUTE);
        return m12736a(new C4766d(drivingRoutePlanOption), this.f13617g, c4765c);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean masstransitSearch(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        C4769g c4769g = new C4769g();
        c4769g.m12740a(SearchType.MASS_TRANSIT_ROUTE);
        return m12736a(new C4770h(massTransitRoutePlanOption), this.f13617g, c4769g);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public void setOnGetRoutePlanResultListener(OnGetRoutePlanResultListener onGetRoutePlanResultListener) {
        this.f12843c.lock();
        this.f13617g = onGetRoutePlanResultListener;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean transitSearch(TransitRoutePlanOption transitRoutePlanOption) {
        C4773k c4773k = new C4773k();
        c4773k.m12740a(SearchType.TRANSIT_ROUTE);
        return m12736a(new C4774l(transitRoutePlanOption), this.f13617g, c4773k);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean walkingIndoorSearch(IndoorRoutePlanOption indoorRoutePlanOption) {
        C4767e c4767e = new C4767e();
        c4767e.m12740a(SearchType.INDOOR_ROUTE);
        return m12736a(new C4768f(indoorRoutePlanOption), this.f13617g, c4767e);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean walkingSearch(WalkingRoutePlanOption walkingRoutePlanOption) {
        C4775m c4775m = new C4775m();
        c4775m.m12740a(SearchType.WALK_ROUTE);
        return m12736a(new C4776n(walkingRoutePlanOption), this.f13617g, c4775m);
    }
}
