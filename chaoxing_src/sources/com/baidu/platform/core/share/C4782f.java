package com.baidu.platform.core.share;

import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.mapapi.search.share.OnGetShareUrlResultListener;
import com.baidu.mapapi.search.share.PoiDetailShareURLOption;
import com.baidu.mapapi.search.share.RouteShareURLOption;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.share.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4782f extends AbstractC4611a implements IShareUrlSearch {

    /* renamed from: g */
    OnGetShareUrlResultListener f13622g = null;

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13622g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestLocationShareUrl(LocationShareURLOption locationShareURLOption) {
        C4781e c4781e = new C4781e();
        c4781e.m12740a(SearchType.LOCATION_SEARCH_SHARE);
        return m12736a(new C4777a(locationShareURLOption), this.f13622g, c4781e);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestPoiDetailShareUrl(PoiDetailShareURLOption poiDetailShareURLOption) {
        C4781e c4781e = new C4781e();
        c4781e.m12740a(SearchType.POI_DETAIL_SHARE);
        return m12736a(new C4778b(poiDetailShareURLOption), this.f13622g, c4781e);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestRouteShareUrl(RouteShareURLOption routeShareURLOption) {
        C4779c c4779c = new C4779c();
        c4779c.m12740a(SearchType.ROUTE_PLAN_SHARE);
        return m12736a(new C4780d(routeShareURLOption), this.f13622g, c4779c);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public void setOnGetShareUrlResultListener(OnGetShareUrlResultListener onGetShareUrlResultListener) {
        this.f12843c.lock();
        this.f13622g = onGetShareUrlResultListener;
        this.f12843c.unlock();
    }
}
