package com.baidu.platform.core.poi;

import com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener;
import com.baidu.mapapi.search.poi.PoiBoundSearchOption;
import com.baidu.mapapi.search.poi.PoiCitySearchOption;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.mapapi.search.poi.PoiIndoorOption;
import com.baidu.mapapi.search.poi.PoiNearbySearchOption;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.poi.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4757e extends AbstractC4611a implements IPoiSearch {

    /* renamed from: g */
    private OnGetPoiSearchResultListener f13610g = null;

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13610g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchInBound(PoiBoundSearchOption poiBoundSearchOption) {
        C4758f c4758f = new C4758f(poiBoundSearchOption.mPageNum, poiBoundSearchOption.mPageCapacity);
        c4758f.m12740a(SearchType.POI_IN_BOUND_SEARCH);
        return m12736a(new C4759g(poiBoundSearchOption), this.f13610g, c4758f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchInCity(PoiCitySearchOption poiCitySearchOption) {
        C4758f c4758f = new C4758f(poiCitySearchOption.mPageNum, poiCitySearchOption.mPageCapacity);
        c4758f.m12740a(SearchType.POI_IN_CITY_SEARCH);
        return m12736a(new C4759g(poiCitySearchOption), this.f13610g, c4758f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchNearby(PoiNearbySearchOption poiNearbySearchOption) {
        C4758f c4758f = new C4758f(poiNearbySearchOption.mPageNum, poiNearbySearchOption.mPageCapacity);
        c4758f.m12740a(SearchType.POI_NEAR_BY_SEARCH);
        return m12736a(new C4759g(poiNearbySearchOption), this.f13610g, c4758f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchPoiDetail(PoiDetailSearchOption poiDetailSearchOption) {
        C4755c c4755c = new C4755c();
        if (poiDetailSearchOption != null) {
            c4755c.m13382a(poiDetailSearchOption.isSearchByUids());
        }
        c4755c.m12740a(SearchType.POI_DETAIL_SEARCH);
        return m12736a(new C4756d(poiDetailSearchOption), this.f13610g, c4755c);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchPoiIndoor(PoiIndoorOption poiIndoorOption) {
        C4753a c4753a = new C4753a();
        c4753a.m12740a(SearchType.INDOOR_POI_SEARCH);
        return m12736a(new C4754b(poiIndoorOption), this.f13610g, c4753a);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public void setOnPoiSearchListener(OnGetPoiSearchResultListener onGetPoiSearchResultListener) {
        this.f12843c.lock();
        this.f13610g = onGetPoiSearchResultListener;
        this.f12843c.unlock();
    }
}
