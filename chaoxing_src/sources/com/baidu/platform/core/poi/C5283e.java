package com.baidu.platform.core.poi;

import com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener;
import com.baidu.mapapi.search.poi.PoiBoundSearchOption;
import com.baidu.mapapi.search.poi.PoiCitySearchOption;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.mapapi.search.poi.PoiIndoorOption;
import com.baidu.mapapi.search.poi.PoiNearbySearchOption;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.poi.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5283e extends AbstractC5137a implements IPoiSearch {

    /* renamed from: g */
    private OnGetPoiSearchResultListener f15337g = null;

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15337g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchInBound(PoiBoundSearchOption poiBoundSearchOption) {
        C5284f c5284f = new C5284f(poiBoundSearchOption.mPageNum, poiBoundSearchOption.mPageCapacity);
        c5284f.m16021a(SearchType.POI_IN_BOUND_SEARCH);
        return m16017a(new C5285g(poiBoundSearchOption), this.f15337g, c5284f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchInCity(PoiCitySearchOption poiCitySearchOption) {
        C5284f c5284f = new C5284f(poiCitySearchOption.mPageNum, poiCitySearchOption.mPageCapacity);
        c5284f.m16021a(SearchType.POI_IN_CITY_SEARCH);
        return m16017a(new C5285g(poiCitySearchOption), this.f15337g, c5284f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchNearby(PoiNearbySearchOption poiNearbySearchOption) {
        C5284f c5284f = new C5284f(poiNearbySearchOption.mPageNum, poiNearbySearchOption.mPageCapacity);
        c5284f.m16021a(SearchType.POI_NEAR_BY_SEARCH);
        return m16017a(new C5285g(poiNearbySearchOption), this.f15337g, c5284f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchPoiDetail(PoiDetailSearchOption poiDetailSearchOption) {
        C5281c c5281c = new C5281c();
        if (poiDetailSearchOption != null) {
            c5281c.m16663a(poiDetailSearchOption.isSearchByUids());
        }
        c5281c.m16021a(SearchType.POI_DETAIL_SEARCH);
        return m16017a(new C5282d(poiDetailSearchOption), this.f15337g, c5281c);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchPoiIndoor(PoiIndoorOption poiIndoorOption) {
        C5279a c5279a = new C5279a();
        c5279a.m16021a(SearchType.INDOOR_POI_SEARCH);
        return m16017a(new C5280b(poiIndoorOption), this.f15337g, c5279a);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public void setOnPoiSearchListener(OnGetPoiSearchResultListener onGetPoiSearchResultListener) {
        this.f14570c.lock();
        this.f15337g = onGetPoiSearchResultListener;
        this.f14570c.unlock();
    }
}
