package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.IndoorRoutePlanOption;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5297i extends AbstractC5137a implements IRoutePlanSearch {

    /* renamed from: g */
    private OnGetRoutePlanResultListener f15344g = null;

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean bikingSearch(BikingRoutePlanOption bikingRoutePlanOption) {
        C5289a c5289a = new C5289a();
        c5289a.m16021a(SearchType.BIKE_ROUTE);
        return m16017a(new C5290b(bikingRoutePlanOption), this.f15344g, c5289a);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15344g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean drivingSearch(DrivingRoutePlanOption drivingRoutePlanOption) {
        C5291c c5291c = new C5291c();
        c5291c.m16021a(SearchType.DRIVE_ROUTE);
        return m16017a(new C5292d(drivingRoutePlanOption), this.f15344g, c5291c);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean masstransitSearch(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        C5295g c5295g = new C5295g();
        c5295g.m16021a(SearchType.MASS_TRANSIT_ROUTE);
        return m16017a(new C5296h(massTransitRoutePlanOption), this.f15344g, c5295g);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public void setOnGetRoutePlanResultListener(OnGetRoutePlanResultListener onGetRoutePlanResultListener) {
        this.f14570c.lock();
        this.f15344g = onGetRoutePlanResultListener;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean transitSearch(TransitRoutePlanOption transitRoutePlanOption) {
        C5299k c5299k = new C5299k();
        c5299k.m16021a(SearchType.TRANSIT_ROUTE);
        return m16017a(new C5300l(transitRoutePlanOption), this.f15344g, c5299k);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean walkingIndoorSearch(IndoorRoutePlanOption indoorRoutePlanOption) {
        C5293e c5293e = new C5293e();
        c5293e.m16021a(SearchType.INDOOR_ROUTE);
        return m16017a(new C5294f(indoorRoutePlanOption), this.f15344g, c5293e);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean walkingSearch(WalkingRoutePlanOption walkingRoutePlanOption) {
        C5301m c5301m = new C5301m();
        c5301m.m16021a(SearchType.WALK_ROUTE);
        return m16017a(new C5302n(walkingRoutePlanOption), this.f15344g, c5301m);
    }
}
