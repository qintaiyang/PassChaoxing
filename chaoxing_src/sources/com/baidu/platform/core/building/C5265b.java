package com.baidu.platform.core.building;

import com.baidu.mapapi.search.building.BuildingSearchOption;
import com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.building.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5265b extends AbstractC5137a implements IBuildingSearch {

    /* renamed from: g */
    private OnGetBuildingSearchResultListener f15327g;

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15327g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public boolean searchBuilding(BuildingSearchOption buildingSearchOption) {
        C5264a c5264a = new C5264a();
        c5264a.m16021a(SearchType.BUILDING_SEARCH);
        return m16017a(new C5266c(buildingSearchOption), this.f15327g, c5264a);
    }

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public void setOnBuildingSearchListener(OnGetBuildingSearchResultListener onGetBuildingSearchResultListener) {
        this.f14570c.lock();
        this.f15327g = onGetBuildingSearchResultListener;
        this.f14570c.unlock();
    }
}
