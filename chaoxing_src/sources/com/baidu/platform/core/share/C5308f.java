package com.baidu.platform.core.share;

import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.mapapi.search.share.OnGetShareUrlResultListener;
import com.baidu.mapapi.search.share.PoiDetailShareURLOption;
import com.baidu.mapapi.search.share.RouteShareURLOption;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.share.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5308f extends AbstractC5137a implements IShareUrlSearch {

    /* renamed from: g */
    OnGetShareUrlResultListener f15349g = null;

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15349g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestLocationShareUrl(LocationShareURLOption locationShareURLOption) {
        C5307e c5307e = new C5307e();
        c5307e.m16021a(SearchType.LOCATION_SEARCH_SHARE);
        return m16017a(new C5303a(locationShareURLOption), this.f15349g, c5307e);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestPoiDetailShareUrl(PoiDetailShareURLOption poiDetailShareURLOption) {
        C5307e c5307e = new C5307e();
        c5307e.m16021a(SearchType.POI_DETAIL_SHARE);
        return m16017a(new C5304b(poiDetailShareURLOption), this.f15349g, c5307e);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestRouteShareUrl(RouteShareURLOption routeShareURLOption) {
        C5305c c5305c = new C5305c();
        c5305c.m16021a(SearchType.ROUTE_PLAN_SHARE);
        return m16017a(new C5306d(routeShareURLOption), this.f15349g, c5305c);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public void setOnGetShareUrlResultListener(OnGetShareUrlResultListener onGetShareUrlResultListener) {
        this.f14570c.lock();
        this.f15349g = onGetShareUrlResultListener;
        this.f14570c.unlock();
    }
}
