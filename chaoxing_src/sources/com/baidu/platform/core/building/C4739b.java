package com.baidu.platform.core.building;

import com.baidu.mapapi.search.building.BuildingSearchOption;
import com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.building.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4739b extends AbstractC4611a implements IBuildingSearch {

    /* renamed from: g */
    private OnGetBuildingSearchResultListener f13600g;

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13600g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public boolean searchBuilding(BuildingSearchOption buildingSearchOption) {
        C4738a c4738a = new C4738a();
        c4738a.m12740a(SearchType.BUILDING_SEARCH);
        return m12736a(new C4740c(buildingSearchOption), this.f13600g, c4738a);
    }

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public void setOnBuildingSearchListener(OnGetBuildingSearchResultListener onGetBuildingSearchResultListener) {
        this.f12843c.lock();
        this.f13600g = onGetBuildingSearchResultListener;
        this.f12843c.unlock();
    }
}
